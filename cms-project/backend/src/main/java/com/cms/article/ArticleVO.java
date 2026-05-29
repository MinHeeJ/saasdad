package com.cms.article;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class ArticleVO {
  private String articleCode; private String folderCode; private String folderTitle; private String title; private String contentMd;
  private String status; private LocalDateTime publishedAt; private LocalDateTime createdAt; private LocalDateTime updatedAt;
}
