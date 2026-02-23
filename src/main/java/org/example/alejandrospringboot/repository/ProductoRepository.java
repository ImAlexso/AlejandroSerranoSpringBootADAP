package org.example.alejandrospringboot.repository;

import org.example.alejandrospringboot.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByCategoriaIgnoreCase(String categoria);
    List<Producto> findStockLessThan(Integer stock);
}
