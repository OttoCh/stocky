package com.ebonycarp.stocky.buysell;

import com.ebonycarp.stocky.buysell.model.BuySellStatus;
import com.ebonycarp.stocky.events.NewTransaction;
import com.ebonycarp.stocky.buysell.model.BuySell;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class BuySellExternalService implements BuySellExternalAPI {

    private final BuySellInternalAPI buySellInternalAPI;
    private final ApplicationEventPublisher events;

    public void initData() {
        log.info("Generate some basic data for this services");
        BuySell buySell = new BuySell();
        buySell.setInventoryId(1L);
        buySell.setPrice(1000f);
        buySell.setQuantity(new BigDecimal(10));
        buySell.setStatus(BuySellStatus.WAITING_FOR_PAYMENT);
        createNewTransaction(BuySell.convert(buySell));
    }

    public BuySellExternalDTO getById(Long id) {
        BuySell buySell = buySellInternalAPI.getById(id);
        return BuySell.convert(buySell);
    }

    public List<BuySellExternalDTO> findAll() {
        List<BuySell> allTransaction = buySellInternalAPI.findAll();
        return allTransaction.stream().map(BuySell::convert).toList();

    }

    public BuySellExternalDTO createNewTransaction(BuySellExternalDTO buySellExternalDTO) {
        // A transaction is created and saved to the database
        // Check the inventory for the stock item
        // I dont think we should do a database call on an external API isn't it?
        log.info("[EXTERNAL] Create new transaction {}", buySellExternalDTO);
        BuySell newTransaction = BuySell.convert(buySellExternalDTO);
        buySellInternalAPI.createNewTransaction(newTransaction);
        events.publishEvent(new NewTransaction(this, buySellExternalDTO));
        return BuySell.convert(newTransaction);
    }


}
