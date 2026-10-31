package com.javaweb.repository.entity;

public class BuildingEntity {
    private Long id;
    private String name;
    private Long districtId;
    private String street;
    private String ward;
    private Long numberOfBasement;
    private Long floorArea;
    private Long rentPrice;
    private String rentArea;
    private String managerName;
    private String managerPhoneNumber;
    private String serviceFee;
    private String brokerageFee;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public Long getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Long districtId) {
        this.districtId = districtId;
    }
    
    public String getStreet() {
        return street;
    }
    
    public void setStreet(String street) {
        this.street = street;
    }
    
    public String getWard() {
        return ward;
    }
    
    public void setWard(String ward) {
        this.ward = ward;
    }
    
    public Long getNumberOfBasement() {
        return numberOfBasement;
    }
    
    public String getRentArea() {
        return rentArea;
    }

    public void setRentArea(String rentArea) {
        this.rentArea = rentArea;
    }

    public void setNumberOfBasement(Long numberOfBasement) {
        this.numberOfBasement = numberOfBasement;
    }
    
    public Long getFloorArea() {
        return floorArea;
    }
    
    public void setFloorArea(Long floorArea) {
        this.floorArea = floorArea;
    }
    
    public Long getRentPrice() {
        return rentPrice;
    }
    
    public void setRentPrice(Long rentPrice) {
        this.rentPrice = rentPrice;
    }
    
    public String getManagerName() {
        return managerName;
    }
    
    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }
    
    public String getManagerPhoneNumber() {
        return managerPhoneNumber;
    }
    
    public void setManagerPhoneNumber(String managerPhoneNumber) {
        this.managerPhoneNumber = managerPhoneNumber;
    }
    
    public String getServiceFee() {
        return serviceFee;
    }
    
    public void setServiceFee(String serviceFee) {
        this.serviceFee = serviceFee;
    }
    
    public String getBrokerageFee() {
        return brokerageFee;
    }
    
    public void setBrokerageFee(String brokerageFee) {
        this.brokerageFee = brokerageFee;
    }
}
