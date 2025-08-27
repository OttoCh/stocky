package com.ebonycarp.stocky.buysell.internal;

import com.ebonycarp.stocky.dto.BuySell;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BuySellInternalService {

    private final BuySellRepository buySellRepository;

    public List<BuySell> findAll() {
        return buySellRepository.findAll();
    }

    public Optional<BuySell> findById(Long id) {
        return buySellRepository.findById(id);
    }

    public BuySell save(BuySell buySell) {
        // Check the inventory for the stock item
        return buySellRepository.save(buySell);
    }

    public void deleteById(Long id) {
        buySellRepository.deleteById(id);
    }

    public BuySell getReferenceById(Long id) { return buySellRepository.getReferenceById(id); }

}
