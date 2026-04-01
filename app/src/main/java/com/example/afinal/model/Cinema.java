package com.example.afinal.model;

public class Cinema {
    private int id;
    private String name;
    private String image;
    private String location;
    private String phone;

    public Cinema(int id, String name, String image, String location, String phone) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.location = location;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public String getLocation() {
        return location;
    }

    public String getPhone() {
        return phone;
    }
}
