package com.javaweb.builder;

import java.util.ArrayList;
import java.util.List;

public class BuildingSearchBuilder {
    private String name;
	private String street;
	private String ward;
	private Integer districtId;
	private Integer numberOfBasement;
	private Integer floorArea;
	private String level;
	private Integer rentPriceFrom;
	private Integer rentPriceTo;
	private Integer rentAreaFrom;
	private Integer rentAreaTo;
	private Long brokerageFee;
    private Long serviceFee;
	private String managerName;
	private String managerPhoneNumber;
	private Integer staffId;
	private List<String> typeBuilding = new ArrayList<>();

    private BuildingSearchBuilder(Builder builder) {
        this.name = builder.name;
        this.street = builder.street;
        this.ward = builder.ward;
        this.districtId = builder.districtId;
        this.numberOfBasement = builder.numberOfBasement;
        this.floorArea = builder.floorArea;
        this.level = builder.level;
        this.rentPriceFrom = builder.rentPriceFrom;
        this.rentPriceTo = builder.rentPriceTo;
        this.rentAreaFrom = builder.rentAreaFrom;
        this.rentAreaTo = builder.rentAreaTo;
        this.brokerageFee = builder.brokerageFee;
        this.serviceFee = builder.serviceFee;
        this.managerName = builder.managerName;
        this.managerPhoneNumber = builder.managerPhoneNumber;
        this.staffId = builder.staffId;
        this.typeBuilding = builder.typeBuilding;
    }

    public String getName() {
        return name;
    }

    public String getStreet() {
        return street;
    }
    
    public String getWard() {
        return ward;
    }
    
    public Integer getDistrictId() {
        return districtId;
    }
    
    public Integer getNumberOfBasement() {
        return numberOfBasement;
    }
    
    public Integer getFloorArea() {
        return floorArea;
    }
    
    public String getLevel() {
        return level;
    }
    
    public Integer getRentPriceFrom() {
        return rentPriceFrom;
    }
    
    public Integer getRentPriceTo() {
        return rentPriceTo;
    }
    
    public Integer getRentAreaFrom() {
        return rentAreaFrom;
    }
    
    public Integer getRentAreaTo() {
        return rentAreaTo;
    }
    
    public Long getBrokerageFee() {
        return brokerageFee;
    }
    
    public Long getServiceFee() {
        return serviceFee;
    }
    
    public String getManagerName() {
        return managerName;
    }
    
    public String getManagerPhoneNumber() {
        return managerPhoneNumber;
    }
    
    public Integer getStaffId() {
        return staffId;
    }
    
    public List<String> getTypeBuilding() {
        return typeBuilding;
    }

    public static class Builder {
        private String name;
        private String street;
        private String ward;
        private Integer districtId;
        private Integer numberOfBasement;
        private Integer floorArea;
        private String level;
        private Integer rentPriceFrom;
        private Integer rentPriceTo;
        private Integer rentAreaFrom;
        private Integer rentAreaTo;
        private Long brokerageFee;
        private Long serviceFee;
        private String managerName;
        private String managerPhoneNumber;
        private Integer staffId;
        private List<String> typeBuilding = new ArrayList<>();

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setStreet(String street) {
            this.street = street;
            return this;
        }

        public Builder setWard(String ward) {
            this.ward = ward;
            return this;
        }

        public Builder setDistrictId(Integer districtId) {
            this.districtId = districtId;
            return this;
        }

        public Builder setNumberOfBasement(Integer numberOfBasement) {
            this.numberOfBasement = numberOfBasement;
            return this;
        }

        public Builder setFloorArea(Integer floorArea) {
            this.floorArea = floorArea;
            return this;
        }

        public Builder setLevel(String level) {
            this.level = level;
            return this;
        }

        public Builder setRentPriceFrom(Integer rentPriceFrom) {
            this.rentPriceFrom = rentPriceFrom;
            return this;
        }

        public Builder setRentPriceTo(Integer rentPriceTo) {
            this.rentPriceTo = rentPriceTo;
            return this;
        }

        public Builder setRentAreaFrom(Integer rentAreaFrom) {
            this.rentAreaFrom = rentAreaFrom;
            return this;
        }

        public Builder setRentAreaTo(Integer rentAreaTo) {
            this.rentAreaTo = rentAreaTo;
            return this;
        }

        public Builder setBrokerageFee(Long brokerageFee) {
            this.brokerageFee = brokerageFee;
            return this;
        }

        public Builder setServiceFee(Long serviceFee) {
            this.serviceFee = serviceFee;
            return this;
        }

        public Builder setManagerName(String managerName) {
            this.managerName = managerName;
            return this;
        }

        public Builder setManagerPhoneNumber(String managerPhoneNumber) {
            this.managerPhoneNumber = managerPhoneNumber;
            return this;
        }

        public Builder setStaffId(Integer staffId) {
            this.staffId = staffId;
            return this;
        }

        public Builder setTypeBuilding(List<String> typeBuilding) {
            this.typeBuilding = typeBuilding;
            return this;
        }

        public BuildingSearchBuilder build() {
            return new BuildingSearchBuilder(this);
        }
    }
}
