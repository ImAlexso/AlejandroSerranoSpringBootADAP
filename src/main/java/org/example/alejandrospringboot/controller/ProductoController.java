package org.example.alejandrospringboot.controller;

import org.example.alejandrospringboot.dto.ProductoDTO;
import org.example.alejandrospringboot.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/api/productos")
class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> getAll() {
        return ResponseEntity.ok(productoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.findById(id));
    }


    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProductoDTO>> getByCategoria(
            @PathVariable String categoria
    ) {
        return ResponseEntity.ok(productoService.findByCategoria(categoria));
    }

    @GetMapping("/stock/{stock}")
    public ResponseEntity<List<ProductoDTO>> getByStock(
            @PathVariable Integer stock
    ){
        return ResponseEntity.ok(productoService.findStockLessThan(stock));
    }
}
