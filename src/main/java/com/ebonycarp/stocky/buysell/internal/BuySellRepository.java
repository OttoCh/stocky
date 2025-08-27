package com.ebonycarp.stocky.buysell.internal;

import com.ebonycarp.stocky.dto.BuySell;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BuySellRepository extends JpaRepository<BuySell, Long> {
}
