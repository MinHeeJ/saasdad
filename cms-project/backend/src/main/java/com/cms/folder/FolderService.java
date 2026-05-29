package com.cms.folder;
import java.util.List;
public interface FolderService {
  List<FolderVO> getRootFolders(boolean portalMode);
  FolderTreeVO getChildren(String folderCode, boolean portalMode);
  Folder create(FolderCreateDTO dto);
  Folder update(FolderUpdateDTO dto);
  void delete(String folderCode);
}
