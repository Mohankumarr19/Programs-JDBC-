package com.tap.j1;

public class User {

	private int userId ;
	private String name;
	private String username; 
	private String password; 
	private String email; 
	private int phone; 
	private String address; 
	private String role; 
	private String createdDate; 
	private String lastLoginDate;
	public User() {
		// TODO Auto-generated constructor stub
	}
	public User(int userId, String name, String username, String password, String email, int phone, String address,
			String role, String createdDate, String lastLoginDate) {
		super();
		this.userId = userId;
		this.name = name;
		this.username = username;
		this.password = password;
		this.email = email;
		this.phone = phone;
		this.address = address;
		this.role = role;
		this.createdDate = createdDate;
		this.lastLoginDate = lastLoginDate;
	}
	@Override
	public String toString() {
		return "User [userId=" + userId + ", name=" + name + ", username=" + username + ", password=" + password
				+ ", email=" + email + ", phone=" + phone + ", address=" + address + ", role=" + role + ", createdDate="
				+ createdDate + ", lastLoginDate=" + lastLoginDate + "]";
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getPhone() {
		return phone;
	}
	public void setPhone(int phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getLastLoginDate() {
		return lastLoginDate;
	}
	public void setLastLoginDate(String lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}
}




//public class Restaurant{
//	private int restaurantId;
//	private String name; 
//	private String address;
//	private int phone;
//	private int rating;
//	private String cusineType;
//	private String isActive;
//	private int eta;
//	private int adminUserId;
//	private String imagePath;
//}
//
//
//public class Menu{
//	private int menuId;
//    private int restaurantId;
//    private String itemName;
//    private String description;
//    private int price;
//    private int ratings;
//    private String isAvailable;
//    private String imagePath;
//}
//
//public class Orders
//{
//	private int orderId;
//	private int userId;
//	private int restaurantId;
//    private String orderDate;
//    private int totalAmount;
//    private String status;
//    private String paymentMode;
//}
//
//
//public class OrderItem{
//	 private int orderItemId;
//	 private int orderId;
//	 private int menuId;
//	 private int quantity;
//	 private int totalPrice;
//}
