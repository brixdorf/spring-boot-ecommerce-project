package com.fpstrends.ecommerce.dto;

import com.fpstrends.ecommerce.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthDto {

    public static class RegisterRequest {
        @NotBlank(message = "Full name is required")
        private String fullName;

        @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        private String email;

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        private String password;

        private Role role;

        public RegisterRequest() {
        }

        public RegisterRequest(String fullName, String email, String password, Role role) {
            this.fullName = fullName;
            this.email = email;
            this.password = password;
            this.role = role;
        }

        public static Builder builder() {
            return new Builder();
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public Role getRole() {
            return role;
        }

        public void setRole(Role role) {
            this.role = role;
        }

        public static class Builder {
            private String fullName;
            private String email;
            private String password;
            private Role role;

            public Builder fullName(String fullName) {
                this.fullName = fullName;
                return this;
            }

            public Builder email(String email) {
                this.email = email;
                return this;
            }

            public Builder password(String password) {
                this.password = password;
                return this;
            }

            public Builder role(Role role) {
                this.role = role;
                return this;
            }

            public RegisterRequest build() {
                return new RegisterRequest(fullName, email, password, role);
            }
        }
    }

    public static class LoginRequest {
        @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        private String email;

        @NotBlank(message = "Password is required")
        private String password;

        public LoginRequest() {
        }

        public LoginRequest(String email, String password) {
            this.email = email;
            this.password = password;
        }

        public static Builder builder() {
            return new Builder();
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public static class Builder {
            private String email;
            private String password;

            public Builder email(String email) {
                this.email = email;
                return this;
            }

            public Builder password(String password) {
                this.password = password;
                return this;
            }

            public LoginRequest build() {
                return new LoginRequest(email, password);
            }
        }
    }

    public static class AuthResponse {
        private String token;
        private String email;
        private String role;
        private Long userId;

        public AuthResponse() {
        }

        public AuthResponse(String token, String email, String role, Long userId) {
            this.token = token;
            this.email = email;
            this.role = role;
            this.userId = userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public Long getUserId() {
            return userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public static class Builder {
            private String token;
            private String email;
            private String role;
            private Long userId;

            public Builder token(String token) {
                this.token = token;
                return this;
            }

            public Builder email(String email) {
                this.email = email;
                return this;
            }

            public Builder role(String role) {
                this.role = role;
                return this;
            }

            public Builder userId(Long userId) {
                this.userId = userId;
                return this;
            }

            public AuthResponse build() {
                return new AuthResponse(token, email, role, userId);
            }
        }
    }
}
