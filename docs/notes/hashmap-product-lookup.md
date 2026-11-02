# Optimizing Product Lookup Using HashMap

## Context

In the Order Service domain, we need to validate and update order products using the restaurant's confirmed product information.

The original implementation used nested loops to compare each order product with every restaurant product.

## Original Approach

```java
order.getItems().forEach(orderItem ->
    restaurant.getProducts().forEach(restaurantProduct -> {
        Product currentProduct = orderItem.getProduct();

        if (currentProduct.equals(restaurantProduct)) {
            currentProduct.updateWithConfirmedNameAndPrice(
                restaurantProduct.getName(),
                restaurantProduct.getPrice()
            );
        }
    })
);
```

## Problem

The nested loops perform repeated comparisons between order items and restaurant products.

If the order contains N items and the restaurant has M products, the lookup can require O(N × M) comparisons.

## Solution

Create a HashMap using ProductId as the key and Product as the value.

```java
Map<ProductId, Product> restaurantProducts = new HashMap<>();

for (Product restaurantProduct : restaurant.getProducts()) {
    restaurantProducts.put(
        restaurantProduct.getId(),
        restaurantProduct
    );
}
```

Then retrieve the corresponding restaurant product directly:

```java
Product restaurantProduct =
    restaurantProducts.get(currentProduct.getId());
```

## Result

The implementation avoids nested loops by indexing restaurant products once and looking them up by ProductId.

The average time complexity improves from O(N × M) to O(N + M), assuming typical HashMap lookup performance.

## Key Learnings

- HashMap stores key-value pairs.
- ProductId provides a unique lookup key.
- put() inserts products into the map.
- get() retrieves products by identifier.
- HashMap lookup has average O(1) complexity.
- This approach is useful when repeatedly searching a collection by a unique identifier.