package com.devsenior.university.model;

public class Faculty {
    
    private Long code;
    private String name;
    private String adress;
    
    public Faculty() {
    }

    public Faculty(String name, String adress, Long code) {
        this.name = name;
        this.adress = adress;
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }

    
}
