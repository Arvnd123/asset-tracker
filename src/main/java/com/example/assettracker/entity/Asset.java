package com.example.assettracker.entity;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Asset {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String type;
	private String status;
	
	private boolean deleted = false;
	
	
	public Long getId() { return id;
	
	}
	public String getName() { return name;}
	public void setName(String name) { this.name = name;}
	
	public String getType() { return type;}
	public void setType(String type) { this.type = type;}
	
	public String getStatus() { return status;}
	public void setStatus(String status) { this.status = status;}
	
	public boolean isDeleted() { return deleted;}
	public void setDeleted(boolean deleted) { this.deleted = deleted;}
	
	
	
}
