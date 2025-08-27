package com.ebonycarp.stocky.inventory.internal;

import com.ebonycarp.stocky.dto.Inventory;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class InventoryInternalService{

    private final InventoryRepository repository;

    public void addInventoryItem(Inventory inventory) {
        log.info("Adding inventory item: {}", inventory);
        repository.save(inventory);
    }

    public Inventory getOneInventoryItem(Long id) {
        log.info("Retrieving inventory item with ID: {}", id);
        return repository.findById(id).orElse(null);
    }

    public void updateInventoryItem(Inventory inventory) {
        // Logic to update inventory item
        log.info("Updating inventory item: {}", inventory);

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

}
