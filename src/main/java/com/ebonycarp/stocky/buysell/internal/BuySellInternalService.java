package com.ebonycarp.stocky.buysell.internal;

import com.ebonycarp.stocky.buysell.BuySellInternalAPI;
import com.ebonycarp.stocky.buysell.model.BuySell;
import com.ebonycarp.stocky.buysell.model.BuySellStatus;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class BuySellInternalService implements BuySellInternalAPI {

    private final BuySellRepository buySellRepository;

    public List<BuySell> findAll() {
        return buySellRepository.findAll();
    }

    public BuySell save(BuySell buySell) {
        // Check the inventory for the stock item
        return buySellRepository.save(buySell);
    }

    public void deleteById(Long id) {
        buySellRepository.deleteById(id);
    }

    public BuySell getReferenceById(Long id) { return buySellRepository.getReferenceById(id); }

    public BuySell getById(Long id) {
        return buySellRepository.findById(id).orElseThrow();
    }

    public BuySell createNewTransaction(BuySell buySell) {
        // Sanitize input
        buySell.setTimestamp(LocalDateTime.now());
        buySell.setStatus(BuySellStatus.WAITING_FOR_CONFIRMATION);
        log.info("[INTERNAL] Create new transaction: {}", buySell);
        return buySellRepository.save(buySell);
    }

}
