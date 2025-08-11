package org.tronsof.Entity;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class ProductDTO {
    private int productId;
    private String productName;
    private String productType;
    private String productCode;
    private String productStrikedPrice;
    private String productDisplayPrice;
    private String productDescription;
    private String recommended;

    private String category;

    private String outletAvailable;

    private String offerAvailable;
    private String image;

}
