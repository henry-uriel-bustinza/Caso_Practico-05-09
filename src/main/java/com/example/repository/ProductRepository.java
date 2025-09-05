package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    // Creo una interfaz llamada ProductRepository que hereda de JpaRepository
    // Le indico que trabajará con la entidad Product y que el tipo de su id es Long
    // Gracias a esto, Spring Data JPA me genera automáticamente consultas básicas a la base de datos
    // Declaro un método para obtener todos los productos cuyo precio sea mayor al valor que reciba
    List<Product> findByPriceGreaterThan(Double price);
    // Declaro un método para obtener todos los productos cuyo precio esté entre dos valores dados
    List<Product> findByPriceBetween(Double priceAfter, Double priceBefore);
}
