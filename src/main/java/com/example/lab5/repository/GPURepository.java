package com.example.lab5.repository;

import com.example.lab5.entity.GPU;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GPURepository extends JpaRepository<GPU, Integer>
{
  List<GPU> findByGpuModelContainingIgnoreCase(String gpuModel);
}
