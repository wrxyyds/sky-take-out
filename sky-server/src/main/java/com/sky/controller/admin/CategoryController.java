package com.sky.controller.admin;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/category/")
@Slf4j
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    public Result addCategory(@RequestBody CategoryDTO categoryDTO){
        categoryService.addCategory(categoryDTO);
        return Result.success();
    }

    @DeleteMapping
    public Result deleteCategoryById(@RequestParam Long id){
        categoryService.deleteCategoryById(id);
        return Result.success();
    }

    @PutMapping
    public Result updateCategory(@RequestBody CategoryDTO categoryDTO){
        categoryService.updateCategory(categoryDTO);
        return Result.success();
    }

    @PostMapping("/status/{status}")
    public Result updateCategoryStatus(@PathVariable Integer status, @RequestBody Long id){
        categoryService.updateCategoryStatus(status, id);
        return Result.success();
    }

    @GetMapping("/page")
    public Result<PageResult> getCateGoryOnPage(CategoryPageQueryDTO categoryPageQueryDTO){
        PageResult result = categoryService.getCateGoryOnPage(categoryPageQueryDTO);
        return Result.success(result);
    }

    @GetMapping("/list")
    public Result<List<Category>> getCateGoryListByType(Integer type){
        List<Category> res = categoryService.getCateGoryListByType(type);
        return Result.success(res);
    }
}
