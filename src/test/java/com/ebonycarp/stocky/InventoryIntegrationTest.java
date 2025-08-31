package com.ebonycarp.stocky;

import com.ebonycarp.stocky.inventory.model.Inventory;
import com.ebonycarp.stocky.inventory.InventoryExternalService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.modulith.test.PublishedEvents;

@ApplicationModuleTest
@RequiredArgsConstructor
public class InventoryIntegrationTest {

    private final InventoryExternalService inventoryExternalService;

    @Test
    void publishInventory(PublishedEvents events) {

        var reference = new Inventory();

        events.ofType(Inventory.class).matching(event -> reference.getId().equals(event.getId()));
    }

}
