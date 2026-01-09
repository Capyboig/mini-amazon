package com.fran.mini_amazon.controller;
import com.fran.mini_amazon.model.Producto;
import com.fran.mini_amazon.repository.ProductoRepository;
import com.fran.mini_amazon.service.CarritoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@Controller
public class CarritoController {
    private final CarritoService carritoService;
    private final ProductoRepository productoRepository;

    public CarritoController(CarritoService carritoService, ProductoRepository productoRepository) {
        this.carritoService = carritoService;
        this.productoRepository = productoRepository;

    }

    @GetMapping("/carrito")
    public String verCarrito(Model model) {
        model.addAttribute("items", carritoService.obtenerProductos());
        model.addAttribute("total", carritoService.calcularTotal());

        return "carrito";
    }


    @GetMapping("/carrito/agregar/{id}")
    public String agregarAlCarrito(@PathVariable long id) {
        Producto producto = productoRepository.findById(id).orElse(null);

        if (producto != null) {

            carritoService.agregarProducto(producto);
            System.out.println("Producto añadido: " + producto.getNombre());


        }
        return "redirect:/carrito";
    }


    @GetMapping("/carrito/vaciar")
    public String vaciar() {
        carritoService.vaciarCarrito();
        return "redirect:/carrito";
    }
}
