package com.algo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/// # AlgorithmEntity
///
/// Représente un algorithme stocké en base de données.
@Entity
@Table(name = "algorithms")
public class AlgorithmEntity {
    @Id
    private String id; // L'identifiant unique (ex: "bubble-sort")

    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(columnDefinition = "TEXT")
    private String fullJson;
    
    private String category;
    
    private LocalDateTime lastSync;

    public AlgorithmEntity() {}

    /// Constructeur avec paramètres.
    ///
    /// @param id identifiant unique.
    /// @param name nom de l'algorithme.
    /// @param description description.
    /// @param category catégorie.
    /// @param fullJson JSON complet de l'algorithme.
    public AlgorithmEntity(String id, String name, String description, String category, String fullJson) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.fullJson = fullJson;
        this.lastSync = LocalDateTime.now();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFullJson() { return fullJson; }
    public void setFullJson(String fullJson) { this.fullJson = fullJson; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDateTime getLastSync() { return lastSync; }
    public void setLastSync(LocalDateTime lastSync) { this.lastSync = lastSync; }

    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        lastSync = LocalDateTime.now();
    }
}
