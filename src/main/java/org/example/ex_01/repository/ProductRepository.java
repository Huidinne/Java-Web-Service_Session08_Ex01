package org.example.ex_01.repository;

import org.example.ex_01.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findBySku(String sku);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity + :quantity where p.sku = :sku")
    int increaseQuantityBySku(@Param("sku") String sku, @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity - :quantity where p.sku = :sku and p.quantity >= :quantity")
    int decreaseQuantityBySkuIfEnough(@Param("sku") String sku, @Param("quantity") int quantity);

    @Query("select sum(p.quantity) from Product p")
    Long totalQuantity();

    @Query("select sum(p.quantity * p.price) from Product p")
    Double totalInventoryValue();
}

