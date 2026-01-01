/**
 * @description: TODO
 * @author: phibu
 * @version: 1.0
 * @created: Dec 26, 2025 9:12:27 AM
 */

package com.osahaneat.model;

public enum CategoryName {
	APP ("Món khai vị"),
	MAI ("Món chính"),
	DRI ("Đồ uống");
	
	private String description;
	
	private CategoryName(String description) {
		this.description = description;
	}
	
	public String getDescription() {
		return description;
	}
}

