package com.ebonycarp.stocky.inventory.internal;

import com.ebonycarp.stocky.inventory.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}

