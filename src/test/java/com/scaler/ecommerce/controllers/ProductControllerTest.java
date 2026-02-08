package com.scaler.ecommerce.controllers;

import com.scaler.ecommerce.dtos.ProductNotFoundExceptionDto;
import com.scaler.ecommerce.exception.ProductNotFoundException;
import com.scaler.ecommerce.models.Product;
import com.scaler.ecommerce.services.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org. mockito.Mockito. when;

//@SpringBootTest
//class ProductControllerTest {
//
//    @Autowired
//    private ProductController productController;
//
//    @MockBean //THIS IS going to be mock object
//    private ProductService productService;
//
//    @Test
//    void testValidGetProductById() throws ProductNotFoundExceptionDto, ProductNotFoundException {
//
//        Product product=new Product();
//        product.setId(1L);
//        product.setTitle("MacbookPro");
//        product.setPrice(150000.0);
//
//        when(productService.getProductsById(1L))
//                .thenReturn(new Product());
//
//        ResponseEntity<Product> responseEntity=productController.getProductById(1L);
//        Product actualProduct=responseEntity.getBody();
//
//        assertEquals(product,actualProduct);
////        @Test
////        void testInvalidGetProductById(){
////
////        }
//        @Test
//        void testGetAllProducts(){
//            List<Product> expectedProducts=new ArrayList<>();
//            Product p1= new Product();
//            p1.setId(1L);
//            p1.setTitle("Iphone 13");
//
//            Product p2= new Product();
//            p2.setId(2L);
//            p2.setTitle("Iphone 14");
//
//            Product p3= new Product();
//            p3.setId(3L);
//            p3.setTitle("Iphone 15");
//
//            expectedProducts.add(p1);
//            expectedProducts.add(p2);
//            expectedProducts.add(p3);
//
//            when(productService.getAllProducts())
//                    .thenReturn(expectedProducts);
//
//            List<Product> products=productController.getAllProducts();
//
////            if(expectedProducts.size()==products.size()){
////                for (int i=0;i<expectedProducts.size();i++) {
////                    products[i] compares with expectedProducts[i];
////                }
////            }
//
//
//            assertIterableEquals(expectedProducts,products);
//        }
//    }
//}