package com.example.btvnss6.controller;

import com.example.btvnss6.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static List<Food> foodList = new ArrayList<>();
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        if (!model.containsAttribute("food")) {
            model.addAttribute("food", new Food());
        }
        return "food-form";
    }

    @PostMapping("/add")
    public String handleAddFood(
            @ModelAttribute("food") Food food,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes) {

        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Vui lòng đính kèm hình ảnh!");
            return "redirect:/food/add";
        }

        String originalFileName = file.getOriginalFilename();
        String extension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            extension = originalFileName.substring(originalFileName.lastIndexOf(".")).toLowerCase();
        }

        if (!Arrays.asList(".jpg", ".jpeg", ".png").contains(extension)) {
            redirectAttributes.addFlashAttribute("error", "Định dạng file không hợp lệ!");
            return "redirect:/food/add";
        }

        String uniqueFileName = UUID.randomUUID().toString() + extension;

        if (food.getPrice() < 0) {
            redirectAttributes.addFlashAttribute("error", "Giá tiền không được âm!");
            return "redirect:/food/add";
        }

        try {

            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            File destination = new File(uploadDir.getAbsolutePath() + File.separator + uniqueFileName);
            file.transferTo(destination);


            food.setImageUrl(destination.getAbsolutePath());
            foodList.add(food);

            redirectAttributes.addFlashAttribute("message", "Thêm món ăn thành công!");
            redirectAttributes.addFlashAttribute("newFood", food); // Truyền object sang trang detail

            return "redirect:/food/detail";

        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi hệ thống khi lưu file!");
            return "redirect:/food/add";
        }
    }

    @GetMapping("/detail")
    public String showDetail() {

        return "food-detail";
    }

}