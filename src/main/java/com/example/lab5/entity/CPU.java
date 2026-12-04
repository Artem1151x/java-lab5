package com.example.lab5.entity;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "cpu")
public class CPU
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;
  
  @Column(name = "cpu_model")
  private String cpuModel;
  
  @Column(name = "socket")
  private String socket;
  
  @Column(name = "core_count")
  private int coreCount;
  
  @Column(name = "frequency")
  private double frequency;
  
  @Column(name = "power")
  private int power;
  
  @OneToMany(mappedBy = "cpu", fetch = FetchType.LAZY)
  private Set<Computer> computers = new LinkedHashSet<>();
  
  public CPU() { }
  
  public CPU(Integer id, String cpuModel, String socket, int coreCount, double frequency, int power)
  {
    this.id = id;
    this.cpuModel = cpuModel;
    this.socket = socket;
    this.coreCount = coreCount;
    this.frequency = frequency;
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
  
  public String getCpuModel()
  {
    return cpuModel;
  }
  
  public void setCpuModel(String cpuModel)
  {
    this.cpuModel = cpuModel;
  }
  
  public String getSocket()
  {
    return socket;
  }
  
  public void setSocket(String socket)
  {
    this.socket = socket;
  }
  
  public int getCoreCount()
  {
    return coreCount;
  }
  
  public void setCoreCount(int coreCount)
  {
    this.coreCount = coreCount;
  }
  
  public double getFrequency()
  {
    return frequency;
  }
  
  public void setFrequency(double frequency)
  {
    this.frequency = frequency;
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
