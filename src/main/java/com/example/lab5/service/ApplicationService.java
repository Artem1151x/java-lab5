package com.example.lab5.service;

import com.example.lab5.entity.*;
import com.example.lab5.repository.*;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService
{
  private final ComputerRepository computerRepository;
  
  private final CPURepository cpuRepository;
  
  private final GPURepository gpuRepository;
  
  private final PSURepository psuRepository;
  
  public ApplicationService(ComputerRepository computerRepository,
                            CPURepository cpuRepository,
                            GPURepository gpuRepository,
                            PSURepository psuRepository)
  {
    this.computerRepository = computerRepository;
    this.cpuRepository = cpuRepository;
    this.gpuRepository = gpuRepository;
    this.psuRepository = psuRepository;
  }
  
  public List<Computer> computersList()
  {
    return computerRepository.findAll();
  }
  
  public List<Computer> computersList(String sortBy)
  {
    return computerRepository.findAll(Sort.by(Sort.Direction.ASC, sortBy));
  }
  
  public List<Computer> computersFilter(String keyword)
  {
    return computerRepository.findByComputerModelContainingIgnoreCase(keyword);
  }
  
  public Computer computerFind(int id)
  {
    return computerRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid computer ID: " + id));
  }
  
  public void computerSave(Computer computer, CPU cpu, GPU gpu, PSU psu)
  {
    computer.setCpu(cpu);
    computer.setGpu(gpu);
    computer.setPsu(psu);
    cpu.getComputers().add(computer);
    gpu.getComputers().add(computer);
    psu.getComputers().add(computer);
    computerRepository.save(computer);
    cpuRepository.save(cpu);
    gpuRepository.save(gpu);
    psuRepository.save(psu);
  }
  
  public void computerDelete(int id)
  {
    Computer computer = computerFind(id);
    CPU cpu = computer.getCpu();
    GPU gpu = computer.getGpu();
    PSU psu = computer.getPsu();
    cpu.getComputers().remove(computer);
    gpu.getComputers().remove(computer);
    psu.getComputers().remove(computer);
    computerRepository.deleteById(id);
    cpuRepository.save(cpu);
    gpuRepository.save(gpu);
    psuRepository.save(psu);
  }
  
  
  
  public List<CPU> cpusList()
  {
    return cpuRepository.findAll();
  }
  
  public List<CPU> cpusList(String sortBy)
  {
    return cpuRepository.findAll(Sort.by(Sort.Direction.ASC, sortBy));
  }
  
  public List<CPU> cpusFilter(String keyword)
  {
    return cpuRepository.findByCpuModelContainingIgnoreCase(keyword);
  }
  
  public CPU cpuFind(int id)
  {
    return cpuRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid CPU ID: " + id));
  }
  
  public void cpuSave(CPU cpu)
  {
    cpuRepository.save(cpu);
  }
  
  public void cpuDelete(int id)
  {
    cpuRepository.deleteById(id);
  }
  
  
  
  public List<GPU> gpusList()
  {
    return gpuRepository.findAll();
  }
  
  public List<GPU> gpusList(String sortBy)
  {
    return gpuRepository.findAll(Sort.by(Sort.Direction.ASC, sortBy));
  }
  
  public List<GPU> gpusFilter(String keyword)
  {
    return gpuRepository.findByGpuModelContainingIgnoreCase(keyword);
  }
  
  public GPU gpuFind(int id)
  {
    return gpuRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid GPU ID: " + id));
  }
  
  public void gpuSave(GPU gpu)
  {
    gpuRepository.save(gpu);
  }
  
  public void gpuDelete(int id)
  {
    gpuRepository.deleteById(id);
  }
  
  
  
  public List<PSU> psusList()
  {
    return psuRepository.findAll();
  }
  
  public List<PSU> psusList(String sortBy)
  {
    return psuRepository.findAll(Sort.by(Sort.Direction.ASC, sortBy));
  }
  
  public List<PSU> psusFilter(String keyword)
  {
    return psuRepository.findByPsuModelContainingIgnoreCase(keyword);
  }
  
  public PSU psuFind(int id)
  {
    return psuRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid PSU ID: " + id));
  }
  
  public void psuSave(PSU psu)
  {
    psuRepository.save(psu);
  }
  
  public void psuDelete(int id)
  {
    psuRepository.deleteById(id);
  }
}
