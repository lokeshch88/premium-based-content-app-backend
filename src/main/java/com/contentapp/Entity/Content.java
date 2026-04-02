package com.contentapp.Entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;

@Entity
@Table(name = "contents")
public class Content {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String title;

	private String description;

	@Column(name = "file_name")
	private String fileName;

	@Column(name = "file_type")
	private String fileType;
	// PDF, VIDEO, IMAGE, DOC, ZIP .

	@Column(name = "file_url")
	private String fileUrl;
	// file path
	@Column(name = "file_size")
	private Long fileSize;

	private boolean premium;
	// true = premium content
	// false = free content

	private boolean downloadable;

	private boolean active;

	@Column(name = "uploaded_at")
	private LocalDateTime uploadedAt;

	@Column(name = "sequence_order")
	private Integer sequenceOrder;

	@Column(name = "created_at")
	// @Temporal(TemporalType.TIMESTAMP) //not reqd if localdatetime used
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	// @Temporal(TemporalType.TIMESTAMP)
	private LocalDateTime updatedAt;
	@Column(name = "rating")
	@DecimalMin(value = "0.0", message = "Rating must be between 0 and 5")
	@DecimalMax(value = "5.0", message = "Rating must be between 0 and 5")
	private Double rating;
	@ManyToOne
	@JoinColumn(name = "product_id")
	private Product product;

	public Content(Long id, String title, String description, String fileName, String fileType, String fileUrl,
			Long fileSize, boolean premium, boolean downloadable, boolean active, LocalDateTime uploadedAt,
			Integer sequenceOrder, LocalDateTime createdAt, LocalDateTime updatedAt,
			@DecimalMin(value = "0.0", message = "Rating must be between 0 and 5") @DecimalMax(value = "5.0", message = "Rating must be between 0 and 5") Double rating,
			Product product) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.fileName = fileName;
		this.fileType = fileType;
		this.fileUrl = fileUrl;
		this.fileSize = fileSize;
		this.premium = premium;
		this.downloadable = downloadable;
		this.active = active;
		this.uploadedAt = uploadedAt;
		this.sequenceOrder = sequenceOrder;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.rating = rating;
		this.product = product;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileType() {
		return fileType;
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public String getFileUrl() {
		return fileUrl;
	}

	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	public Long getFileSize() {
		return fileSize;
	}

	public void setFileSize(Long fileSize) {
		this.fileSize = fileSize;
	}

	public boolean isPremium() {
		return premium;
	}

	public void setPremium(boolean premium) {
		this.premium = premium;
	}

	public boolean isDownloadable() {
		return downloadable;
	}

	public void setDownloadable(boolean downloadable) {
		this.downloadable = downloadable;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public LocalDateTime getUploadedAt() {
		return uploadedAt;
	}

	public void setUploadedAt(LocalDateTime uploadedAt) {
		this.uploadedAt = uploadedAt;
	}

	public Integer getSequenceOrder() {
		return sequenceOrder;
	}

	public void setSequenceOrder(Integer sequenceOrder) {
		this.sequenceOrder = sequenceOrder;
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

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Content() {
		super();
	}

}