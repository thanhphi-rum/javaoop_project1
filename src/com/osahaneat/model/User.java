/**
 * @description: TODO
 * @author: phibu
 * @version: 1.0
 * @created: Dec 26, 2025 9:34:42 AM
 */

package com.osahaneat.model;

public class User {
	private String id;
	private String username;
	private String password;
	private String fullName;
	private UserRole role;
	private String email;
	private String phone;
	
	public User() {
		this("U001", "usernamenew", "01012006", "Full Name", 
				UserRole.ADMIN, "email400@gmail.com", "0101010101");
	}

	public User(String id, String username, String password, 
			String fullName, UserRole role, String email, 
			String phone) {
		setId(id);
		setUsername(username);
		setPassword(password);
		setFullName(fullName);
		setRole(role);
		setEmail(email);
		setPhone(phone);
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

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		if(username == null || username.isEmpty()) {
			throw new IllegalArgumentException("Username not empty");
		}
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		if(password == null || password.isEmpty()) {
			throw new IllegalArgumentException("Password not empty");
		}
		this.password = password;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		if(fullName == null || fullName.isEmpty()) {
			throw new IllegalArgumentException("Full name not empty");
		}
		this.fullName = fullName;
	}

	public UserRole getRole() {
		return role;
	}

	public void setRole(UserRole role) {
		if(role == null) {
			throw new IllegalArgumentException("User role cannot be null");
		}
		this.role = role;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if(!email.contains("@")) {
			throw new IllegalArgumentException("The email address must contain the @ symbol");
		}
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		if(phone.length() < 10) {
			throw new IllegalArgumentException("Phone must be greater than or equal to 10");
		}
		this.phone = phone;
	}

	@Override
	public String toString() {
		String hiddenPassword = "******";
		return String.format("%-5s | %-12s | %-10s | %-18s | %-10s | %-20s", 
				id, 
				username, 
				hiddenPassword, 
				fullName, 
				role,
				email, 
				phone
				);
	}
	
}

