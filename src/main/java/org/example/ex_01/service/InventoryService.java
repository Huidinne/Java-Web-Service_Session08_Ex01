package org.example.ex_01.service;

import org.example.ex_01.repository.ProductRepository;
import org.example.ex_01.repository.InventoryLogRepository;
import org.example.ex_01.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class InventoryService {

    private final ProductRepository productRepository;
    private final InventoryLogRepository inventoryLogRepository;

    public InventoryService(ProductRepository productRepository, InventoryLogRepository inventoryLogRepository) {
        this.productRepository = productRepository;
        this.inventoryLogRepository = inventoryLogRepository;
    }

    // stockIn: clean business logic only
    public void stockIn(String sku, int quantity, String username, String role) {
        int updated = productRepository.increaseQuantityBySku(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Product not found: " + sku);
        }
    }

    // stockOut: clean business logic only
    public void stockOut(String sku, int quantity, String username, String role) {
        int updated = productRepository.decreaseQuantityBySkuIfEnough(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Not enough stock or product not found for sku: " + sku);
        }
    }

    public Map<String, Object> inspectInventory(String username, String role) {
        Long totalQty = productRepository.totalQuantity();
        Double totalValue = productRepository.totalInventoryValue();
        if (totalQty == null) totalQty = 0L;
        if (totalValue == null) totalValue = 0.0;
        return Map.of("totalQuantity", totalQty, "totalValue", totalValue);
    }

    @Transactional
    public void deleteProduct(Long id, String username, String role) {
        productRepository.deleteById(id);
    }
}

