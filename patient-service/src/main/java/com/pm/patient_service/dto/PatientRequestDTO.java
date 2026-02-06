package com.pm.patient_service.dto;

import com.pm.patient_service.dto.validators.CreatePatientValidatorGroup;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PatientRequestDTO {
	@Size(max = 100,message = "The legth exceeds more than 100 characters.")
	@NotBlank(message = "enter the name")
	private String name;
	@NotBlank(message = "enter the address")
	private String address;
	@NotBlank(message = "enter the email")
	@Email(message = "enter a valid email.")
	private String email;
	@NotBlank(message = "enter the dob")
	private String dateOfBirth;
	@NotBlank(groups = CreatePatientValidatorGroup.class,message = "enter the registered date")
	private String registeredDate;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	public String getRegisteredDate() {
		return registeredDate;
	}
	public void setRegisteredDate(String registeredDate) {
		this.registeredDate = registeredDate;
	}
	
}
