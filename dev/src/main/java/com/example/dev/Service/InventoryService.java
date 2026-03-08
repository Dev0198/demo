package com.example.dev.Service;

import com.example.dev.DTO.InventoryDTO;
import com.example.dev.Entity.Inventory;

import java.util.List;

public interface InventoryService {
    Inventory saveInventory(InventoryDTO dto);

    List<Inventory> getAllInventory();

    Inventory getInventoryById(Long id);

    Inventory updateInventory(Long id, InventoryDTO dto);

    void deleteInventory(Long id);
}
