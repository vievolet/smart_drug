package com.example.controller;

import com.example.common.Result;
import com.example.entity.DrugWarningSettings;
import com.example.entity.WarningActionRecord;
import com.example.service.DrugWarningService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/DrugWarning")
public class DrugWarningController {

    @Resource
    DrugWarningService drugWarningService;

    @GetMapping("/expiryWarning")
    public Result expiryWarning(@RequestBody @RequestParam(defaultValue = "90") Integer warningDays){

        return Result.success(drugWarningService.selectExpiryWarning(warningDays));
    }

    @GetMapping("/stockWarning")
    public Result stockWarning(@RequestParam(defaultValue = "10") Integer threshold){

        return Result.success(drugWarningService.getStockWarningList(threshold));
    }


    @PostMapping("/handleExpiryWarning")
    public Result handleExpiryWarning(@RequestBody WarningActionRecord warningActionRecord){
        drugWarningService.addhandleExpiryWarning(warningActionRecord);
        return Result.success();
    }

    @DeleteMapping("/delete/{batchnumber}")
    public Result deleteWarning(@PathVariable String batchnumber) {
        drugWarningService.deleteWarningByDrugName(batchnumber);
        return Result.success();
    }




    @GetMapping("/settings")
    public Result selectSetting(){
        DrugWarningSettings warningSettings = drugWarningService.getWarningSettings();
        return Result.success(warningSettings);
    }


    @PostMapping("/settings")
    public Result updateSetting(@RequestBody  DrugWarningSettings drugWarningSettings){
        drugWarningService.updateWarningSettings(drugWarningSettings);
        return Result.success();
    }





}
