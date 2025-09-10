package com.fireworks.billing.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.fireworks.billing.BO.SalesInventoryBO;
import com.fireworks.billing.DTO.SalesInventoryDTO;
import com.fireworks.billing.Service.SalesInventoryService;
import com.fireworks.billing.utill.CommonResponse;

//@CrossOrigin(origins ="*", allowedHeaders = "*")
@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*")
@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class SalesInventoryController {
	
	@Autowired
	 private  SalesInventoryService inventoryService;

	    @GetMapping("/all")
	    public CommonResponse<List<SalesInventoryBO>> getAllItems() {
	        return inventoryService.getAllItems();
	    }

	    @PostMapping("/checkout")
	    public CommonResponse<String> checkout(@RequestBody List<SalesInventoryBO> cartItems) {
	        return inventoryService.checkout(cartItems);
	    }

	    
	    @PostMapping("/save")
	    public ResponseEntity<SalesInventoryDTO> saveItem(@RequestBody SalesInventoryDTO item) {
	    	SalesInventoryDTO saved = inventoryService.saveItem(item);
	        return ResponseEntity.ok(saved);
	    }

	    // Save multiple items
	    @PostMapping("/saveAll")
	    public ResponseEntity<List<SalesInventoryDTO>> saveAllItems(@RequestBody List<SalesInventoryDTO> items) {
	        List<SalesInventoryDTO> savedItems = inventoryService.saveAllItems(items);
	        return ResponseEntity.ok(savedItems);
	    }
}
