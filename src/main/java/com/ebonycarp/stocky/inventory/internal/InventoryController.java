package com.ebonycarp.stocky.inventory.internal;

import com.ebonycarp.stocky.inventory.InventoryExternalService;
import com.ebonycarp.stocky.inventory.model.Inventory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/inventory")
@Slf4j
public class InventoryController {

    @Autowired
    InventoryInternalService inventoryInternalService;

    @Autowired
    InventoryExternalService inventoryExternalService;

    @GetMapping(path = "/v1", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Inventory> getAllInventories() {
        return inventoryInternalService.getAllInventoryItems();
    }

//    @GetMapping(path = "/update", produces = MediaType.APPLICATION_JSON_VALUE)
//    public void updateInventories() {
//        inventoryExternalService.reduceInventoryItemQuantity(1L, new BigDecimal(10));
//    }

}
