package com.contentapp.Dto;

import java.time.LocalDateTime;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class ContentDTO {

    private Long id;

    private String title;
    private String description;

    private String fileName;
    private String fileType;
    private String fileUrl;
    private Long fileSize;

    private Boolean premium;
    private Boolean downloadable;
    private Boolean active;

    private Double rating;
    private Integer sequenceOrder;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime uploadedAt;
    
    @JsonIgnore
    private MultipartFile file;
	

    // Getters & Setters
    
    

    public Long getId() {
        return id;
    }

    public MultipartFile getFile() {
		return file;
	}

	public void setFile(MultipartFile file) {
		this.file = file;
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

    public Boolean getPremium() {
        return premium;
    }

    public void setPremium(Boolean premium) {
        this.premium = premium;
    }

    public Boolean getDownloadable() {
        return downloadable;
    }

    public void setDownloadable(Boolean downloadable) {
        this.downloadable = downloadable;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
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

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

	@Override
	public String toString() {
		return "ContentDTO [id=" + id + ", title=" + title + ", description=" + description + ", fileName=" + fileName
				+ ", fileType=" + fileType + ", fileUrl=" + fileUrl + ", fileSize=" + fileSize + ", premium=" + premium
				+ ", downloadable=" + downloadable + ", active=" + active + ", rating=" + rating + ", sequenceOrder="
				+ sequenceOrder + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", uploadedAt=" + uploadedAt
				+ ", file=" + file + "]";
	}
    
    
}
