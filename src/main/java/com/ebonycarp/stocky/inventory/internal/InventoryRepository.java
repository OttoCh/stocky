package com.ebonycarp.stocky.inventory.internal;

import com.ebonycarp.stocky.dto.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}

