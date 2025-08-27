package com.ebonycarp.stocky.dto;

import com.ebonycarp.stocky.buysell.BuySellStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "BUYSELL")
@Entity
public class BuySell {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "inventory_id", nullable = false)
    private Inventory inventory;
    private BigDecimal quantity;
    private Integer price;

    @Enumerated(EnumType.ORDINAL)
    private BuySellStatus status;

    // private Payment payment;
    // private Customer customer;
    // private Merchant merchant;

    @CreatedDate
    private LocalDateTime timestamp;

}
