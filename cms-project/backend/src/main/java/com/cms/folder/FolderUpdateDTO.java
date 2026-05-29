package com.cms.folder;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class FolderUpdateDTO {
  @NotBlank private String folderCode;
  @NotBlank private String title;
  private String description;
  private Boolean active = true;
}
