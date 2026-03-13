package com.klu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "product")
public class Product {

    @Id
    private int pid;
    private String pname;
    private String description;
    private double price;
    private int quantity;

    // Required by Hibernate
    public Product() {
    }

    public Product(int pid, String pname, String description, double price, int quantity) {
        this.pid = pid;
        this.pname = pname;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Product [pid=" + pid + ", pname=" + pname + ", description=" + description +
                ", price=" + price + ", quantity=" + quantity + "]";
    }
}