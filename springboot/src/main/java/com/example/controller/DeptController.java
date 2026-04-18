package com.example.controller;

import com.example.common.Result;
import com.example.entity.Dept;
import com.example.service.DeptService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/Dept")
public class DeptController {
    @Resource

    private DeptService deptService;

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize) {//前端不传默认值
        PageInfo<Dept> pageInfo = deptService.selectPage(pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Dept dept){
        deptService.add(dept);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Dept dept){
        deptService.updateById(dept);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable String id){
        deptService.deleteByName(id);
        return Result.success();
    }

}