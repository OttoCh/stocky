package com.ebonycarp.stocky;

import com.ebonycarp.stocky.dto.Inventory;
import com.ebonycarp.stocky.inventory.InventoryService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.modulith.test.PublishedEvents;

@ApplicationModuleTest
@RequiredArgsConstructor
public class InventoryIntegrationTest {

    private final InventoryService inventoryService;

    @Test
    void publishInventory(PublishedEvents events) {

        var reference = new Inventory();

        events.ofType(Inventory.class).matching(event -> reference.getId().equals(event.getId()));
    }

}
