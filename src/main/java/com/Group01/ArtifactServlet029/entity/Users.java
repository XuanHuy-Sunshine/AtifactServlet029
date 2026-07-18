package com.Group01.ArtifactServlet029.entity;
// User POJO cho spring 

import java.time.LocalDateTime;

public class Users {
	// id, name, phone, email, password_hash, role, status, created_at, updated_at 
	
		private int id;
		private String name;
		private int phone;
		private String email;
		private String password_hash;
		private String role;
		private String status;
		private LocalDateTime created_at;
		private LocalDateTime updated_at;
		public Users() {
			super();
		}
		public Users(int id, String name, int phone, String email, String password_hash, String role, String status,
				LocalDateTime created_at, LocalDateTime updated_at) {
			super();
			this.id = id;
			this.name = name;
			this.phone = phone;
			this.email = email;
			this.password_hash = password_hash;
			this.role = role;
			this.status = status;
			this.created_at = created_at;
			this.updated_at = updated_at;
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
		public int getPhone() {
			return phone;
		}
		public void setPhone(int phone) {
			this.phone = phone;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword_hash() {
			return password_hash;
		}
		public void setPassword_hash(String password_hash) {
			this.password_hash = password_hash;
		}
		public String getRole() {
			return role;
		}
		public void setRole(String role) {
			this.role = role;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public LocalDateTime getCreated_at() {
			return created_at;
		}
		public void setCreated_at(LocalDateTime created_at) {
			this.created_at = created_at;
		}
		public LocalDateTime getUpdated_at() {
			return updated_at;
		}
		public void setUpdated_at(LocalDateTime updated_at) {
			this.updated_at = updated_at;
		}
		
		
		
		// getter, setter 
}
