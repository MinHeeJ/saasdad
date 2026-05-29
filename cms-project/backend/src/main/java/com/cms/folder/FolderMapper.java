package com.cms.folder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
@Mapper
public interface FolderMapper {
  List<FolderVO> selectRootFolders();
  Folder selectByCode(@Param("folderCode") String folderCode);
  List<FolderVO> selectChildren(@Param("parentFolderCode") String parentFolderCode);
  int selectChildrenCount(@Param("parentFolderCode") String parentFolderCode);
  int selectArticleCount(@Param("folderCode") String folderCode, @Param("portalMode") boolean portalMode);
  int insert(Folder folder);
  int update(Folder folder);
  int deleteByCode(@Param("folderCode") String folderCode);
}
