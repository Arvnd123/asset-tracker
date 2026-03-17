package com.example.assettracker.repository;

import java.util.List;
import java.util.Optional;

import com.example.assettracker.entity.Asset;

public abstract class AssetRepository  extends JpaRepository<Asset, Long>{
	List<Asset> findByDeletedFalse() {
		return null;
	}
	public abstract Optional<Asset> findByDeletedFalse(Long id);

}
