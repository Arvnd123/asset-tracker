package com.example.assettracker.entity.service.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.assettracker.entity.Asset;
import com.example.assettracker.entity.service.AssetService;
import com.sun.tools.javac.util.List;

@Controller
@RequestMapping("/assets")
public class AssetController {
	
	private final AssetService service;
	
	public AssetController(AssetService service) {
		this.service=service;
		
	}
	
	@PostMapping
	public Asset create(@RequestBody Asset asset ) {
		return service.create(asset);
		
	}
	
	@GetMapping
	public List<Asset> getAll(){
		return service.getAll();
		
	}
    @GetMapping("/{id}")
    public Asset get(@PathVariable Long id) {
    	return service.getById(id);
    	
    }
    
    @PatchMapping("/{id}")
    public Asset update(@PathVariable Long id, @RequestBody Asset asset) {
    	return service.update(id, asset);
    	
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
    	service.delete(id);
    }
	
}
