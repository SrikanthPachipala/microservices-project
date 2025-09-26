package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Item;
import com.example.service.ItemService;

@RestController
@RequestMapping("/items")
public class ItemController {
	@Autowired
	private final ItemService service;

	public ItemController(ItemService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<Item> createItem(@RequestBody Item item) {
		return ResponseEntity.ok(service.saveItem(item));
	}

	@GetMapping
	public ResponseEntity<List<Item>> getAllItems() {
		return ResponseEntity.ok(service.getAllItems());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Item> getItemById(@PathVariable Long id) {
		return service.getItemById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item item) {
		return ResponseEntity.ok(service.updateItem(id, item));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
		service.deleteItem(id);
		return ResponseEntity.noContent().build();
	}
}
