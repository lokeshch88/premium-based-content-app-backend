package com.contentapp.Dto;


import javax.validation.constraints.*;

import org.springframework.web.multipart.MultipartFile;

import com.contentapp.Entity.Content;
import com.contentapp.Entity.Product;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Date;
import java.util.List;

public class ProductDto {

    private Long id;

    @NotNull
    @Size(min = 3, max = 255)
    private String name;

    @NotNull
    private String description;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal price;



    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Boolean isActive;

    private String imageUrl;



    @DecimalMin(value = "0.0")
    @DecimalMax(value = "5.0")
    private Double rating;

    @DecimalMin(value = "0.01")
    private BigDecimal mrp;

    @DecimalMin(value = "0.01")
    private BigDecimal discountPrice;
    
    private  List< ContentDTO> content;
    
	private String imageBase64;
	
	private Long categoryId;

	
	
    public String getImageBase64() {
		return imageBase64;
	}

	public void setImageBase64(String imageBase64) {
		this.imageBase64 = imageBase64;
	}

	// Optional calculated field (transient in response)
    private BigDecimal discountPercentage;

    
    
    public ProductDto() {
		super();
	}

//	public ProductDto(Product product) {
//		this.id = product.getId();
//		this.name = product.getName();
//		this.price = product.getPrice();
//		this.description = product.getDescription(); 
//		
//		this.isActive = product.getIsActive();
//		
//		this.mrp = product.getMrp();
//
//		if (product.getImageData() != null) {
//			this.imageBase64 = Base64.getEncoder().encodeToString(product.getImageData());
//		}
//	}
    // Getters and setters
    // You can generate them via IDE or Lombok if preferred

    public BigDecimal getDiscountPercentage() {
        if (mrp != null && discountPrice != null && mrp.compareTo(BigDecimal.ZERO) > 0) {
            return (mrp.subtract(discountPrice))
                    .divide(mrp, 2, BigDecimal.ROUND_HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
        }
        return BigDecimal.ZERO;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime localDateTime) {
		this.createdAt = localDateTime;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}


	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public BigDecimal getMrp() {
		return mrp;
	}

	public void setMrp(BigDecimal mrp) {
		this.mrp = mrp;
	}

	public BigDecimal getDiscountPrice() {
		return discountPrice;
	}

	public void setDiscountPrice(BigDecimal discountPrice) {
		this.discountPrice = discountPrice;
	}

	public void setDiscountPercentage(BigDecimal discountPercentage) {
		this.discountPercentage = discountPercentage;
	}

	public List<ContentDTO> getContent() {
		return content;
	}

	public void setContent(List< ContentDTO> content) {
		this.content = content;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	

	@Override
	public String toString() {
		return "ProductDto [id=" + id + ", name=" + name + ", description=" + description + ", price=" + price
				+ ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", isActive=" + isActive + ", imageUrl="
				+ imageUrl + ", rating=" + rating + ", mrp=" + mrp + ", discountPrice=" + discountPrice + ", content="
				+ content + ", imageBase64=" + imageBase64 + ", categoryId=" + categoryId 
				+ ", discountPercentage=" + discountPercentage + "]";
	}
	
	
	

   
}

