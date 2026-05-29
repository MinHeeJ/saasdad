package com.cms.article;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;
@Service @RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {
  private final ArticleMapper articleMapper;
  public ArticleVO get(String articleCode){ return articleMapper.selectByCode(articleCode); }
  public Article create(ArticleCreateDTO dto){
    Article a=new Article(); a.setArticleCode(UUID.randomUUID().toString()); a.setFolderCode(dto.getFolderCode()); a.setTitle(dto.getTitle());
    a.setContentMd(dto.getContentMd()); a.setStatus(ArticleStatus.DRAFT.name()); a.setSort(0); articleMapper.insert(a); return a;
  }
  public Article update(ArticleUpdateDTO dto){
    ArticleVO vo=articleMapper.selectByCode(dto.getArticleCode()); if(vo==null) throw new RuntimeException("article not found");
    Article a=new Article(); a.setArticleCode(dto.getArticleCode()); a.setFolderCode(dto.getFolderCode()); a.setTitle(dto.getTitle());
    a.setContentMd(dto.getContentMd()); a.setStatus(ArticleStatus.DRAFT.name()); a.setPublishedAt(null); articleMapper.update(a); return a;
  }
  public void publish(String articleCode){ articleMapper.updateStatus(articleCode,ArticleStatus.PUBLISHED.name()); }
  public void offline(String articleCode){ articleMapper.updateStatus(articleCode,ArticleStatus.OFFLINE.name()); }
  public void delete(String articleCode){ articleMapper.deleteByCode(articleCode); }
}
