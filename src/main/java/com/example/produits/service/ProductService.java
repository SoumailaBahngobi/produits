package com.example.produits.service;

import com.example.produits.dto.ProductRequestDTO;  // <-- Import ajouté
import com.example.produits.dto.ProductResponseDTO;
import com.example.produits.model.Product;
import com.example.produits.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    // 1. AJOUT DE L'ATTRIBUT DE CLASSE MANQUANT :
    private final ProductRepository productRepository;

    // 2. Le constructeur peut maintenant lier correctement le paramètre à l'attribut
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private ProductResponseDTO mapToResponse(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setCodeDirecteur(product.getCodeDirecteur());
        dto.setNom(product.getNom());
        dto.setDescription(product.getDescription());
        dto.setPrix(product.getPrix());
        dto.setQuantiteStock(product.getQuantiteStock());
        dto.setEnRupture(product.getQuantiteStock() <= product.getSeuilAlerte());
        return dto;
    }

    public List<ProductResponseDTO> obtenirTousLesProduits() {
        return productRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ProductResponseDTO creerProduit(ProductRequestDTO dto) {
        Product product = new Product(null, dto.getCodeDirecteur(), dto.getNom(),
                dto.getDescription(), dto.getPrix(),
                dto.getQuantiteStock(), dto.getSeuilAlerte());
        return mapToResponse(productRepository.save(product));
    }

    @Transactional
    public ProductResponseDTO destocker(Long id, Integer quantiteSortante) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        if (product.getQuantiteStock() < quantiteSortante) {
            throw new IllegalArgumentException("Stock insuffisant pour cette opération");
        }

        product.setQuantiteStock(product.getQuantiteStock() - quantiteSortante);
        return mapToResponse(productRepository.save(product));
    }

    @Transactional
    public ProductResponseDTO restocker(Long id, Integer quantiteEntrante) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        product.setQuantiteStock(product.getQuantiteStock() + quantiteEntrante);
        return mapToResponse(productRepository.save(product));
    }
}
