package com.example.produits.controller;

import com.example.produits.dto.ProductRequestDTO;
import com.example.produits.dto.ProductResponseDTO;
import com.example.produits.service.ProductService;
import jakarta.validation.Valid; // <-- Ajout de l'import pour la validation
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // <-- Gère RestController

import java.util.List;

@RestController // <-- Changé @Controller par @RestController
@RequestMapping("/api/produits")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponseDTO> listerTous() {
        return productService.obtenirTousLesProduits();
    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> ajouterProduit(@Valid @RequestBody ProductRequestDTO dto) {
        return ResponseEntity.ok(productService.creerProduit(dto));
    }

    @PutMapping("/{id}/sortie")
    public ResponseEntity<ProductResponseDTO> sortieStock(@PathVariable Long id, @RequestParam Integer quantite) {
        return ResponseEntity.ok(productService.destocker(id, quantite));
    }

    @PutMapping("/{id}/entree")
    public ResponseEntity<ProductResponseDTO> entreeStock(@PathVariable Long id, @RequestParam Integer quantite) {
        return ResponseEntity.ok(productService.restocker(id, quantite));
    }
}
