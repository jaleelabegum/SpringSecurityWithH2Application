package com.example.SpringSecurityWithH2.Repository;

import com.example.SpringSecurityWithH2.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository  extends JpaRepository<Product,Integer> {
}
