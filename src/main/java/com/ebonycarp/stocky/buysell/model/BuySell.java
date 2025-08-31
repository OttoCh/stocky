package com.ebonycarp.stocky.buysell.model;

import com.ebonycarp.stocky.buysell.BuySellExternalDTO;
import com.ebonycarp.stocky.buysell.TransactionType;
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

    private Long inventoryId;
    private BigDecimal quantity;
    private Float price;

    @Enumerated(EnumType.ORDINAL)
    private BuySellStatus status;

    @Enumerated(EnumType.STRING)
    private TransactionType buysell;

    // private Payment payment;
    // private Customer customer;
    // private Merchant merchant;

    @CreatedDate
    private LocalDateTime timestamp;

    public static BuySellExternalDTO convert(BuySell buySell) {
        return new BuySellExternalDTO(
                buySell.getId(),
                buySell.getInventoryId(),
                buySell.getPrice(),
                buySell.getQuantity(),
                buySell.getStatus(),
                buySell.getBuysell(),
                buySell.getTimestamp()
        );
    }

    public static BuySell convert(BuySellExternalDTO buySellExternalDTO) {
        return new BuySell(
                buySellExternalDTO.id(),
                buySellExternalDTO.inventoryId(),
                buySellExternalDTO.quantity(),
                buySellExternalDTO.price(),
                buySellExternalDTO.status(),
                buySellExternalDTO.buysell(),
                buySellExternalDTO.timestamp()
        );
    }

}
