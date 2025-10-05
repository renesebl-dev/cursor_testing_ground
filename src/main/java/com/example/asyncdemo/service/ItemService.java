package com.example.asyncdemo.service;

import com.example.asyncdemo.model.Item;
import com.example.asyncdemo.repository.ItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class ItemService {
    private static final Logger log = LoggerFactory.getLogger(ItemService.class);

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public Item createItem(String payload) {
        String id = UUID.randomUUID().toString();
        Item item = new Item(id, payload, "RECEIVED");
        repository.save(item);
        processAsync(id);
        return item;
    }

    public Optional<Item> getItem(String id) {
        return repository.findById(id);
    }

    @Async
    public CompletableFuture<Void> processAsync(String id) {
        try {
            Thread.sleep(500); // simulate slow work
            repository.findById(id).ifPresent(item -> {
                String modified = item.getPayload().toUpperCase();
                item.setPayload(modified + "_PROCESSED");
                item.setStatus("PROCESSED");
                repository.save(item);
                log.info("Item {} processed", id);
            });
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return CompletableFuture.completedFuture(null);
    }
}
