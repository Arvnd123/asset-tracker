package com.example.assettracker.entity.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.assettracker.entity.Asset;
import com.example.assettracker.repository.AssetRepository;

@Service
public class AssetService {

	private final AssetRepository repo;
	public AssetService(AssetRepository repo) {
		this.repo= repo;
		
	}
	
	public Asset create(Asset asset) {
		return repo.save(asset);
		
	}
	public List<Asset> getAll(){
		return repo.findByDeletedFalse();
		
	}
	
	public Asset getById(Long id) {
		return repo.findByDeletedFalse(id)
				.orElseThrow(()-> new RuntimeException("not foundd"));
		
	}
	public Asset update(Long id, Asset updated) {
		Asset asset=getById(id);
		
		if (updated.getName()!=null)
			asset.setName(updated.getName());
		
		if (updated.getType()!=null)
			asset.setType(updated.getType());
		
		if (updated.getStatus()!=null)
			asset.setStatus(updated.getStatus());
		return repo.save(asset);
		
	}
	
	public void delete(Long id) {
		Asset asset = getById(id);
		asset.setDeleted(true);
		repo.save(asset);
	}
}
