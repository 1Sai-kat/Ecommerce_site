package com.teluko.ecom_project.service;

import com.teluko.ecom_project.model.Product;
import com.teluko.ecom_project.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;


    public List<Product> getAllProducts() {
        List<Product> all = productRepo.findAll();
        return all;
    }

    public Product getProductById(int pId) {
        return  productRepo.findById(pId).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {

        product.setImageType(imageFile.getContentType());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageData(imageFile.getBytes());
       return  productRepo.save(product);
    }

    public Product updateProdct(int id, Product product, MultipartFile imageFile) throws IOException {
         product.setImageData(imageFile.getBytes());
         product.setImageName(imageFile.getOriginalFilename());
         product.setImageType(imageFile.getContentType());
         return  productRepo.save(product);
    }


    public void delelteProduct(int id) {
        productRepo.delete(productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found")));
        // we can also write another way
        // productRepo.deleteById(id);
    }
}
