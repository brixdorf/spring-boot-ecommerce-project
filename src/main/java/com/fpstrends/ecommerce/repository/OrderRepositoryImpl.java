package com.fpstrends.ecommerce.repository;

import com.fpstrends.ecommerce.model.Order;
import com.fpstrends.ecommerce.model.OrderStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.data.mongodb.core.aggregation.Aggregation.*;

@Repository
public class OrderRepositoryImpl implements OrderRepositoryCustom {

    private final MongoTemplate mongoTemplate;

    public OrderRepositoryImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public Double calculateTotalRevenue() {
        Aggregation aggregation = newAggregation(match(Criteria.where("status").in(OrderStatus.PAID, OrderStatus.DELIVERED)), group().sum("totalAmount").as("totalRevenue"));

        AggregationResults<org.bson.Document> results = mongoTemplate.aggregate(aggregation, "orders", org.bson.Document.class);
        org.bson.Document result = results.getUniqueMappedResult();
        if (result != null && result.get("totalRevenue") != null) {
            Object rev = result.get("totalRevenue");
            if (rev instanceof java.math.BigDecimal) {
                return ((java.math.BigDecimal) rev).doubleValue();
            } else if (rev instanceof org.bson.types.Decimal128) {
                return ((org.bson.types.Decimal128) rev).doubleValue();
            } else if (rev instanceof Double) {
                return (Double) rev;
            }
        }
        return 0.0;
    }

    @Override
    public Long countCompletedOrders() {
        Query query = new Query(Criteria.where("status").in(OrderStatus.PAID, OrderStatus.DELIVERED));
        return mongoTemplate.count(query, Order.class);
    }

    @Override
    public List<Object[]> findMostSoldProducts(Pageable pageable) {
        Aggregation aggregation = newAggregation(match(Criteria.where("status").in(OrderStatus.PAID, OrderStatus.DELIVERED)), unwind("items"), group("items.product.$id").first("items.productName").as("name").sum("items.quantity").as("totalSold"), sort(Sort.Direction.DESC, "totalSold"), skip(pageable.getOffset()), limit(pageable.getPageSize()));

        AggregationResults<org.bson.Document> results = mongoTemplate.aggregate(aggregation, "orders", org.bson.Document.class);

        return results.getMappedResults().stream().map(doc -> new Object[]{doc.get("_id"), doc.getString("name"), doc.get("totalSold")}).collect(Collectors.toList());
    }
}
