package com.fireworks.billing.DTO;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name ="TBL_SALES_INVENTORY")
@Data
public class SalesInventoryDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SEQID")
    private Long seqId;

    @Column(name = "ITEM_NAME")
    private String itemName;
    
    @Column(name = "ITEM_CODE")
    private String itemCode;
    
    @Column(name = "SALES_RATE")
    private double salesRate;
    
    @Column(name = "PURCHASE_RATE")
    private double purchaseRate;
    
    @Column(name = "WHOLESALERATE")
    private double wholesaleRate;
    
    @Column(name = "UNITS")
    private int units;
 
	
    
    
    
    
    public Long getSeqId() {
		return seqId;
	}
	public void setSeqId(Long seqId) {
		this.seqId = seqId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getItemCode() {
		return itemCode;
	}
	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}
	public double getSalesRate() {
		return salesRate;
	}
	public void setSalesRate(double salesRate) {
		this.salesRate = salesRate;
	}
	public double getPurchaseRate() {
		return purchaseRate;
	}
	public void setPurchaseRate(double purchaseRate) {
		this.purchaseRate = purchaseRate;
	}
	public double getWholesaleRate() {
		return wholesaleRate;
	}
	public void setWholesaleRate(double wholesaleRate) {
		this.wholesaleRate = wholesaleRate;
	}
	public int getUnits() {
		return units;
	}
	public void setUnits(int units) {
		this.units = units;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

    
    
    
    

    
    	
}