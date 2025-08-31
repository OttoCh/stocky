package com.ebonycarp.stocky.events;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.math.BigDecimal;

public class AddItemQuantity extends ApplicationEvent  {

    @Getter
    private Long inventoryId;
    @Getter
    private BigDecimal quantity;

    public AddItemQuantity(Object source, Long inventoryId, BigDecimal quantity ) {
        super(source);
        this.inventoryId = inventoryId;
        this.quantity = quantity;

        var abc = 1;
    }

}