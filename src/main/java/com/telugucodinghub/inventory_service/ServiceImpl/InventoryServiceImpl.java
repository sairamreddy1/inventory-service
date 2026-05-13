package com.telugucodinghub.inventory_service.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.telugucodinghub.inventory_service.repository.InventoryRepository;



@Service
public class InventoryServiceImpl{
	@Autowired
	private InventoryRepository inventoryRepository;
	
    @Transactional(readOnly = true)
    public boolean isInStock(String skuCode) {
		return inventoryRepository.findBySkuCode(skuCode).isPresent();
	
	}

}
