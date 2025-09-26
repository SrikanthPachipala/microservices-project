package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Item;
import com.example.repository.ItemRepository;

@Service
public class ItemService {
	@Autowired
	private final ItemRepository repository;

	public ItemService(ItemRepository repository) {
		this.repository = repository;
	}

	public Item saveItem(Item item) {
		return repository.save(item);
	}

	public List<Item> getAllItems() {
		return repository.findAll();
	}

	public Optional<Item> getItemById(Long id) {
		return repository.findById(id);
	}

	public Item updateItem(Long id, Item updatedItem) {
		return repository.findById(id).map(item -> {
			item.setName(updatedItem.getName());
			item.setPrice(updatedItem.getPrice());
			item.setQuantity(updatedItem.getQuantity());
			return repository.save(item);
		}).orElseThrow(() -> new RuntimeException("Item not found"));
	}

	public void deleteItem(Long id) {
		repository.deleteById(id);
	}
}
