package com.cms.article;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class ArticleUpdateDTO { @NotBlank private String articleCode; @NotBlank private String title; private String contentMd; @NotBlank private String folderCode; }
