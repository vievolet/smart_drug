package com.example.controller;

import com.example.common.Result;
import com.example.entity.StaffLeave;
import com.example.exception.CustomException;
import com.example.service.StaffLeaveService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;



    @RestController
    @RequestMapping("/StaffLeave")
    public class StaffLeaveController {
        @Resource

        private StaffLeaveService staffLeaveService;

        @GetMapping("/selectPage")
        public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                                 @RequestParam(defaultValue = "2") Integer pageSize,
                                 @RequestParam String employ_id) {//前端不传默认值
            PageInfo<StaffLeave> pageInfo = staffLeaveService.selectAll(pageNum, pageSize,employ_id);
            return Result.success(pageInfo);
        }

        @PostMapping("/add")
        public Result add(@RequestBody StaffLeave staffLeave){
            staffLeaveService.add(staffLeave);
            return Result.success();
        }

        @DeleteMapping("/delete/{id}")
        public Result delete(@PathVariable Integer id){
            String status = staffLeaveService.getLeaveStatus(id);
            if ("待审批".equals(status)) {
                staffLeaveService.deleteById(id);
                return Result.success();
            } else if ("已批准".equals(status)) {
                throw new CustomException("无法撤销已批准的请假记录");
            }
            return Result.error("无法撤回已驳回的请假记录");
        }

}
