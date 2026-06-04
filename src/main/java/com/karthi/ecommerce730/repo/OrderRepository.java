package com.karthi.ecommerce730.repo;


import com.karthi.ecommerce730.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

}
