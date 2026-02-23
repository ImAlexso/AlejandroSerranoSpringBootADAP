package org.example.alejandrospringboot.service;

import org.example.alejandrospringboot.dto.ProductoDTO;
import org.example.alejandrospringboot.mapper.ProductoMapper;
import org.example.alejandrospringboot.model.Producto;
import org.example.alejandrospringboot.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    public ProductoService(ProductoRepository productoRepository, ProductoMapper productoMapper) {
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
    }

    public List<ProductoDTO> findAll() {
        return productoRepository.findAll()
                .stream()
                .map(productoMapper::toDTO)
                .toList();
    }

    public ProductoDTO findById(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no existe"));
        return productoMapper.toDTO(producto);
    }


    public List<ProductoDTO> findByCategoria(String categoria) {
        List<Producto> productos = productoRepository.findByCategoriaIgnoreCase(categoria);
//frfjlsfdnsfdlkjnl
        if (productos.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay productos en esa categoría");
        }

        return productos.stream().map(productoMapper::toDTO).toList();
    }
    public List<ProductoDTO> findStockLessThan(Integer stock){
        List<Producto> productos = productoRepository.findStockLessThan(stock);
        if (productos.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay productos en ese stock minimo ");
        }
        return productos.stream().map(productoMapper::toDTO).toList();
    }

}
