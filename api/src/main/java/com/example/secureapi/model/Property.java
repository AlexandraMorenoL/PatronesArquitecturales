package com.example.secureapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Entity
@Table(name = "properties")
public class Property {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank
  @Column(nullable = false)
  private String address;

  @NotNull
  @DecimalMin(value = "0.0", inclusive = true)
  @Column(nullable = false, precision = 15, scale = 2)
  private BigDecimal price;

  @NotNull
  @DecimalMin(value = "0.0", inclusive = true)
  @Column(nullable = false)
  private Double size;

  @Size(max = 1000)
  private String description;

  public Property() {}

  public Property(String address, BigDecimal price, Double size, String description) {
    this.address = address;
    this.price = price;
    this.size = size;
    this.description = description;
  }

  public Long getId() { return id; }
  public String getAddress() { return address; }
  public void setAddress(String address) { this.address = address; }
  public BigDecimal getPrice() { return price; }
  public void setPrice(BigDecimal price) { this.price = price; }
  public Double getSize() { return size; }
  public void setSize(Double size) { this.size = size; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
}
