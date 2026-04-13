package com.example.btvnss6.model;

public class Dish {
    private String name;
    private String category;

    // Constructor không tham số (Bắt buộc để Spring Data Binding hoạt động)
    public Dish() {
    }

    // Constructor có tham số để tiện khởi tạo dữ liệu mẫu
    public Dish(String name, String category) {
        this.name = name;
        this.category = category;
    }

    // Getter và Setter (Bắt buộc)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}