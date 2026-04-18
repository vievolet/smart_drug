package com.example.controller;

import com.example.common.Result;
import com.example.entity.DrugSelect;
import com.example.entity.TableDrugSubCategoryRelData;
import com.example.service.DrugSelectService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
@RestController
@RequestMapping("/DrugSelect")
public class DrugSelectController {
    @Resource

    private DrugSelectService drugSelectService;

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize,
                             @RequestParam String name){
        PageInfo<DrugSelect> pageInfo = drugSelectService.selectpage(pageNum, pageSize,name);

        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public  Result add1(@RequestBody DrugSelect drugSelect){
        drugSelectService.addDrugs(drugSelect);
        drugSelectService.addDrugBatches(drugSelect);
        return Result.success(drugSelect);

    }

    @PostMapping("/addDrugSubCategoryRel")
    public Result add2(@RequestBody List<TableDrugSubCategoryRelData> tableDrugSubCategoryRelDataList){
        drugSelectService.addDrugSubCategoryRel(tableDrugSubCategoryRelDataList);
        return  Result.success();
    }

    @DeleteMapping("/delete/{drugid}")
    public Result delete(@PathVariable Integer drugid){
        drugSelectService.delete(drugid);
        return Result.success();
    }



}
