package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.dto.AuthDto;
import com.fpstrends.ecommerce.model.Role;
import com.fpstrends.ecommerce.model.User;
import com.fpstrends.ecommerce.model.Wallet;
import com.fpstrends.ecommerce.repository.UserRepository;
import com.fpstrends.ecommerce.repository.WalletRepository;
import com.fpstrends.ecommerce.util.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;
    private final SequenceGeneratorService sequenceGeneratorService;

    public UserServiceImpl(UserRepository userRepository, WalletRepository walletRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils, AuthenticationManager authenticationManager, SequenceGeneratorService sequenceGeneratorService) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.authenticationManager = authenticationManager;
        this.sequenceGeneratorService = sequenceGeneratorService;
    }

    @Override
    public AuthDto.AuthResponse register(AuthDto.RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            logger.warn("Registration failed: User already exists with email {}", request.getEmail());
            throw new com.fpstrends.ecommerce.exception.UserAlreadyExistsException("User already exists with email: " + request.getEmail());
        }

        User user = new User();
        user.setId(sequenceGeneratorService.generateSequence(User.SEQUENCE_NAME));
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : Role.ROLE_USER);

        userRepository.save(user);

        Wallet wallet = new Wallet();
        wallet.setId(sequenceGeneratorService.generateSequence(Wallet.SEQUENCE_NAME));
        wallet.setUser(user);
        wallet.setBalance(java.math.BigDecimal.ZERO);
        walletRepository.save(wallet);

        var jwtToken = jwtUtils.generateToken(user);
        return AuthDto.AuthResponse.builder().token(jwtToken).email(user.getEmail()).role(user.getRole().name()).userId(user.getId()).build();
    }

    @Override
    public AuthDto.AuthResponse login(AuthDto.LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        var user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        var jwtToken = jwtUtils.generateToken(user);
        return AuthDto.AuthResponse.builder().token(jwtToken).email(user.getEmail()).role(user.getRole().name()).userId(user.getId()).build();
    }
}
