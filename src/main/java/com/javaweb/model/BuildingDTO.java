package com.javaweb.model;

public class BuildingDTO {
    private String name;
    private String address;
    private Long numberOfBasement;
    private Long floorArea;
    private Long rentPrice;
    private String rentArea;
    private String managerName;
    private String managerPhoneNumber;
    private String serviceFee;
    private String brokerageFee;

    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public Long getNumberOfBasement() {
        return numberOfBasement;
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

    public String getRentArea() {
        return rentArea;
    }
    
    public void setRentArea(String rentArea) {
        this.rentArea = rentArea;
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
