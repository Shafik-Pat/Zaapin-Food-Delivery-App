package org.tronsof.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "offercoupans_master")
public class OffersCoupans {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int offerCoupanId;
    private String coupanCode;
    private int percentage;
    private String description;
    private LocalDateTime expiryDate;
    private boolean status;
    private String offerImage;

    public OffersCoupans() {
    }

    public OffersCoupans(int offerCoupanId, String coupanCode, int percentage, String description, LocalDateTime expiryDate, boolean status, String offerImage) {
        this.offerCoupanId = offerCoupanId;
        this.coupanCode = coupanCode;
        this.percentage = percentage;
        this.description = description;
        this.expiryDate = expiryDate;
        this.status = status;
        this.offerImage = offerImage;
    }

    public int getOfferCoupanId() {
        return offerCoupanId;
    }

    public void setOfferCoupanId(int offerCoupanId) {
        this.offerCoupanId = offerCoupanId;
    }

    public String getCoupanCode() {
        return coupanCode;
    }

    public void setCoupanCode(String coupanCode) {
        this.coupanCode = coupanCode;
    }

    public int getPercentage() {
        return percentage;
    }

    public void setPercentage(int percentage) {
        this.percentage = percentage;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDateTime expiryDate) {
        this.expiryDate = expiryDate;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getOfferImage() {
        return offerImage;
    }

    public void setOfferImage(String offerImage) {
        this.offerImage = offerImage;
    }
}
