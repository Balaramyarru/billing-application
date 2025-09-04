package com.fireworks.billing.DTO;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "TBL_CUSTOMER_DETAILS")
@Data
public class CustomerDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "CUSTOMER_NAME")
    private String customerName;
    
    @Column(name = "EMAIL")
    private String email;
    
    @Column(name = "MOBILE")
    private String mobile;
    
    @Column(name = "AREA")
    private String Area;
    
    @Column(name = "CUSTOMER_TYPE")
    private String customerType;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getArea() {
		return Area;
	}

	public void setArea(String area) {
		Area = area;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	@Override
	public String toString() {
		return "CustomerDTO [id=" + id + ", customerName=" + customerName + ", email=" + email + ", mobile=" + mobile
				+ ", Area=" + Area + ", customerType=" + customerType + ", getId()=" + getId() + ", getCustomerName()="
				+ getCustomerName() + ", getEmail()=" + getEmail() + ", getMobile()=" + getMobile() + ", getArea()="
				+ getArea() + ", getCustomerType()=" + getCustomerType() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
   
	
    
    
}

