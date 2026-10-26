package com.javaweb.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ErrorResponesDTO {
    private String error;
    private List<Map<String, String>> details = new ArrayList<>();
    
    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public List<Map<String, String>> getDetails() {
        return details;
    }

    public void setDetails(List<Map<String, String>> details) {
        this.details = details;
    }
}
