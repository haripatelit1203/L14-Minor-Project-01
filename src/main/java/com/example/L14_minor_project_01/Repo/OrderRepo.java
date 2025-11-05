package com.example.L14_minor_project_01.Repo;

import com.example.L14_minor_project_01.Entity.Order;
import com.example.L14_minor_project_01.Entity.OrderStatus;
import com.example.L14_minor_project_01.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface OrderRepo extends JpaRepository<Order,Long> {
    List<Order> findByStatusAndUser(OrderStatus status, User user);

}
