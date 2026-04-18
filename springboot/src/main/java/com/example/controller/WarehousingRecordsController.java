package com.example.controller;

import com.example.common.Result;
import com.example.entity.WarehousingRecords;
import com.example.service.WarehousingRecordsService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/WarehousingRecords")
public class WarehousingRecordsController {

    @Resource
    private WarehousingRecordsService warehousingRecordsService;

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize,
                             @RequestParam String name){
        PageInfo<WarehousingRecords> pageInfo = warehousingRecordsService.selectpage(pageNum, pageSize,name);
        return Result.success(pageInfo);
    }

}
