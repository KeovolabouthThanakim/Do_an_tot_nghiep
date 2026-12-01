package com.zazashop.demo.repository;

import com.zazashop.demo.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    List<StockMovement> findTop100ByOrderByCreatedAtDescIdDesc();

    List<StockMovement> findTop200ByProductIdOrderByCreatedAtDescIdDesc(Long productId);
}
