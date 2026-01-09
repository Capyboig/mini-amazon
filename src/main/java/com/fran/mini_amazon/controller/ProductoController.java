package com.fran.mini_amazon.controller;

import com.fran.mini_amazon.model.Producto;
import com.fran.mini_amazon.repository.ProductoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class ProductoController {

    private final ProductoRepository repository;

    public ProductoController(ProductoRepository repository) {
        this.repository = repository;
    }

    // 1. PÁGINA DE INICIO (Esta ya te funciona)
    @GetMapping("/")
    public String irAlInicio(Model model) {
        List<Producto> listaProductos = repository.findAll();
        model.addAttribute("misProductos", listaProductos);
        return "index";
    }


    @GetMapping("/producto/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {

        Producto productoEncontrado = repository.findById(id).orElse(null);


        model.addAttribute("producto", productoEncontrado);


        return "detalle";
    }
}