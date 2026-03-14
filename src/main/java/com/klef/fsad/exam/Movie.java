package com.klef.fsad.exam;


import jakarta.persistence.*;

@Entity
@Table(name="movie")
public class Movie
{
    @Id
    int id;

    String name;
    String date;
    String status;
    double price;

    public Movie() {}

    public Movie(int id, String name, String date, String status, double price)
    {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}


