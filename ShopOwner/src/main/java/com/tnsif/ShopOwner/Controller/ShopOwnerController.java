package com.tnsif.ShopOwner.Controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tnsif.ShopOwner.Entity.ShopOwner;
import com.tnsif.ShopOwner.Service.ShopOwnerService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:8080")
public class ShopOwnerController {

    @Autowired
    private ShopOwnerService shopOwnerService;
<<<<<<< HEAD
    
    @GetMapping("/shopowners")
=======

    // ✅ Retrieve all shop owners
    
    @GetMapping("/shopowners")
    public String message() {
    	return "Deepan";
    }
    
    @GetMapping("/malar")
    public String malar() {
    	return "Poo malar kannan";
    }
    
    @GetMapping("/shopowners/all")
>>>>>>> 00f637b9e305516b3e8a2cb008f94f61dd3b03f0
    public ResponseEntity<List<ShopOwner>> listAll() {
        List<ShopOwner> list = shopOwnerService.listAll();
        return ResponseEntity.ok(list);
    }

<<<<<<< HEAD
=======
    // ✅ Retrieve by ID
>>>>>>> 00f637b9e305516b3e8a2cb008f94f61dd3b03f0
    @GetMapping("/shopowners/{id}")
    public ResponseEntity<ShopOwner> getById(@PathVariable Long id) {
        try {
            ShopOwner owner = shopOwnerService.get(id);
            return ResponseEntity.ok(owner);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

<<<<<<< HEAD
    @PostMapping("/shopowners")
=======
    // ✅ Create new shop owner
    @PostMapping("/shopowners/all")
>>>>>>> 00f637b9e305516b3e8a2cb008f94f61dd3b03f0
    public ResponseEntity<ShopOwner> create(@Valid @RequestBody ShopOwner shopOwner) {
        shopOwner.setId(null); // force Hibernate to create a new record
        ShopOwner saved = shopOwnerService.save(shopOwner);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

<<<<<<< HEAD
=======
    // ✅ Update existing shop owner
>>>>>>> 00f637b9e305516b3e8a2cb008f94f61dd3b03f0
    @PutMapping("/shopowners/{id}")
    public ResponseEntity<ShopOwner> update(@PathVariable Long id, @Valid @RequestBody ShopOwner input) {
        try {
            ShopOwner existing = shopOwnerService.get(id);

            // Update all modifiable fields
            existing.setName(input.getName());
            existing.setEmail(input.getEmail());
            existing.setPhone(input.getPhone());
            existing.setShopName(input.getShopName());
            existing.setAddress(input.getAddress());
            existing.setGstNumber(input.getGstNumber());
           

            ShopOwner updated = shopOwnerService.save(existing);
            return ResponseEntity.ok(updated);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

<<<<<<< HEAD
=======
    // ✅ Delete a shop owner
>>>>>>> 00f637b9e305516b3e8a2cb008f94f61dd3b03f0
    @DeleteMapping("/shopowners/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            shopOwnerService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}

