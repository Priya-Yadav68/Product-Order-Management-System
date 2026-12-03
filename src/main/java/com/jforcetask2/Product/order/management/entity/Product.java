package com.jforcetask2.Product.order.management.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private String name;

	    private String description;

	    @Column(nullable = false)
	    private BigDecimal price;

	    private boolean active = true;

	    @ManyToOne
	    @JoinColumn(name = "category_id")
	    private Category category;

	    @OneToOne(mappedBy = "product",
	              cascade = CascadeType.ALL)
	    private Inventory inventory;

	    public Product() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

	    public BigDecimal getPrice() {
	        return price;
	    }

	    public void setPrice(BigDecimal price) {
	        this.price = price;
	    }

	    public boolean isActive() {
	        return active;
	    }

	    public void setActive(boolean active) {
	        this.active = active;
	    }

	    public Category getCategory() {
	        return category;
	    }

	    public void setCategory(Category category) {
	        this.category = category;
	    }

	    public Inventory getInventory() {
	        return inventory;
	    }

	    public void setInventory(Inventory inventory) {
	        this.inventory = inventory;
	    }

	   
	}


