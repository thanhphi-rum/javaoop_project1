/**
 * @description: TODO
 * @author: phibu
 * @version: 1.0
 * @created: Dec 26, 2025 9:11:30 AM
 */

package com.osahaneat.model;

public class Category {
	private String id;
	private CategoryName name;
	
	public Category() {
		this("C001", CategoryName.DRI);
	}

	public Category(String id, CategoryName name) {
		setId(id);
		setName(name);
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		if(id == null || id.isEmpty()) {
			throw new IllegalArgumentException("Id not empty");
		}
		this.id = id;
	}

	public CategoryName getName() {
		return name;
	}

	public void setName(CategoryName name) {
		if(name == null) {
			throw new IllegalArgumentException("Category name cannot be null");
		}
		this.name = name;
	}
	
	@Override
	public String toString() {
		return String.format("%-10s | %-25s", 
				id, 
				name
				);
	}
}

