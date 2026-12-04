package com.example.lab5.repository;

import com.example.lab5.entity.CPU;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CPURepository extends JpaRepository<CPU, Integer>
{
  List<CPU> findByCpuModelContainingIgnoreCase(String cpuModel);
}
