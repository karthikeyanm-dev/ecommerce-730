package com.karthi.ecommerce730.service;

import com.karthi.ecommerce730.model.Product;
import com.karthi.ecommerce730.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    ProductRepo productRepo;

    public List<Product> allProducts(){
        return productRepo.findAll();
    }

    public Optional<Product> findProductById(Integer id){
        return productRepo.findById(id);
    }


    public boolean deleteByid(Integer id) {
        productRepo.deleteById(id);
        return  true;
    }

    public Product saveProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImage(image.getBytes());
        return  productRepo.save(product);
    }

    public Product updateProduct(Product existingProduct,Product product, MultipartFile image) throws IOException {
        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setBrand(product.getBrand());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setReleaseDate(product.getReleaseDate());
        existingProduct.setAvailable(product.isAvailable());
        existingProduct.setStockQuantity(product.getStockQuantity());
        if(image!=null){
            existingProduct.setImageName(image.getOriginalFilename());
            existingProduct.setImageType(image.getContentType());
            existingProduct.setImage(image.getBytes());
        }
        return productRepo.save(existingProduct);
    }
}
