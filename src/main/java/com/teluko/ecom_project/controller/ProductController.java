package com.teluko.ecom_project.controller;

import com.teluko.ecom_project.model.Product;
import com.teluko.ecom_project.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")  // By default all url passing through "api"
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/greet")
    public String greet(){
         return "hey My name is saikat";
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{pId}")
    public  ResponseEntity<Product>getProduct(@PathVariable int pId){
             Product product =  service.getProductById(pId);
             if(product!=null){
                 return new ResponseEntity<>(service.getProductById(pId),HttpStatus.OK);
             }
            else
             {
                 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
             }
    }


    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
       try{
           Product product1=  service.addProduct(product, imageFile);
           return new  ResponseEntity<> (product1, HttpStatus.CREATED);
       }catch (Exception e){
           return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
       }
    }


    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductId( @PathVariable int productId){
        Product product =  service.getProductById(productId);
        byte[] imageFile = product.getImageData();
        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateMethod(@PathVariable int id, @RequestPart Product product,
                                               @RequestPart MultipartFile imageFile) throws IOException {


        Product product1 = null;
        try {
            product1 = service.updateProdct(id, product, imageFile);
        } catch (IOException e) {
            return new ResponseEntity<>("Failed to update", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if(product1!=null){
             return new ResponseEntity<>("Update fale", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("failed to Update" , HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        Product product =  service.getProductById(id);

        if(product!=null){
            service.delelteProduct(id);
            return new ResponseEntity<>("Delte Prodcut", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("failed to delte Prodcut", HttpStatus.NOT_FOUND);
        }

    }


}

