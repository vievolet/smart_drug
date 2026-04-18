package com.example.controller;

import com.example.common.Result;
import com.example.entity.Admin;
import com.example.service.AdminInfService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/AdminInf")
public class AdminInfController {

    @Resource

    private AdminInfService adminInfService;

    @GetMapping("/selectAdmin")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "1") Integer pageSize,
                             @RequestParam String username) {//前端不传默认值
        PageInfo<Admin> pageInfo = adminInfService.selectAll(pageNum, pageSize,username);
        return Result.success(pageInfo);
    }

    @PutMapping("/addAdmin")
    public Result add(@RequestBody Admin admin){
        adminInfService.add(admin);
        return Result.success();
    }
}
