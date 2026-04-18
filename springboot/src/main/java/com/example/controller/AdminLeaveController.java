package com.example.controller;

import com.example.common.Result;
import com.example.entity.AdminLeave;
import com.example.service.AdminLeaveService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

    @RestController
    @RequestMapping("/AdminLeave")
    public class AdminLeaveController {
        @Resource

        private AdminLeaveService adminLeaveService;

        @GetMapping("/selectPage")
        public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                                 @RequestParam(defaultValue = "2") Integer pageSize
        ) {//前端不传默认值
            PageInfo<AdminLeave> pageInfo = adminLeaveService.selectAll(pageNum, pageSize);
            return Result.success(pageInfo);
        }


        @PutMapping("/approve")
        public Result approve(@RequestBody AdminLeave adminLeave){
            adminLeaveService.updateById(adminLeave);
            return Result.success();
        }


        @PutMapping("/reject")
        public Result reject(@RequestBody AdminLeave adminLeave){
            adminLeaveService.UupdateById(adminLeave);
            return Result.success();
        }

    }
