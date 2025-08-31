package com.ebonycarp.stocky.buysell;

import com.ebonycarp.stocky.buysell.model.BuySellStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BuySellExternalDTO(
    Long id,
    Long inventoryId,
    Float price,
    BigDecimal quantity,
    BuySellStatus status,
    TransactionType buysell,
    LocalDateTime timestamp
) {
}
