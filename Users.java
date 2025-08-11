package org.tronsof.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users_master")
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int usersId;
    private String role;
    private String userFullName;
    private String mobileNumber;
    private String email;
    private String flatNo;
    private String buildingName;
    private String streetName;
    private String landmark;
    private String pincode;
    private String adharNumber;
    private String adharImage;
    private String userImage;
    private String status;

    public Users() {
    }

    public Users(int usersId, String role, String userFullName, String mobileNumber, String email, String flatNo, String buildingName, String streetName, String landmark, String pincode, String adharNumber, String adharImage, String userImage, String status) {
        this.usersId = usersId;
        this.role = role;
        this.userFullName = userFullName;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.flatNo = flatNo;
        this.buildingName = buildingName;
        this.streetName = streetName;
        this.landmark = landmark;
        this.pincode = pincode;
        this.adharNumber = adharNumber;
        this.adharImage = adharImage;
        this.userImage = userImage;
        this.status = status;
    }

    public int getUsersId() {
        return usersId;
    }

    public void setUsersId(int usersId) {
        this.usersId = usersId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFlatNo() {
        return flatNo;
    }

    public void setFlatNo(String flatNo) {
        this.flatNo = flatNo;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getLandmark() {
        return landmark;
    }

    public void setLandmark(String landmark) {
        this.landmark = landmark;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getAdharNumber() {
        return adharNumber;
    }

    public void setAdharNumber(String adharNumber) {
        this.adharNumber = adharNumber;
    }

    public String getAdharImage() {
        return adharImage;
    }

    public void setAdharImage(String adharImage) {
        this.adharImage = adharImage;
    }

    public String getUserImage() {
        return userImage;
    }

    public void setUserImage(String userImage) {
        this.userImage = userImage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
