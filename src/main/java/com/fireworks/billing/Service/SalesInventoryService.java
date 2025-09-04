package com.fireworks.billing.Service;

import java.util.List;

import com.fireworks.billing.BO.SalesInventoryBO;
import com.fireworks.billing.DTO.SalesInventoryDTO;
import com.fireworks.billing.utill.CommonResponse;

public interface SalesInventoryService {
	
	CommonResponse<List<SalesInventoryBO>> getAllItems();
	CommonResponse<String> checkout(List<SalesInventoryBO> cartItems);
	
	
	   // Save a single item
    public SalesInventoryDTO saveItem(SalesInventoryDTO item);

    // Save multiple items
    public List<SalesInventoryDTO> saveAllItems(List<SalesInventoryDTO> items);
    // Check if item exists by itemCode
    public boolean itemExists(String itemCode);
    
}