/**
    Inventory model

    @param None
    @return None
 **/
package com.ebonycarp.stocky.inventory.model;

import com.ebonycarp.stocky.inventory.InventoryDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "INVENTORY")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String unit;
    private BigDecimal quantity;
    private String description;

    @LastModifiedDate
    private LocalDateTime lastUpdated;

    private Set<Long> tagId;

    public static InventoryDTO convert(Inventory inventory) {
        return new InventoryDTO(
                inventory.getId(),
                inventory.getName(),
                inventory.getUnit(),
                inventory.getQuantity(),
                inventory.getDescription(),
                inventory.getLastUpdated(),
                inventory.getTagId()
        );
    }

    public static Inventory convert(InventoryDTO inventoryDTO) {
        return new Inventory(
                inventoryDTO.id(),
                inventoryDTO.name(),
                inventoryDTO.unit(),
                inventoryDTO.quantity(),
                inventoryDTO.description(),
                inventoryDTO.lastUpdated(),
                inventoryDTO.tagId()
        );
    }

}
