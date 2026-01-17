package model;

public class Product {
    private String name;
    private String imgSrc;
    private double price;
    private String color;

    public String get_name() {
        return name;
    }

    public void set_name(String name) {
        this.name = name;
    }

    public String get_imgSrc() {
        return imgSrc;
    }

    public void set_imgSrc(String imgSrc) {
        this.imgSrc = imgSrc;
    }

    public double get_price() {
        return price;
    }

    public void set_price(double price) {
        this.price = price;
    }

    public String get_color() {
        return color;
    }

    public void set_color(String color) {
        this.color = color;
    }
}
