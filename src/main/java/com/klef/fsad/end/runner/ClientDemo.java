package com.klef.fsad.end.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.klef.fsad.end.entity.Supplier;
import com.klef.fsad.end.repository.SupplierRepository;

import java.time.LocalDate;
import java.util.Optional;

@Component
public class ClientDemo implements CommandLineRunner 
{
    @Autowired
    private SupplierRepository repo;

    @Override
    public void run(String... args) 
    {
        // 🔹 INSERT
        Supplier s = new Supplier();
        s.setName("ABC Suppliers");
        s.setDescription("Electronics");
        s.setDate(LocalDate.now());
        s.setStatus("Active");

        repo.save(s);
        System.out.println("Inserted Successfully, ID = " + s.getId());

        // 🔹 DELETE
        int id = s.getId();

        Optional<Supplier> opt = repo.findById(id);
        if(opt.isPresent()) 
        {
            repo.deleteById(id);
            System.out.println("Deleted Successfully");
        } 
        else 
        {
            System.out.println("Supplier Not Found");
        }
    }
}