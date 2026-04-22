package com.restaurant.bai3.service;

import com.restaurant.bai3.model.AdminDish;

import java.util.List;
import java.util.Optional;

public interface AdminDishService {
    List<AdminDish> findAll();
    Optional<AdminDish> findById(Long id);
    Optional<AdminDish> update(AdminDish dish);
}