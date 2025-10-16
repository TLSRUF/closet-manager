package com.example.demo.repository;

import com.example.demo.entity.Laundry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaundryRepository extends JpaRepository<Laundry, Long> {
}
