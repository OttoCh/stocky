package com.ebonycarp.stocky.buysell;

import com.ebonycarp.stocky.buysell.events.NewTransaction;
import com.ebonycarp.stocky.buysell.internal.BuySellInternalService;
import com.ebonycarp.stocky.dto.BuySell;
import com.ebonycarp.stocky.inventory.InventoryService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
@Slf4j
public class BuySellService {

    private final BuySellInternalService buySellInternalService;
    private final ApplicationEventPublisher events;
    private final InventoryService inventoryService;

    public void initData() {
        log.info("Generate some basic data for this services");
        BuySell buySell = new BuySell();
        buySell.setInventory(inventoryService.getReferenceById(1L));
        buySell.setPrice(1000);
        buySell.setQuantity(new BigDecimal(10));
        buySell.setStatus(BuySellStatus.WAITING_FOR_PAYMENT);

        processBuySell(buySell);
    }


    public void processBuySell(BuySell buySell) {
        // A transaction is created and saved to the database
        // Check the inventory for the stock item
        buySellInternalService.save(buySell);
        log.info("Publish Buy Sel Event {}", buySell);
        events.publishEvent(new NewTransaction(this, buySell));
    }


}
