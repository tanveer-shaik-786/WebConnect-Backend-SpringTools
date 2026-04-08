package com.medconnect.backend.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "inventory")
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Persisted in legacy {@code name} column for DB compatibility. */
    @Column(name = "name", nullable = false, length = 255)
    private String medicineName;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(length = 64)
    private String unit;

    @Column(length = 100)
    private String category;

    /** Low-stock warning; defaults to 10 when persisting if unset. */
    @Column(name = "min_threshold")
    private Integer minThreshold = 10;

    @PrePersist
    public void prePersist() {
        if (minThreshold == null) {
            minThreshold = 10;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    /** Alias for compatibility with older code paths. */
    public String getName() {
        return medicineName;
    }

    /** Alias for compatibility with older code paths. */
    public void setName(String name) {
        this.medicineName = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getMinThreshold() {
        return minThreshold;
    }

    public void setMinThreshold(Integer minThreshold) {
        this.minThreshold = minThreshold;
    }
}
