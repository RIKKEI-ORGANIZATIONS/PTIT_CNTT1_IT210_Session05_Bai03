package com.restaurant.bai3.controller;

import com.restaurant.bai3.model.AdminDish;
import com.restaurant.bai3.service.AdminDishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "OK";
    }
    private final AdminDishService adminDishService;

    public AdminDishController(AdminDishService adminDishService) {
        this.adminDishService = adminDishService;
    }

    @GetMapping({"", "/", "/list"})
    public String dishList(Model model) {
        model.addAttribute("dishes", adminDishService.findAll());
        return "bai3/dish-list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        return adminDishService.findById(id)
                .map(dish -> {
                    model.addAttribute("dish", dish);
                    return "bai3/edit-dish";
                })
                .orElseGet(() -> {
                    model.addAttribute("dishes", adminDishService.findAll());
                    model.addAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
                    return "bai3/dish-list";
                });
    }

    @PostMapping("/edit/{id}")
    public String updateDish(@PathVariable("id") Long id,
                             @ModelAttribute("dish") AdminDish dish,
                             Model model) {
        dish.setId(id);

        return adminDishService.update(dish)
                .map(updated -> "redirect:/bai3/list")
                .orElseGet(() -> {
                    model.addAttribute("dishes", adminDishService.findAll());
                    model.addAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
                    return "bai3/dish-list";
                });
    }
}