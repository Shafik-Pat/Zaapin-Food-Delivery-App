package org.tronsof.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.tronsof.Entity.Category;
import org.tronsof.Entity.OffersCoupans;
import org.tronsof.Entity.Outlets;
import org.tronsof.Entity.Product;
import org.tronsof.Service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@CrossOrigin(origins = "http://localhost:5173/")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/addproduct")
    public ResponseEntity<?> addNewProduct(@RequestParam String productName, @RequestParam String productType, @RequestParam String productCode, @RequestParam String productStrikedPrice, @RequestParam String productDisplayPrice, @RequestParam String productDescription, @RequestParam String recommended, @RequestParam int category, @RequestParam int outletAvailable, @RequestParam int offerAvailable, @RequestParam MultipartFile image) {
        Product save = productService.addNewProduct(productName, productType, productCode, productStrikedPrice, productDisplayPrice, productDescription, recommended, category, outletAvailable, offerAvailable, image);
        return ResponseEntity.status(201).body(save);
    }

    @GetMapping("/allproducts")
    public ResponseEntity<?> getAllProducts(){
        List<Product> productList=productService.getAllProducts();
        return ResponseEntity.status(200).body(productList);
    }

}
