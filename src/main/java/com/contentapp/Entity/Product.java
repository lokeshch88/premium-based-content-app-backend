package com.contentapp.Entity;

import javax.persistence.*;
import javax.validation.constraints.*;

import com.fasterxml.jackson.annotation.JsonIgnore;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;

    @NotNull
    @Size(min = 1, max = 255, message = "Product name must be between 3 and 255 characters")
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @NotNull
    @Lob
    @Column(name = "description", nullable = false)
    private String description;

   
    @Min(0)
    @Column(name = "max_subscriptions")
    private Integer maxSubscriptions;


    @Column(name = "created_at", nullable = false)
   // @Temporal(TemporalType.TIMESTAMP) //not reqd if localdatetime used
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    //@Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime updatedAt;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "image_url")
    private String imageUrl;


    @Column(name = "rating")
    @DecimalMin(value = "0.0", message = "Rating must be between 0 and 5")
    @DecimalMax(value = "5.0", message = "Rating must be between 0 and 5")
    private Double rating;



   
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private  List< Content> content;
    
    @Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] imageData;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="category_id" ) //control fk, without this hibernate also craete same column nm in most cases here we can handle nullble n other parameters
    @JsonIgnore
    private Category categoryId;
    

    

    // Getters and Setters
    
    
    
    public Long getId() {
        return id;
    }

    public Category getCategoryId() {
		return categoryId;
	}


	public void setCategoryId(Category categoryId) {
		this.categoryId = categoryId;
	}


	public Integer getMaxSubscriptions() {
		return maxSubscriptions;
	}


	public void setMaxSubscriptions(Integer maxSubscriptions) {
		this.maxSubscriptions = maxSubscriptions;
	}


	public List<Content> getContent() {
		return content;
	}


	public void setContent(List<Content> content) {
		this.content = content;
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

 


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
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


   


	public byte[] getImageData() {
		return imageData;
	}


	public void setImageData(byte[] imageData) {
		this.imageData = imageData;
	}
    
    
}
