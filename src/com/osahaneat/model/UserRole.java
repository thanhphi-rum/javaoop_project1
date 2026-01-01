/**
 * @description: TODO
 * @author: phibu
 * @version: 1.0
 * @created: Dec 26, 2025 9:39:43 AM
 */

package com.osahaneat.model;

public enum UserRole {
	ADMIN ("Quản trị viên"),
	CUSTOMER ("Khách hàng"),
	STAFF ("Nhân viên");
	
	private String description;
	
	private UserRole(String description) {
		this.description = description;
	}
	
	public String getDescription() {
		return description;
	}
}

