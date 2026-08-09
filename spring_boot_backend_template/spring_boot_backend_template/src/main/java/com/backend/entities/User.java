package com.backend.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="users")
@AttributeOverride(name="id" ,column=@Column(name="user_id"))
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude= {"password"})


public class User extends BaseEntity {
	
	
	@Column(length = 40, nullable = false)
	private String name;
	
	
	@Column(length = 50, nullable = false, unique = true)
	private String email;
	
	@Column(length=255,nullable=false)
	private String password;
	
	@Column(length = 10, nullable = false, unique = true)
	private String mobileNo;
	
	@Column(length = 10, nullable = false, unique = true)
	private String panNo;
	
	@Column(length = 12, nullable = false, unique = true)
	private String aadharNo;
	
	@Column(nullable = false)
	private double balance;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private UserRole role;

	public User(String name, String email, String password, String mobileNo, String panNo, String aadharNo,
			Double balance, UserRole role) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.mobileNo = mobileNo;
		this.panNo = panNo;
		this.aadharNo = aadharNo;
		this.balance = balance;
		this.role = role;
	}

}
