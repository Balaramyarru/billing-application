package com.fireworks.billing.ServiceImpl;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fireworks.billing.BO.SalesInventoryBO;
import com.fireworks.billing.DTO.SalesInventoryDTO;
import com.fireworks.billing.Repo.SalesInventoryRepo;
import com.fireworks.billing.Service.SalesInventoryService;
import com.fireworks.billing.utill.CommonResponse;

    @Service
    @Transactional
public class SalesInventoryServiceImpl implements SalesInventoryService {

    	@Autowired
        private SalesInventoryRepo inventoryRepository;

     

        public CommonResponse<List<SalesInventoryBO>> getAllItems() {
            List<SalesInventoryBO> items = inventoryRepository.findAll()
                    .stream()
                    .map(bo -> {
                        SalesInventoryBO dto = new SalesInventoryBO();
                        dto.setItemCode(bo.getItemCode());
                        dto.setItemName(bo.getItemName());
                        dto.setQuantity(bo.getUnits()); // map stock → quantity
                        dto.setSalesRate(bo.getSalesRate());
                        dto.setPurchaseRate(bo.getPurchaseRate());
                        dto.setWholesaleRate(bo.getWholesaleRate());

                        return dto;
                    })
                    .collect(Collectors.toList());

            return new CommonResponse<>("200", items, "Fetched successfully");
        }


        
        public CommonResponse<String> checkout(List<SalesInventoryBO> cartItems) {
            for (SalesInventoryBO cartItem : cartItems) {
                Optional<SalesInventoryDTO> optItem = inventoryRepository.findByItemCode(cartItem.getItemCode());
                if (optItem.isEmpty()) {
                    return new CommonResponse<>("404", null, "Item not found: " + cartItem.getItemCode());
                }

                SalesInventoryDTO bo = optItem.get();
                if (bo.getUnits() < cartItem.getQuantity()) {
                    return new CommonResponse<>("400", null,
                            "Insufficient stock for: " + cartItem.getItemName());
                }

                bo.setUnits(bo.getUnits() - cartItem.getQuantity());
                inventoryRepository.save(bo);
            }

            return new CommonResponse<>("200", null, "Checkout successful, inventory updated");
        }
        
        
        // Save a single item
        public SalesInventoryDTO saveItem(SalesInventoryDTO item) {
            return inventoryRepository.save(item);
        }

        // Save multiple items
        public List<SalesInventoryDTO> saveAllItems(List<SalesInventoryDTO> items) {
            return inventoryRepository.saveAll(items);
        }

        // Check if item exists by itemCode
        public boolean itemExists(String itemCode) {
            return inventoryRepository.findByItemCode(itemCode).isPresent();
        }
    }


