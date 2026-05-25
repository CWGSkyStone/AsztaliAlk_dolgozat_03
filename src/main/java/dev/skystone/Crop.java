/*
* File: Crop.java
* Author: Szabó József
* Copyright: 2026, Szabó József
* Group: Szoft-I/N
* Date: 2026-05-25
* Github: https://github.com/CWGSkyStone/
* Licenc: MIT
*/

package dev.skystone;

import java.time.LocalDate;

public class Crop {
    private Integer id;
    private String name;
    private String vineyard;
    private int quantity;
    private LocalDate year;
    public Crop() {
    }

    public Crop(Integer id, String name, LocalDate year, String vineyard, int quantity) {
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

    public LocalDate getYear() {
        return year;
    }

    public void setYear(LocalDate year) {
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