package com.example.asyncdemo.model;

import jakarta.validation.constraints.NotBlank;

public class Item {
    private String id;

    @NotBlank
    private String payload;

    private String status;

    public Item() {}

    public Item(String id, String payload, String status) {
        this.id = id;
        this.payload = payload;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPayload() { return payload; }
    public void setPayload(String payload) { this.payload = payload; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
