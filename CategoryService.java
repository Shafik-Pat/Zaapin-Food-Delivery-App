package org.tronsof.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.tronsof.Entity.Category;
import org.tronsof.Repository.CategoryRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Value("${image.upload.folder}")
    String folderPath;

    public ResponseEntity<?> addNewCategory(String categoryName, MultipartFile image) {
        try {
            Category category = new Category();
            if (!image.isEmpty()) {
                long timeMillis = System.currentTimeMillis();
                String targetPath = folderPath + timeMillis + ".jpg";

                Files.copy(image.getInputStream(), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
                category.setCategoryImage(timeMillis + ".jpg");

            } else {
                category.setCategoryImage(null);
            }

            category.setCategoryName(categoryName);
            Category save = categoryRepository.save(category);
            return new ResponseEntity<>(save, HttpStatus.CREATED);
        } catch (IOException e) {
            System.out.println(e);
        }

        return new ResponseEntity<>("Internal Server error", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }
}
