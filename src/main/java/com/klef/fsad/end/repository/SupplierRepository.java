package com.klef.fsad.end.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.end.entity.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Integer> 
{
}