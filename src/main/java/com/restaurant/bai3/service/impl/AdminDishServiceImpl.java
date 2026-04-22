package com.restaurant.bai3.service.impl;

import com.restaurant.bai3.model.AdminDish;
import com.restaurant.bai3.service.AdminDishService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class AdminDishServiceImpl implements AdminDishService {

    private final List<AdminDish> dishes = new ArrayList<>();

    public AdminDishServiceImpl() {
        dishes.add(new AdminDish(1L, "Phở bò", 45000, "Món nước", "Phở bò truyền thống"));
        dishes.add(new AdminDish(2L, "Cơm gà", 50000, "Món cơm", "Cơm gà xé phay"));
        dishes.add(new AdminDish(3L, "Bún chả", 40000, "Món nước", "Bún chả Hà Nội"));
        dishes.add(new AdminDish(10L, "Mì xào hải sản", 60000, "Món xào", "Mì xào với hải sản tươi"));
    }

    @Override
    public List<AdminDish> findAll() {
        return new ArrayList<>(dishes);
    }

    @Override
    public Optional<AdminDish> findById(Long id) {
        return dishes.stream()
                .filter(dish -> Objects.equals(dish.getId(), id))
                .findFirst()
                .map(this::copyDish);
    }

    @Override
    public Optional<AdminDish> update(AdminDish dish) {
        for (int i = 0; i < dishes.size(); i++) {
            if (Objects.equals(dishes.get(i).getId(), dish.getId())) {
                AdminDish updated = copyDish(dish);
                dishes.set(i, updated);
                return Optional.of(copyDish(updated));
            }
        }
        return Optional.empty();
    }

    private AdminDish copyDish(AdminDish source) {
        return new AdminDish(
                source.getId(),
                source.getName(),
                source.getPrice(),
                source.getCategory(),
                source.getDescription()
        );
    }
}