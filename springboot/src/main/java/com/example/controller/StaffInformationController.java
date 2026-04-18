package com.example.controller;

import com.example.common.Result;
import com.example.entity.StaffInformation;
import com.example.service.StaffInformationService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/StaffInformation")
public class StaffInformationController {
    @Resource

    private StaffInformationService staffInformationService;

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize,
                             @RequestParam String name)
                              {//前端不传默认值
        PageInfo<StaffInformation> pageInfo = staffInformationService.selectPage(pageNum, pageSize,name);
        return Result.success(pageInfo);
    }


    @PutMapping("/update")
    public Result update(@RequestBody StaffInformation staffInformation){
        staffInformationService.updateDrug(staffInformation);
        staffInformationService.updateDrugBatches(staffInformation);
        return Result.success();
    }

    @DeleteMapping("/delete/{staffId}")
    public Result delete(@PathVariable Integer staffId){
        staffInformationService.deleteById(staffId);
        return Result.success();
    }

}
