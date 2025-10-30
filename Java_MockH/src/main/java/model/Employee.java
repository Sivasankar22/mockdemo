package model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="employees")
public class Employee {
	public Employee() {
	
	};
	public Employee(String firstName2, String lastName2, String email2, String role2) {
		this.firstName=firstName2;
		this.lastName=lastName2;
		this.email=email2;
		this.role=role2;
	}
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String firstName;
	private String lastName;
	@Column(unique=true,nullable=false)
	private String email;
	private String role;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	

}
