package com.example.produits.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "produits")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codeDirecteur; // Code barre ou SKU (ex: REF-123)

    @Column(nullable = false)
    private String nom;

    private String description;

    @Column(nullable = false)
    private Double prix;
    @Column(nullable = false)
    private Integer quantiteStock;

    @Column(nullable = false)
    private Integer seuilAlerte;


}
