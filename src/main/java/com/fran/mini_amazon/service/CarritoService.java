package com.fran.mini_amazon.service;
import com.fran.mini_amazon.model.Producto;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
public class CarritoService {
    private List<Producto> productosEnCarrito = new ArrayList<>();


    public void agregarProducto(Producto producto) {
        productosEnCarrito.add(producto);
    }

    public void quitarProductos(Producto producto) {
        productosEnCarrito.remove(producto);
    }

    public List<Producto> obtenerProductos() {
        return productosEnCarrito;
    }

    public Double calcularTotal() {
        return productosEnCarrito.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }

    public void vaciarCarrito() {
        productosEnCarrito.clear();
    }
}
