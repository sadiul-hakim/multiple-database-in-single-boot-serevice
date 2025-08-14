package xyz.sadiulhakim;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import xyz.sadiulhakim.stock.repository.StockRepo;
import xyz.sadiulhakim.system.repository.CustomerRepo;

@RestController
@SpringBootApplication
public class Application {

    private final CustomerRepo customerRepo;
    private final StockRepo stockRepo;

    public Application(CustomerRepo customerRepo, StockRepo stockRepo) {
        this.customerRepo = customerRepo;
        this.stockRepo = stockRepo;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @GetMapping("/customers")
    public ResponseEntity<?> findAllCustomers() {
        return ResponseEntity.ok(customerRepo.findAll());
    }

    @GetMapping("/stocks")
    public ResponseEntity<?> findAllStocks() {
        return ResponseEntity.ok(stockRepo.findAll());
    }
}
