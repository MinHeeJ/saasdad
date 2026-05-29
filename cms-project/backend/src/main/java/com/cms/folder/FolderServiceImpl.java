package com.cms.folder;
import com.cms.article.ArticleMapper;
import com.cms.article.ArticleVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;
@Service @RequiredArgsConstructor
public class FolderServiceImpl implements FolderService {
  private final FolderMapper folderMapper;
  private final ArticleMapper articleMapper;
  public List<FolderVO> getRootFolders(boolean portalMode){
    List<FolderVO> list=folderMapper.selectRootFolders();
    for(FolderVO v:list){ v.setChildrenCount(folderMapper.selectChildrenCount(v.getFolderCode())); v.setArticleCount(folderMapper.selectArticleCount(v.getFolderCode(),portalMode)); }
    return list;
  }
  public FolderTreeVO getChildren(String folderCode, boolean portalMode){
    FolderTreeVO r=new FolderTreeVO();
    r.setFolders(folderMapper.selectChildren(folderCode));
    r.setArticles(articleMapper.selectByFolderCode(folderCode,portalMode));
    return r;
  }
  public Folder create(FolderCreateDTO dto){
    Folder f=new Folder();
    f.setFolderCode(UUID.randomUUID().toString()); f.setTitle(dto.getTitle()); f.setDescription(dto.getDescription());
    f.setParentFolderCode(dto.getParentFolderCode()==null?"-1":dto.getParentFolderCode()); f.setActive(true); f.setSort(0);
    folderMapper.insert(f); return f;
  }
  public Folder update(FolderUpdateDTO dto){
    Folder origin=folderMapper.selectByCode(dto.getFolderCode()); if(origin==null) throw new RuntimeException("folder not found");
    origin.setTitle(dto.getTitle()); origin.setDescription(dto.getDescription()); origin.setActive(dto.getActive());
    folderMapper.update(origin); return origin;
  }
  public void delete(String folderCode){
    if(folderMapper.selectChildrenCount(folderCode)>0) throw new RuntimeException("하위 폴더가 존재합니다.");
    if(folderMapper.selectArticleCount(folderCode,false)>0) throw new RuntimeException("게시글이 존재합니다.");
    folderMapper.deleteByCode(folderCode);
  }
}
