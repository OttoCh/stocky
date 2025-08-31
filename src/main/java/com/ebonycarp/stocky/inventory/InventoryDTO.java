package com.ebonycarp.stocky.inventory;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

public record InventoryDTO(
        Long id,
        String name,
        String unit,
        BigDecimal quantity,
        String description,
        LocalDateTime lastUpdated,
        Set<Long> tagId
) {
}
