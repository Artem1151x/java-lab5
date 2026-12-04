package com.example.lab5.entity;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "gpu")
public class GPU
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;
  
  @Column(name = "gpu_model")
  private String gpuModel;
  
  @Column(name = "shader_units")
  private int shaderUnits;
  
  @Column(name = "core_clock")
  private int coreClock;
  
  @Column(name = "memory_capacity")
  private int memoryCapacity;
  
  @Column(name = "power")
  private int power;
  
  @OneToMany(mappedBy = "gpu", fetch = FetchType.LAZY)
  private Set<Computer> computers = new LinkedHashSet<>();
  
  public GPU() { }
  
  public GPU(Integer id, String gpuModel, int shaderUnits, int coreClock, int memoryCapacity, int power)
  {
    this.id = id;
    this.gpuModel = gpuModel;
    this.shaderUnits = shaderUnits;
    this.coreClock = coreClock;
    this.memoryCapacity = memoryCapacity;
    this.power = power;
  }
  
  public Integer getId()
  {
    return id;
  }
  
  public void setId(Integer id)
  {
    this.id = id;
  }
  
  public String getGpuModel()
  {
    return gpuModel;
  }
  
  public void setGpuModel(String gpuModel)
  {
    this.gpuModel = gpuModel;
  }
  
  public int getShaderUnits()
  {
    return shaderUnits;
  }
  
  public void setShaderUnits(int shaderUnits)
  {
    this.shaderUnits = shaderUnits;
  }
  
  public int getCoreClock()
  {
    return coreClock;
  }
  
  public void setCoreClock(int coreClock)
  {
    this.coreClock = coreClock;
  }
  
  public int getMemoryCapacity()
  {
    return memoryCapacity;
  }
  
  public void setMemoryCapacity(int memoryCapacity)
  {
    this.memoryCapacity = memoryCapacity;
  }
  
  public int getPower()
  {
    return power;
  }
  
  public void setPower(int power)
  {
    this.power = power;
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
