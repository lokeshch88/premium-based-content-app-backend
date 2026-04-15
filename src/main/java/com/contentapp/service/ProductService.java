package com.contentapp.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.contentapp.Dto.ContentDTO;
import com.contentapp.Dto.ProductDto;
import com.contentapp.Entity.Category;
import com.contentapp.Entity.Content;
import com.contentapp.Entity.Product;
import com.contentapp.repo.CategoryRepo;
import com.contentapp.repo.ProductRepository;

import javassist.bytecode.stackmap.BasicBlock.Catch;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private CategoryRepo categoryRepository;

	// Create a new product
	public ProductDto createProduct(ProductDto productDto, MultipartFile imageFile) {
		try {
			

			Product product = modelMapper.map(productDto, Product.class);

			product.setCreatedAt(LocalDateTime.now());
			// Map DTO to Entity
//     			product.setCategoryId(categoryRepo.findById(productDto.getCategoryId())
//     					.orElseThrow(() -> new RuntimeException("Category not found")));

			if (imageFile != null && !imageFile.isEmpty())
     		            product.setImageData(imageFile.getBytes());
				product.setCreatedAt(LocalDateTime.now());
				
//			if (productDto.getContent() != null && !productDto.getContent().isEmpty()) {
//				for (Content c : product.getContent()) {
//					
//					
//					c.setProduct(product);
//				}
//			}
				
				  //  Handle content files
		        if (productDto.getContent() != null && !productDto.getContent().isEmpty()) {

		            for (int i = 0; i < productDto.getContent().size(); i++) {

		                ContentDTO contentDto = productDto.getContent().get(i);
		                Content content = product.getContent().get(i);

		                // Check if file exists
		                if (contentDto.getFile() != null && !contentDto.getFile().isEmpty()) {

		                    // Create unique folder
		                    String folder = String.valueOf(System.currentTimeMillis());

		                    Path path = Paths.get("uploads", folder);
		                    Files.createDirectories(path);

//		                    String fileName = contentDto.getFile().getOriginalFilename();
		                    String original = contentDto.getFile().getOriginalFilename();

		                 //  remove spaces + unsafe chars
		                 String fileName = original
		                         .replaceAll("\\s+", "_")        // spaces → _
		                         .replaceAll("[^a-zA-Z0-9._-]", ""); // remove special chars

		                    Path filePath = path.resolve(fileName);

		                    // Save file
		                    Files.copy(contentDto.getFile().getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

		                    
		                    // SET manually
		                    content.setFileName(fileName);
		                    content.setFileSize(contentDto.getFile().getSize());
//		                    entity.setFileUrl("uploads/" + folder + "/" + fileName);
		                    // Set URL
		                    String fileUrl ="uploads/" + folder + "/" + fileName;

		                    content.setFileUrl(fileUrl);
		                }

		                // 🔥 Set relationship
		                content.setProduct(product);
		            }
		        }
//			
			
			// save entity
			Product savedProduct = productRepository.save(product);

			// map to DTO

			return modelMapper.map(savedProduct, ProductDto.class);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	// Get productdto by ID
	public ProductDto getProductById(Long productId) {
		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new RuntimeException("Product not found"));
		ProductDto productDto = mapToDTO(product);
		return productDto;
	}

	public Product getProductByIdForUpdate(Long productId) {
		return productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
	}

//    // Get all products
//    public List<Product> getAllProducts() {
//        return productRepository.findAll();
//    }

	public List<ProductDto> getAllProducts() {

		List<Product> products = productRepository.findAll();

		return products.stream().map(this::mapToDTO).collect(Collectors.toList());
		
//		return products.stream() .map(ProductDto::new) .collect(Collectors.toList());
	}

	private ProductDto mapToDTO(Product product) {

		ProductDto dto = new ProductDto();

		dto.setId(product.getId());
		dto.setName(product.getName());
		dto.setDescription(product.getDescription());
		
//        dto.setMaxSubscriptions(product.getMaxSubscriptions());
		dto.setCreatedAt(product.getCreatedAt());
		dto.setIsActive(product.getIsActive());
		dto.setImageUrl(product.getImageUrl());
		dto.setRating(product.getRating());
		dto.setUpdatedAt(product.getUpdatedAt());
		
		if(product.getCategoryId()!=null)
		dto.setCategoryId(product.getCategoryId().getId());

		//map image lob to string 
		if (product.getImageData() != null) {
			dto.setImageBase64(Base64.getEncoder().encodeToString(product.getImageData()));
		}
		// map content
		if (product.getContent() != null) {
			List<ContentDTO> contentDTOList = product.getContent().stream().map(this::mapContentToDTO)
					.collect(Collectors.toList());

			dto.setContent(contentDTOList);
		}

		return dto;
	}

	private ContentDTO mapContentToDTO(Content content) {

		ContentDTO dto = new ContentDTO();

		dto.setId(content.getId());
		dto.setTitle(content.getTitle());
		dto.setDescription(content.getDescription());
		dto.setFileName(content.getFileName());
		dto.setFileType(content.getFileType());
		dto.setFileUrl(content.getFileUrl());
		dto.setPremium(content.isPremium());
		dto.setDownloadable(content.isDownloadable());
		dto.setActive(content.isActive());
		dto.setRating(content.getRating());
		dto.setSequenceOrder(content.getSequenceOrder());
		dto.setCreatedAt(content.getCreatedAt());
		dto.setUpdatedAt(content.getUpdatedAt());
		dto.setUploadedAt(content.getUploadedAt());

		return dto;
	}

	// Update an existing product
	public Product updateProduct(Long productId, ProductDto updatedProduct, MultipartFile image) {
		try {
		Product existingProduct = getProductByIdForUpdate(productId);

		existingProduct.setName(updatedProduct.getName());
		existingProduct.setDescription(updatedProduct.getDescription());
	
//		existingProduct.setImageUrl(updatedProduct.getImageUrl());
		if (image != null && !image.isEmpty())
		existingProduct.setImageData(image.getBytes());
		existingProduct.setIsActive(updatedProduct.getIsActive());

		//fetch category
		
			Category category=categoryRepository.findById(updatedProduct.getCategoryId()).orElseThrow(()-> new RuntimeException("Catgeory not found")) ;

		
		existingProduct.setCategoryId(category);
		existingProduct.setRating(updatedProduct.getRating());
		existingProduct.setUpdatedAt(LocalDateTime.now());

//		if(updatedProduct.getContent()!=null) {
//			
////				c.getProduct(  )
//				 List<Content> contents = updatedProduct.getContent();
//
//			        for (Content c : contents) {
//			            c.setProduct(existingProduct); 
//			        }
//
//			        existingProduct.setContent(contents);
//			}
		
		if (updatedProduct.getContent() != null) {

		    List<Content> contentList = updatedProduct.getContent().stream()
		            .map(dto -> {
		                Content c = modelMapper.map(dto, Content.class);
		                c.setProduct(existingProduct); // 🔗 IMPORTANT
		                return c;
		            })
		            .collect(Collectors.toList());

		    existingProduct.setContent(contentList);
		}
		
		return productRepository.save(existingProduct);

	}catch(Exception e){
		e.printStackTrace();
		return null;
	}
		
}

	// Delete product
	public void deleteProduct(Long productId) {
		productRepository.deleteById(productId);
	}
}
