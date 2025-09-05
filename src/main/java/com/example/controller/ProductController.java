package com.example.controller;

import com.example.repository.Product;
import com.example.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    // Aquí defino mi controlador, se encargará de recibir las peticiones HTTP y delegarlas al servicio
    private final ProductService productService;

    @RequestMapping
    public List<Product> findAll()
    // Este endpoint devuelve la lista de todos los productos, se accede desde GET /products
    {
        return productService.findAll();
    }

    @RequestMapping("/save")
    public Product save(@RequestBody Product product)
    // Este endpoint guarda un producto en la base de datos
    {
        return productService.save(product);
    }

    @GetMapping("/price-greater-than")
    public List<Product> findByPriceGreaterThan(
            @RequestParam Double price)
    // Este endpoint devuelve todos los productos cuyo precio sea mayor al indicado
    {
        return productService.findByPriceGreaterThan(price);
    }

    @GetMapping("/price-between")
    public List<Product> findByPriceBetween(
            @RequestParam Double priceAfter,
            @RequestParam Double priceBefore)
    // Este endpoint devuelve todos los productos cuyo precio esté en un rango
    {
        return productService.findByPriceBetween(priceAfter, priceBefore);
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id)
    // Este endpoint busca un producto por su id
    {
        return productService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    // Este endpoint elimina un producto según su id
    {
        productService.delete(id);
    }
}
