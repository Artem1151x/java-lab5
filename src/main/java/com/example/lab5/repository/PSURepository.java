package com.example.lab5.repository;

import com.example.lab5.entity.PSU;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PSURepository extends JpaRepository<PSU, Integer>
{
  List<PSU> findByPsuModelContainingIgnoreCase(String psuModel);
}
