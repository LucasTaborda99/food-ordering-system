package com.food.ordering.system.order.service.domain.entity;

import com.food.ordering.system.domain.entity.BaseEntity;
import com.food.ordering.system.domain.valueobjects.Money;
import com.food.ordering.system.order.service.domain.valueobject.OrderItemId;


public class OrderItem extends BaseEntity<OrderItemId> {
    private Order orderId;
    private final Product product;
    private final int quantity;
    private final Money price;
    private final Money subtotal;

    private OrderItem(Builder builder) {
        subtotal = builder.subtotal;
        price = builder.price;
        quantity = builder.quantity;
        product = builder.product;
        orderId = builder.orderId;
        super.setId(builder.orderItemId);
    }

    public Order getOrderId() {
        return orderId;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public Money getPrice() {
        return price;
    }

    public Money getSubtotal() {
        return subtotal;
    }

    public static final class Builder {
        private Money subtotal;
        private Money price;
        private int quantity;
        private Product product;
        private Order orderId;
        private OrderItemId orderItemId;

        private Builder() {
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder subtotal(Money val) {
            subtotal = val;
            return this;
        }

        public Builder price(Money val) {
            price = val;
            return this;
        }

        public Builder quantity(int val) {
            quantity = val;
            return this;
        }

        public Builder product(Product val) {
            product = val;
            return this;
        }

        public Builder orderId(Order val) {
            orderId = val;
            return this;
        }

        public Builder orderItemId(OrderItemId val) {
            orderItemId = val;
            return this;
        }

        public OrderItem build() {
            return new OrderItem(this);
        }
    }
}
