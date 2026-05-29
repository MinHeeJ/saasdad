package com.cms.article;
import com.cms.common.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
public class ArticleController {
  private final ArticleService articleService;
  @GetMapping("/api/health") public Result<Void> health(){ return new Result<>(200,"ok",null); }
  @GetMapping("/api/articles/{articleCode}") public Result<ArticleVO> get(@PathVariable String articleCode){ return Result.ok(articleService.get(articleCode)); }
  @PostMapping("/api/articles") public Result<Article> create(@RequestBody @Valid ArticleCreateDTO dto){ return Result.ok(articleService.create(dto)); }
  @PutMapping("/api/articles") public Result<Article> update(@RequestBody @Valid ArticleUpdateDTO dto){ return Result.ok(articleService.update(dto)); }
  @PutMapping("/api/articles/{articleCode}/publish") public Result<Void> publish(@PathVariable String articleCode){ articleService.publish(articleCode); return Result.okMessage("published"); }
  @PutMapping("/api/articles/{articleCode}/offline") public Result<Void> offline(@PathVariable String articleCode){ articleService.offline(articleCode); return Result.okMessage("offline"); }
  @DeleteMapping("/api/articles/{articleCode}") public Result<Void> delete(@PathVariable String articleCode){ articleService.delete(articleCode); return Result.okMessage("deleted"); }
}
