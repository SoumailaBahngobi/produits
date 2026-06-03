package com.example.produits.dto;
import lombok.Data;

@Data

public class ProductResponseDTO {
    private String codeDirecteur;
    private Long id;
    private String nom;
    private String description;
    private Double prix;
    private Integer quantiteStock;
    private boolean enRupture;
    private Integer seuilAlert;
    public void setId(Long id) {
        this.id = id;
    }
}
