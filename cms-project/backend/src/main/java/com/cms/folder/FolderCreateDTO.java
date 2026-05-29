package com.cms.folder;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class FolderCreateDTO {
  @NotBlank private String title;
  private String description;
  private String parentFolderCode = "-1";
}
