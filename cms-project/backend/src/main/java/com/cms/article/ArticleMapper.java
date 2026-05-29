package com.cms.article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
@Mapper
public interface ArticleMapper {
  ArticleVO selectByCode(@Param("articleCode") String articleCode);
  List<ArticleVO> selectByFolderCode(@Param("folderCode") String folderCode,@Param("portalMode") boolean portalMode);
  List<ArticleVO> selectRecentPublished(@Param("limit") int limit);
  int insert(Article article);
  int update(Article article);
  int updateStatus(@Param("articleCode") String articleCode,@Param("status") String status);
  int deleteByCode(@Param("articleCode") String articleCode);
}
