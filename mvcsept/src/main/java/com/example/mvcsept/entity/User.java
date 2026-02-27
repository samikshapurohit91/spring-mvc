package com.example.mvcsept.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class User {
	
	@NotEmpty(message="The name should not be empty")
	@Size(min=2,max=10,message="The name Should between 2 to 10 characters")
	public String name;

	
	@NotNull(message="The age should not be null")
	@Min(value=10)
	@Max(value=30)
	public Integer age;
	
	
	//@NotEmpty(message="The Email Should not be Empty)
	@Email
	@Size(min=6,max=10,message="The email should betwwen 6 to 10 characters")
	public String email;
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Integer getAge() {
		return age;
	}


	public void setAge(Integer age) {
		this.age = age;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


}