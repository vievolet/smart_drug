package com.example.controller;


import com.example.common.Result;
import com.example.entity.WarningActionRecord;
import com.example.service.DisposedDrugsService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/DisposedDrugs")
public class DisposedDrugsController {

    @Resource

    private DisposedDrugsService disposedDrugsService;


    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize,
                             @RequestParam String name){
        PageInfo<WarningActionRecord> pageInfo = disposedDrugsService.selectpage(pageNum, pageSize,name);

        return Result.success(pageInfo);
    }





}
