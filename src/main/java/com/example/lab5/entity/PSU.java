package com.example.lab5.entity;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "psu")
public class PSU
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;
  
  @Column(name = "psu_model")
  private String psuModel;
  
  @Column(name = "power_rating")
  private int powerRating;
  
  @Column(name = "efficiency")
  private String efficiency;
  
  @Column(name = "form_factor")
  private String formFactor;
  
  @OneToMany(mappedBy = "psu", fetch = FetchType.LAZY)
  private Set<Computer> computers = new LinkedHashSet<>();
  
  public PSU() { }
  
  public PSU(Integer id, String psuModel, int powerRating, String efficiency, String formFactor)
  {
    this.id = id;
    this.psuModel = psuModel;
    this.powerRating = powerRating;
    this.efficiency = efficiency;
    this.formFactor = formFactor;
  }
  
  public Integer getId()
  {
    return id;
  }
  
  public void setId(Integer id)
  {
    this.id = id;
  }
  
  public String getPsuModel()
  {
    return psuModel;
  }
  
  public void setPsuModel(String psuModel)
  {
    this.psuModel = psuModel;
  }
  
  public int getPowerRating()
  {
    return powerRating;
  }
  
  public void setPowerRating(int powerRating)
  {
    this.powerRating = powerRating;
  }
  
  public String getEfficiency()
  {
    return efficiency;
  }
  
  public void setEfficiency(String efficiency)
  {
    this.efficiency = efficiency;
  }
  
  public String getFormFactor()
  {
    return formFactor;
  }
  
  public void setFormFactor(String formFactor)
  {
    this.formFactor = formFactor;
  }
  
  public Set<Computer> getComputers()
  {
    return computers;
  }
  
  public void setComputers(Set<Computer> computers)
  {
    this.computers = computers;
  }
}
