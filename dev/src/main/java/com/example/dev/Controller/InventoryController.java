package com.example.dev.Controller;
import com.example.dev.DTO.InventoryDTO;
import com.example.dev.Entity.Inventory;
import com.example.dev.Service.InventoryService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Create Inventory
    @PostMapping("/create")
    public ResponseEntity<String> createInventory(@Valid @RequestBody InventoryDTO dto) {

        inventoryService.saveInventory(dto);

        return ResponseEntity.ok("Inventory created successfully");
    }

    // Get All Inventory
    @GetMapping
    public ResponseEntity<List<Inventory>> getAllInventory() {

        return ResponseEntity.ok(inventoryService.getAllInventory());
    }

    // Get Inventory By Id
    @GetMapping("/{id}")
    public ResponseEntity<Inventory> getInventoryById(@PathVariable Long id) {

        return ResponseEntity.ok(inventoryService.getInventoryById(id));
    }

    // Update Inventory
    @PutMapping("/{id}")
    public ResponseEntity<Inventory> updateInventory(
            @PathVariable Long id,
            @Valid @RequestBody InventoryDTO dto) {

        return ResponseEntity.ok(inventoryService.updateInventory(id, dto));
    }

    // Delete Inventory
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInventory(@PathVariable Long id) {

        inventoryService.deleteInventory(id);

        return ResponseEntity.ok("Inventory deleted successfully");
    }
}