package com.moviebooking.movie_booking_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Theatre {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String city;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Theatre [id=" + id + ", name=" + name + ", city=" + city + "]";
	}
    
    
}