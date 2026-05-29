package com.cms.folder;
import com.cms.article.ArticleVO;
import lombok.Data;
import java.util.List;
@Data
public class FolderTreeVO {
  private java.util.List<FolderVO> folders;
  private java.util.List<ArticleVO> articles;
}
