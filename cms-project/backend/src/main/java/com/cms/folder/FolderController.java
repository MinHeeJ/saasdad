package com.cms.folder;
import com.cms.common.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/folders") @RequiredArgsConstructor
public class FolderController {
  private final FolderService folderService;
  @GetMapping("/root") public Result<List<FolderVO>> root(@RequestParam(defaultValue = "false") boolean portalMode){ return Result.ok(folderService.getRootFolders(portalMode)); }
  @GetMapping("/{folderCode}/children") public Result<FolderTreeVO> children(@PathVariable String folderCode,@RequestParam(defaultValue = "false") boolean portalMode){ return Result.ok(folderService.getChildren(folderCode,portalMode)); }
  @PostMapping public Result<Folder> create(@RequestBody @Valid FolderCreateDTO dto){ return Result.ok(folderService.create(dto)); }
  @PutMapping public Result<Folder> update(@RequestBody @Valid FolderUpdateDTO dto){ return Result.ok(folderService.update(dto)); }
  @DeleteMapping("/{folderCode}") public Result<Void> delete(@PathVariable String folderCode){ folderService.delete(folderCode); return Result.okMessage("deleted"); }
}
