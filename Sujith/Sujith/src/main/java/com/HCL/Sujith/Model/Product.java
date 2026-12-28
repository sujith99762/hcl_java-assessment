
package com.HCL.Sujith.Model;

import jakarta.persistence.*;
        import jakarta.validation.constraints.*;


@Entity
@Table(name = "items")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotBlank(message = "product name is required..")
    private String name;

    @NotNull(message = "quantity is required..")
    private Integer qty;

    @NotNull(message = "price is reqr.........")
    @DecimalMin(value ="0.0", message = "price cannot be negative")
    private Double price;

    public Product() {
    }

    public Product(Integer id, String name, Integer qty, Double price) {
        this.id = id;
        this.name = name;
        this.qty = qty;
        this.price = price;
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

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = qty;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}