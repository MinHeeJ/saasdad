package com.cms.article;
public interface ArticleService {
  ArticleVO get(String articleCode);
  Article create(ArticleCreateDTO dto);
  Article update(ArticleUpdateDTO dto);
  void publish(String articleCode);
  void offline(String articleCode);
  void delete(String articleCode);
}
