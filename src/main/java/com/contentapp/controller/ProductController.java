package com.contentapp.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.contentapp.Dto.ProductDto;
import com.contentapp.Entity.Product;
import com.contentapp.service.ProductService;

import javassist.bytecode.stackmap.BasicBlock.Catch;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@RestController
@RequestMapping("/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductService productService;

	private static final Logger log = LoggerFactory.getLogger(ProductController.class);
	
    // Create a new product
	@PostMapping(
		    value = "/create",
		    consumes = { MediaType.MULTIPART_FORM_DATA_VALUE }
		)
		@PreAuthorize("hasRole('ADMIN')")
		public ResponseEntity<ProductDto> createProduct(
		        @RequestPart("product") ProductDto product,
		        @RequestPart(value = "image", required = false) MultipartFile imageFile,
		        HttpServletRequest request 
		) {
		try {
		    log.info("In create new product method for product: "+product);
		    
		    // Map content files
	        MultipartHttpServletRequest multiReq = (MultipartHttpServletRequest) request;

		    for (int i = 0; i < product.getContent().size(); i++) {

	            MultipartFile file = multiReq.getFile("files_" + i);
	            
	            System.out.println("FILE " + i + ": " + file); // 🔥 DEBUG

	            if (file != null) {
	                System.out.println("File name: " + file.getOriginalFilename());
	            }


	            if (file != null && !file.isEmpty()) {
	                product.getContent().get(i).setFile(file);
	            }
	        }

		    ProductDto createdProduct = productService.createProduct(product, imageFile);
		    log.info("Product created with id " + createdProduct.getId());
		    return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
		}
	catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
	}
 }
//     Get product by ID
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long productId) {
        try {
            ProductDto product = productService.getProductById(productId);
            return new ResponseEntity<>(product, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
//
//    // Get product by SKU
//    @GetMapping("/sku/{sku}")
//    public ResponseEntity<Product> getProductBySku(@PathVariable String sku) {
//        try {
//            Product product = productService.getProductBySku(sku);
//            return new ResponseEntity<>(product, HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
//        }
//    }
//
    // Get all products
    @GetMapping("all")
    public List<ProductDto> getAllProducts() {
        return productService.getAllProducts();
    }
//
//    // Get products by category
//    @GetMapping("/category/{category}")
//    public List<Product> getProductsByCategory(@PathVariable String category) {
//        return productService.getProductsByCategory(category);
//    }
//
//    // Get products by brand
//    @GetMapping("/brand/{brand}")
//    public List<Product> getProductsByBrand(@PathVariable String brand) {
//        return productService.getProductsByBrand(brand);
//    }
//
    // Update an existing product
    @PutMapping(value = "/{productId}", consumes = { "multipart/form-data" })
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId, 
    		@RequestPart("product") ProductDto updatedProduct, 
    		@RequestPart(value = "image", required = false) MultipartFile imageFile) {
    	   log.info("In update product method for product: "+updatedProduct);
        try {
            Product updated = productService.updateProduct(productId, updatedProduct, imageFile);
            if (updated != null) {
            	  return new ResponseEntity<>(HttpStatus.OK);
			}
            return new ResponseEntity<>(null, HttpStatus.NOT_MODIFIED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
//
    // Delete product
    @DeleteMapping("/{productId}")
    public ResponseEntity<HttpStatus> deleteProduct(@PathVariable Long productId) {
        try {
            productService.deleteProduct(productId);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
