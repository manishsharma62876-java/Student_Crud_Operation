package com.manish.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "Emp_list")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long empId;

	@NotBlank(message = "empaName is required")
	@Column(nullable = false, unique = true)
	private String empName;

	@NotBlank(message = "email is required")
	@Column(nullable = false, unique = true)
	private String email;

	@NotNull(message = "empAge is required")
	@Column(nullable = false)
	private Integer empAge;

	@NotBlank(message = "empDept is required")
	@Column(nullable = false)
	private String empDept;

	@NotNull(message = "empSal is required")
	@Column(nullable = false)
	private Double empSal;

	@NotBlank(message = "mobileNumber is required")
	@Column(nullable = false, unique = true)
	private String mobileNumber;

	@NotBlank(message = "city name is required")
	@Column(nullable = false)
	private String city;

	@Column(nullable = false)
	private Boolean activeStatus;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

	@PrePersist
	public void createdAt() {
		createdAt = LocalDateTime.now();
		if (activeStatus == null) {
			activeStatus = true;
		}
	}

	@PreUpdate
	public void updatedAt() {
		updatedAt = LocalDateTime.now();

	}
}
