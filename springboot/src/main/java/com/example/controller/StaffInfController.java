package com.example.controller;

import com.example.common.Result;
import com.example.entity.StaffInformation;
import com.example.service.StaffInfService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/StaffInf")
public class StaffInfController {

    @Resource

    private StaffInfService staffInfService;

    @GetMapping("/selectStaff")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "1") Integer pageSize,
                             @RequestParam String staffId) {//前端不传默认值
        PageInfo<StaffInformation> pageInfo = staffInfService.selectAll(pageNum, pageSize,staffId);
        return Result.success(pageInfo);
    }

    @PutMapping("/addStaff")
    public Result add(@RequestBody StaffInformation staffInformation){
        staffInfService.add(staffInformation);
        return Result.success();
    }
}
