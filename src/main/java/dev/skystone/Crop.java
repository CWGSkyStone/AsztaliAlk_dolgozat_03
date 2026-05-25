package dev.skystone;

public class Crop {
    private Integer id;
    private String name;
    private String vineyard;
    private int quantity;
    private int year;
    public Crop() {
    }

    public Crop(Integer id, String name, int year, String vineyard, int quantity) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.vineyard = vineyard;
        this.quantity = quantity;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getVineyard() {
        return vineyard;
    }

    public void setVineyard(String vineyard) {
        this.vineyard = vineyard;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}