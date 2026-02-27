package com.teluko.ecom_project.controller;

import com.teluko.ecom_project.model.Product;
import com.teluko.ecom_project.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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



}

