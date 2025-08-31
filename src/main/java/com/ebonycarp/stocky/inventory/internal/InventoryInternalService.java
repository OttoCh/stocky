package com.ebonycarp.stocky.inventory.internal;

import com.ebonycarp.stocky.buysell.BuySellExternalDTO;
import com.ebonycarp.stocky.buysell.TransactionType;
import com.ebonycarp.stocky.inventory.InventoryInternalAPI;
import com.ebonycarp.stocky.inventory.model.Inventory;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class InventoryInternalService implements InventoryInternalAPI {

    private final InventoryRepository repository;

    public Inventory addInventoryItem(Inventory inventory) {
        log.info("Adding inventory item: {}", inventory);
        return repository.save(inventory);
    }

    public Inventory getById(Long id) {
        log.info("Retrieving inventory item with ID: {}", id);
        return repository.findById(id).orElse(null);
    }

    public Inventory save(Inventory inventory) {
        // Logic to update inventory item
        log.info("Updating inventory item: {}", inventory);
        return repository.save(inventory);
    }

    public List<Inventory> findAll() {
        return repository.findAll();
    }

    public void deleteInventoryItem(Long id) {
        // Logic to delete inventory item
        log.info("Deleting inventory item with ID: {}", id);
    }

    public List<Inventory> getAllInventoryItems() {
        // Logic to retrieve all inventory items
        log.info("Retrieving all inventory items");
        return List.of(); // Placeholder for actual implementation
    }

    public Inventory getReferenceById(Long id) {
        return repository.getReferenceById(id);
    }

    public Inventory increaseInventoryItemQuantity(Long id, BigDecimal quantity) {
        Inventory inventory = getById(id);
        if (inventory == null) {
            log.warn("Inventory item with ID {} not found", id);
            return null;
        }
        inventory.setQuantity(inventory.getQuantity().add(quantity));
        log.info("Add inventory item quantity for ID {} by {}", id, quantity);
        return save(inventory);
    }

    public Inventory reduceInventoryItemQuantity(Long id, BigDecimal quantity) {
        Inventory inventory = getById(id);
        if (inventory == null) {
            log.warn("Inventory item with ID {} not found", id);
            return null;
        }
        // TODO: tell someone when the stock is MINUS
        inventory.setQuantity(inventory.getQuantity().subtract(quantity));
        log.info("Reduced inventory item quantity for ID {} by {}", id, quantity);
        return save(inventory);
    }

    public Inventory handleNewTransaction(BuySellExternalDTO buySellExternalDTO) {
        log.info("[INTERNAL] Found {} transaction for inventoryId {}", buySellExternalDTO.buysell(), buySellExternalDTO.inventoryId());
        Inventory updatedInventory = null;
        if(buySellExternalDTO.buysell().equals(TransactionType.BUY)) {
            // Transaksi buy, increase item quantity
            updatedInventory = increaseInventoryItemQuantity(buySellExternalDTO.inventoryId(), buySellExternalDTO.quantity());
        }
        else {
            // Transaksi sell, increase item quantity
            updatedInventory = reduceInventoryItemQuantity(buySellExternalDTO.inventoryId(), buySellExternalDTO.quantity());
        }
        return updatedInventory;
    }

}
