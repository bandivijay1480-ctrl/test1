package com.vijay.www.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity(name="OrderEntity")
@Table(name="orders")
@NoArgsConstructor
@AllArgsConstructor
public class Order {
	@Id
	private Long id;
	@Column
	private String status;
	@Column
	private String address;
	@Column
	private LocalDate delivery;

}
