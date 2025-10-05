package com.example.asyncdemo.controller;

import com.example.asyncdemo.model.Item;
import com.example.asyncdemo.service.ItemService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;

@RestController
@RequestMapping("/api/items")
@Validated
public class ItemController {

    record CreateItemRequest(@NotBlank String payload) {}

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateItemRequest request) {
        Item item = service.createItem(request.payload());
        return ResponseEntity.created(URI.create("/api/items/" + item.getId()))
                .body(Map.of(
                        "id", item.getId(),
                        "status", item.getStatus(),
                        "message", "Data accepted and will be processed asynchronously"
                ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable String id) {
        return service.getItem(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
