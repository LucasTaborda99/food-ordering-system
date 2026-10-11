# ADR-001: Money Representation and Precision

* **Status:** Accepted
* **Date:** 2026-10-10

## Context

The Food Ordering System processes monetary values in several business operations, including order totals, item prices, payments, and financial calculations.

Using floating-point types such as `float` or `double` can introduce precision errors in financial calculations. We need a consistent representation of money and a clear policy for decimal precision and rounding across the system.

## Decision

We will represent monetary amounts using Java's `BigDecimal` type and encapsulate monetary behavior in a dedicated `Money` Value Object within the domain layer.

The `Money` class will:

* Use `BigDecimal` to represent monetary amounts.
* Provide domain operations such as addition, subtraction, multiplication, and comparisons.
* Apply a scale of two decimal places to arithmetic results.
* Use `RoundingMode.HALF_EVEN` when rounding results to two decimal places.
* Protect its internal state through encapsulation and immutability.
* Implement value-based equality.

## Rationale

* **Precision:** `BigDecimal` avoids the binary floating-point representation issues associated with `float` and `double`.
* **Domain expressiveness:** A dedicated `Money` Value Object makes monetary operations explicit and centralizes their behavior.
* **Consistency:** A shared implementation helps prevent different parts of the system from applying inconsistent arithmetic and rounding rules.
* **Maintainability:** Changes to monetary behavior can be made in one place instead of being duplicated across domain classes.

## Consequences

### Positive

* Monetary calculations use decimal arithmetic.
* Domain code expresses monetary operations through the `Money` type.
* Rounding behavior can be centralized and tested.
* The design follows Value Object principles by encapsulating a value and its operations.

### Trade-offs and considerations

* `BigDecimal` requires an explicit rounding policy for operations that produce fractional results.
* The scale and rounding policy must be consistent with the business requirements.
* Currency support may need to be introduced if the system handles multiple currencies.
* Serialization, persistence, and API contracts must preserve monetary precision.
* Business rules must determine whether negative amounts are allowed in each context.

## Implementation Notes

* Use `BigDecimal` rather than `double` or `float` for monetary values.
* Prefer `BigDecimal.valueOf(...)` when constructing values from primitive numeric inputs.
* Validate monetary inputs and method arguments.
* Define how scale affects equality and normalization.
* Add unit tests for arithmetic operations, rounding, comparisons, and equality.

## References

* Java `BigDecimal` API: https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigDecimal.html
