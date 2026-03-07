
package com.otto.product.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(

    @NotBlank(message="Name is required")
    String name,

    String description,

    @NotNull(message="Price is required")
    @DecimalMin(value="0.01", message="Price must be greater than 0")
    BigDecimal price,

    Boolean available
) {}
