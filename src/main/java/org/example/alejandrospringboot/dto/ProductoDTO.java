package org.example.alejandrospringboot.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@JsonPropertyOrder({
        "id", "nombre", "precio", "stock", "categoria"
})
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class ProductoDTO {
    private Long id;
    private String nombre;
    private BigDecimal precio;
    private Integer stock;
    private String categoria;
}