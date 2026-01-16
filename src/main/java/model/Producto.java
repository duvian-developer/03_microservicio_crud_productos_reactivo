package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Producto {
    
    private int codigoProducto;
    private String nombreProducto;
    private String categoriaProducto;
    private double precio;
    private int stock;
}

