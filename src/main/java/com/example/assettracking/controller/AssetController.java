package com.example.assettracking.controller;

import com.example.assettracking.model.Asset;
import com.example.assettracking.repository.AssetRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assets")
public class AssetController {

    private final AssetRepository repo;

    public AssetController(AssetRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @PostMapping
    public Asset create(@RequestBody Asset asset) {
        return repo.save(asset);
    }

    // GET ALL (excluding deleted)
    @GetMapping
    public List<Asset> getAll() {
        return repo.findByDeletedFalse();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Asset getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    // UPDATE
    @PatchMapping("/{id}")
    public Asset update(@PathVariable Long id, @RequestBody Asset updated) {
        Asset asset = repo.findById(id).orElseThrow();
        asset.setName(updated.getName());
        asset.setType(updated.getType());
        return repo.save(asset);
    }

    // SOFT DELETE
    @DeleteMapping("/{id}")
    public String softDelete(@PathVariable Long id) {
        Asset asset = repo.findById(id).orElseThrow();
        asset.setDeleted(true);
        repo.save(asset);
        return "Asset soft deleted";
    }
}
