package com.cms.folder;
import lombok.Data;
@Data
public class FolderVO {
  private Long id; private String folderCode; private String title; private String description;
  private String parentFolderCode; private Boolean active; private Integer sort;
  private Integer childrenCount; private Integer articleCount;
}
