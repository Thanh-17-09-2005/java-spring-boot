package com.javaweb.repository.entity;

public class RentAreaEntity {
    private Long id;
    private String value;
    private Long builingId;
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getValue() {
        return value;
    }
    
    public void setValue(String value) {
        this.value = value;
    }
    
    public Long getBuilingId() {
        return builingId;
    }
    
    public void setBuilingId(Long builingId) {
        this.builingId = builingId;
    }
}
