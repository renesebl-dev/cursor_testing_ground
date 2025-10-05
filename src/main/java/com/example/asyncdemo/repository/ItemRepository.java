package com.example.asyncdemo.repository;

import com.example.asyncdemo.model.Item;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ItemRepository {
    private final Map<String, Item> storage = new ConcurrentHashMap<>();

    public Item save(Item item) {
        storage.put(item.getId(), item);
        return item;
    }

    public Optional<Item> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Collection<Item> findAll() {
        return storage.values();
    }
}
