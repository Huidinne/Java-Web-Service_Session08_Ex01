package org.example.ex_01.controller;

import jakarta.validation.Valid;
import org.example.ex_01.dto.StockRequest;
import org.example.ex_01.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/stock-in")
    public ResponseEntity<Void> stockIn(@RequestHeader("X-User") String user,
                                        @RequestHeader("X-Role") String role,
                                        @Valid @RequestBody StockRequest request) {
        inventoryService.stockIn(request.getSku(), request.getQuantity(), user, role);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/stock-out")
    public ResponseEntity<Void> stockOut(@RequestHeader("X-User") String user,
                                         @RequestHeader("X-Role") String role,
                                         @Valid @RequestBody StockRequest request) {
        inventoryService.stockOut(request.getSku(), request.getQuantity(), user, role);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/inspect")
    public ResponseEntity<Map<String, Object>> inspect(@RequestHeader("X-User") String user,
                                                       @RequestHeader("X-Role") String role) {
        Map<String, Object> result = inventoryService.inspectInventory(user, role);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@RequestHeader("X-User") String user,
                                              @RequestHeader("X-Role") String role,
                                              @PathVariable Long id) {
        inventoryService.deleteProduct(id, user, role);
        return ResponseEntity.noContent().build();
    }
}

