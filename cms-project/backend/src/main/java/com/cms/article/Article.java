package com.cms.article;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class Article {
  private Long id; private String articleCode; private String folderCode; private String title; private String contentMd;
  private String status; private LocalDateTime publishedAt; private Integer sort;
}
