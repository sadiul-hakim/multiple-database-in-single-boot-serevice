package xyz.sadiulhakim.stock.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.sadiulhakim.stock.model.Stock;

public interface StockRepo extends JpaRepository<Stock, Long> {
}
