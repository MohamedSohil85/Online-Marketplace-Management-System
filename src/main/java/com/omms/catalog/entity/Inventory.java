package com.omms.catalog.entity;



import com.omms.seller.entity.ProductOffer;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "inventories")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "offer_id",
            nullable = false,
            unique = true
    )
    private ProductOffer offer;

    @Column(nullable = false)
    private int quantityOnHand = 0;

    @Column(nullable = false)
    private int reservedQuantity = 0;

    @Version
    private Long version;

    public Inventory() {
    }

    @Transient
    public int getAvailableQuantity() {
        return quantityOnHand - reservedQuantity;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public ProductOffer getOffer() {
        return offer;
    }

    public void setOffer(ProductOffer offer) {
        this.offer = offer;
    }

    public int getQuantityOnHand() {
        return quantityOnHand;
    }

    public void setQuantityOnHand(int quantityOnHand) {
        this.quantityOnHand = quantityOnHand;
    }

    public int getReservedQuantity() {
        return reservedQuantity;
    }

    public void setReservedQuantity(int reservedQuantity) {
        this.reservedQuantity = reservedQuantity;
    }

    public Long getVersion() {
        return version;
    }
}
