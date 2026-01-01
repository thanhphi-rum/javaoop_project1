/**
 * @description: TODO
 * @author: phibu
 * @version: 1.0
 * @created: Dec 26, 2025 8:45:34 AM
 */

package com.osahaneat.model;

import java.text.DecimalFormat;
import java.util.Objects;

public class Food {
	private String id;
	private String name;
	private double price;
	private String description;
	private Category category;
	
	private static int count = 0;
	private static final DecimalFormat df = new DecimalFormat("#,### VND");
	
	// constructor mac dinh
	public Food() {
		this("UNKNOWN", "New food", 0.0, "No description", new Category());
	}
	// constructor co tham so
	public Food(String id, String name, double price, 
			String description, Category category) {
		count++;
        this.id = "F" + String.format("%03d", count);
		setName(name);
		setPrice(price);
		setDescription(description);
		setCategory(category);
	}
	// getter/setter
	public String getId() {
		return id;
	}
	public void setId(String id) {
		if(id == null || id.isEmpty()) {
			throw new IllegalArgumentException("Id not empty");
		}
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		if(name == null || name.isEmpty()) {
			throw new IllegalArgumentException("Name not empty");
		}
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		if(price < 0) {
			throw new IllegalArgumentException("Price must be greater than or equal to 0");
		}
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		if(description == null || description.isEmpty()) {
			throw new IllegalArgumentException("Description not empty");
		}
		this.description = description;
	}
	public Category getCategory() {
		return category;
	}
	public void setCategory(Category category) {
		if(category == null) {
			throw new IllegalArgumentException("Category cannot be null");
		}
		this.category = category;
	}
	@Override
	public String toString() {
		return String.format("%-5s | %-20s | %12s | %-20s | %-5s", 
				id, 
				name, 
				df.format(price), 
				description, 
				category.getName().getDescription());
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		Food other = (Food) obj;
		return Objects.equals(id, other.id);
	}
	
	
}

