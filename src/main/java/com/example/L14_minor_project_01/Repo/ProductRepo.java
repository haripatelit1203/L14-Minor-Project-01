package com.example.L14_minor_project_01.Repo;

import com.example.L14_minor_project_01.Entity.Company;
import com.example.L14_minor_project_01.Entity.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long> {
    List<Product> findByCompany(Company company);

//   Select from Product where name like '%keyword%'
    List<Product> findByNameContaining(String name, Pageable pageable);
}
