package com.example.service;

import com.example.repository.Product;
import com.example.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    // Aquí centralizo la lógica de negocio relacionada con los productos
    private final ProductRepository productRepository;

    public List<Product> findAll()
    // Con este método obtengo todos los productos de la base de datos
    {
        return productRepository.findAll();
    }

    public Product save (Product product)
    // Aquí guardo un producto nuevo o actualizo uno existente en la base de datos
    {
        return productRepository.save(product);
    }

    public void delete(Long id)
    // Con este método elimino un producto según su id
    {
        productRepository.deleteById(id);
    }

    public Product findById(Long id)
    // Este método busca un producto por su id, si no lo encuentra, devuelve null
    {
        return productRepository.findById(id).orElse(null);
    }

    public List<Product> findByPriceGreaterThan(Double price)
    // Aquí obtengo todos los productos cuyo precio sea mayor al valor indicado
    {
        return productRepository.findByPriceGreaterThan(price);
    }

    public List<Product> findByPriceBetween(Double priceAfter, Double priceBefore)
    // Con este método busco los productos cuyo precio esté dentro de un rango
    {
        return productRepository.findByPriceBetween(priceAfter, priceBefore);
    }
}
