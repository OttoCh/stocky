/**
    Inventory model

    @param None
    @return None
 **/
package com.ebonycarp.stocky.dto;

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

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "INVENTORY_TAG",
        joinColumns = @JoinColumn(name = "inventoryId"),
        inverseJoinColumns = @JoinColumn(name = "tagId")
    )
    private Set<Tag> tags;
}
