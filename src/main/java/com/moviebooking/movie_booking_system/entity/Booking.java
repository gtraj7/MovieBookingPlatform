package com.moviebooking.movie_booking_system.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue
    private Long id;

    private Long userId;

    @ManyToOne
    private Show show;

    private double totalAmount;

    private String status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Show getShow() {
		return show;
	}

	public void setShow(Show show) {
		this.show = show;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Booking [id=" + id + ", userId=" + userId + ", show=" + show + ", totalAmount=" + totalAmount
				+ ", status=" + status + "]";
	}
}