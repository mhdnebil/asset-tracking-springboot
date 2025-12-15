package com.example.assettracking.repository;

import com.example.assettracking.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    List<Asset> findByDeletedFalse();
}
