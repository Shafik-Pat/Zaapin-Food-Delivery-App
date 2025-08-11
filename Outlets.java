package org.tronsof.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "outlet_master")
public class Outlets {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int outletId;
    private String location;
    private String pinCode;

    public Outlets() {
    }

    public Outlets(int outletId, String location, String pinCode) {
        this.outletId = outletId;
        this.location = location;
        this.pinCode = pinCode;
    }

    public int getOutletId() {
        return outletId;
    }

    public void setOutletId(int outletId) {
        this.outletId = outletId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }
}
