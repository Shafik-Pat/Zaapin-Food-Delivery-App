package org.tronsof.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.tronsof.Entity.Category;
import org.tronsof.Service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@CrossOrigin(origins = "http://localhost:5173")

public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/addcategory")
    public ResponseEntity<?> addNewCategory(@RequestParam String categoryName, @RequestParam MultipartFile image){
        return categoryService.addNewCategory(categoryName,image);
    }

    @GetMapping("/allcategories")
    public ResponseEntity<List<Category>> getAllCategories(){
      List<Category> categoryList = categoryService.getAllCategories();
      return ResponseEntity.status(200).body(categoryList);
    }
}
