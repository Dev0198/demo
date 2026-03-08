package com.example.dev.Service.ServiceImpl;

import com.example.dev.DTO.InventoryDTO;
import com.example.dev.Entity.Inventory;
import com.example.dev.Exception.ResourceNotFoundException;
import com.example.dev.Repository.InventoryRepository;
import com.example.dev.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {
    @Autowired
    InventoryRepository inventoryRepository;
    @Override
    public Inventory saveInventory(InventoryDTO dto) {
        Inventory inventory = new Inventory();

        inventory.setProductName(dto.getProductName());
        inventory.setProductCode(dto.getProductCode());
        inventory.setQuantity(dto.getQuantity());
        inventory.setPrice(dto.getPrice());
        inventory.setWarehouseLocation(dto.getWarehouseLocation());
        inventory.setCreationDate(dto.getCreationDate());
        inventory.setExpirationDate(dto.getExpirationDate());
        return inventoryRepository.save(inventory);
    }

    @Override
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    @Override
    public Inventory getInventoryById(Long id) {

        return inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found with id: " + id));
    }

    @Override
    public Inventory updateInventory(Long id, InventoryDTO dto) {

        Inventory inventory = getInventoryById(id);

        inventory.setProductName(dto.getProductName());
        inventory.setProductCode(dto.getProductCode());
        inventory.setQuantity(dto.getQuantity());
        inventory.setPrice(dto.getPrice());
        inventory.setWarehouseLocation(dto.getWarehouseLocation());

        return inventoryRepository.save(inventory);
    }

    @Override
    public void deleteInventory(Long id) {

        Inventory inventory = getInventoryById(id);

        inventoryRepository.delete(inventory);
    }
}