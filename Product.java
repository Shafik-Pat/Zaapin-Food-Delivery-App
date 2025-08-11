package org.tronsof.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product_master")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productId;
    private String productName;
    private String productType;
    private String productCode;
    private String productStrikedPrice;
    private String productDisplayPrice;
    private String productDescription;
    private String recommended;

    @ManyToOne
    @JoinColumn(name = "categoryId")
    private Category category;
    @ManyToOne
    @JoinColumn(name = "outletId")
    private Outlets outletAvailable;
    @ManyToOne
    @JoinColumn(name = "offerCoupanId")
    private OffersCoupans offerAvailable;
    private String image;


    public Product() {
    }

    public Product(int productId, String productName, String productType, String productCode, String productStrikedPrice, String productDisplayPrice, String productDescription, String recommended, Category category, Outlets outletAvailable, OffersCoupans offerAvailable, String image) {
        this.productId = productId;
        this.productName = productName;
        this.productType = productType;
        this.productCode = productCode;
        this.productStrikedPrice = productStrikedPrice;
        this.productDisplayPrice = productDisplayPrice;
        this.productDescription = productDescription;
        this.recommended = recommended;
        this.category = category;
        this.outletAvailable = outletAvailable;
        this.offerAvailable = offerAvailable;
        this.image = image;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductStrikedPrice() {
        return productStrikedPrice;
    }

    public void setProductStrikedPrice(String productStrikedPrice) {
        this.productStrikedPrice = productStrikedPrice;
    }

    public String getProductDisplayPrice() {
        return productDisplayPrice;
    }

    public void setProductDisplayPrice(String productDisplayPrice) {
        this.productDisplayPrice = productDisplayPrice;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getRecommended() {
        return recommended;
    }

    public void setRecommended(String recommended) {
        this.recommended = recommended;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Outlets getOutletAvailable() {
        return outletAvailable;
    }

    public void setOutletAvailable(Outlets outletAvailable) {
        this.outletAvailable = outletAvailable;
    }

    public OffersCoupans getOfferAvailable() {
        return offerAvailable;
    }

    public void setOfferAvailable(OffersCoupans offerAvailable) {
        this.offerAvailable = offerAvailable;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
