package com.example.lab5.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Computer")
public class Computer
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;
  
  @Column(name = "computer_model")
  private String computerModel;
  
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "cpu_id")
  private CPU cpu;
  
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "gpu_id")
  private GPU gpu;
  
  @Column(name = "memory_capacity")
  private int memoryCapacity;
  
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "psu_id")
  private PSU psu;
  
  @Column(name = "price")
  private int price;
  
  public Computer() { }
  
  public Computer(Integer id, String computerModel, CPU cpu, GPU gpu, int memoryCapacity, PSU psu, int price)
  {
    this.id = id;
    this.computerModel = computerModel;
    this.cpu = cpu;
    this.gpu = gpu;
    this.memoryCapacity = memoryCapacity;
    this.psu = psu;
    this.price = price;
  }
  
  public Integer getId()
  {
    return id;
  }
  
  public void setId(Integer id)
  {
    this.id = id;
  }
  
  public String getComputerModel()
  {
    return computerModel;
  }
  
  public void setComputerModel(String computerModel)
  {
    this.computerModel = computerModel;
  }
  
  public CPU getCpu()
  {
    return cpu;
  }
  
  public void setCpu(CPU cpu)
  {
    this.cpu = cpu;
  }
  
  public GPU getGpu()
  {
    return gpu;
  }
  
  public void setGpu(GPU gpu)
  {
    this.gpu = gpu;
  }
  
  public int getMemoryCapacity()
  {
    return memoryCapacity;
  }
  
  public void setMemoryCapacity(int memoryCapacity)
  {
    this.memoryCapacity = memoryCapacity;
  }
  
  public PSU getPsu()
  {
    return psu;
  }
  
  public void setPsu(PSU psu)
  {
    this.psu = psu;
  }
  
  public int getPrice()
  {
    return price;
  }
  
  public void setPrice(int price)
  {
    this.price = price;
  }
}
