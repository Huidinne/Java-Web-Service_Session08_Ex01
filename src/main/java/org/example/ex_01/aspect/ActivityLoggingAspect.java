package org.example.ex_01.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.example.ex_01.model.InventoryLog;
import org.example.ex_01.repository.InventoryLogRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class ActivityLoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    public ActivityLoggingAspect(InventoryLogRepository inventoryLogRepository) {
        this.inventoryLogRepository = inventoryLogRepository;
    }

    // after successful stockIn
    @AfterReturning("execution(* org.example.ex_01.service.InventoryService.stockIn(..)) && args(sku, quantity, username, role)")
    public void logStockIn(JoinPoint jp, String sku, int quantity, String username, String role) {
        String action = "STOCK_IN";
        String detail = String.format("[%s] - User: %s performed %s successfully. SKU: %s. Quantity changed: %d",
                LocalDateTime.now(), username, action, sku, quantity);
        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(action);
        log.setDetail(detail);
        inventoryLogRepository.save(log);
    }

    // after successful stockOut
    @AfterReturning("execution(* org.example.ex_01.service.InventoryService.stockOut(..)) && args(sku, quantity, username, role)")
    public void logStockOut(JoinPoint jp, String sku, int quantity, String username, String role) {
        String action = "STOCK_OUT";
        String detail = String.format("[%s] - User: %s performed %s successfully. SKU: %s. Quantity changed: %d",
                LocalDateTime.now(), username, action, sku, quantity);
        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(action);
        log.setDetail(detail);
        inventoryLogRepository.save(log);
    }
}

