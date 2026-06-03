package com.example.produits.dto;
import lombok.Data;
@Data
public class ProductRequestDTO {
    private Long id;
    private String codeDirecteur;
    private String nom;
    private String description;
    private Double prix;
    private Integer quantiteStock;
    private boolean enRupture;
    private Integer seuilAlerte;

    public Integer getSeuilAlerte() {
        return this.seuilAlerte;
    }
}
