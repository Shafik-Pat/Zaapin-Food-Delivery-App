package org.tronsof.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.tronsof.Entity.Category;
import org.tronsof.Entity.OffersCoupans;
import org.tronsof.Entity.Outlets;
import org.tronsof.Entity.Product;
import org.tronsof.Repository.CategoryRepository;
import org.tronsof.Repository.OfferCoupansRepository;
import org.tronsof.Repository.OutletRepository;
import org.tronsof.Repository.ProductRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private OfferCoupansRepository offerCoupansRepository;

    @Autowired
    private OutletRepository outletRepository;

    @Value("${image.upload.folder}")
    String folderPath;

    public Product addNewProduct(String productName, String productType, String productCode, String productStrikedPrice, String productDisplayPrice, String productDescription, String recommended, int category, int outletAvailable, int offerAvailable, MultipartFile image) {
        try {
            Product product = new Product();
            if (!image.isEmpty()) {
                long timeMillis = System.currentTimeMillis();
                String targetPath = folderPath + timeMillis + ".jpg";

                Files.copy(image.getInputStream(), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
                product.setImage(timeMillis + ".jpg");
            } else {
                product.setImage(null);
            }

            product.setProductName(productName);
            product.setProductType(productType);
            product.setProductCode(productCode);
            product.setProductStrikedPrice(productStrikedPrice);
            product.setProductDisplayPrice(productDisplayPrice);
            product.setProductDescription(productDescription);
            product.setRecommended(recommended);

            Category category1 = categoryRepository.findByCategoryId(category);
            product.setCategory(category1);

            Outlets outlets = outletRepository.findByOutletId(outletAvailable);
            product.setOutletAvailable(outlets);

            OffersCoupans offersCoupans = offerCoupansRepository.findByOfferCoupanId(offerAvailable);
            product.setOfferAvailable(offersCoupans);

           return productRepository.save(product);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
}
