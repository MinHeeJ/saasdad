package com.cms.article;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class ArticleCreateDTO { @NotBlank private String title; private String contentMd; @NotBlank private String folderCode; }
