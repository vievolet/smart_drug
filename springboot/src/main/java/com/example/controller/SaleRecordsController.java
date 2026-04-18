package com.example.controller;

import com.example.common.Result;
import com.example.service.SaleRecordsService;
import com.example.vo.BatchSaleRequest;
import com.example.vo.SaleRecordVO;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/SaleRecords")
public class SaleRecordsController {

        @Autowired
        private SaleRecordsService saleRecordsService;

        /**
         * 添加单个售出记录
         */
        @PostMapping("/add")
        public Result add(@RequestBody Map<String, Object> saleOrder) {
             saleRecordsService.addSaleRecord(saleOrder);
             return Result.success();
        }

        /**
         * 批量添加售出记录
         */
        @PostMapping("/addBatch")
        public Result addBatch(@RequestBody BatchSaleRequest batchSaleRequest) {
             saleRecordsService.addBatchSaleRecords(batchSaleRequest);
             return Result.success();
        }

        @GetMapping("/selectPage")
        public Result  selectPage(
                @RequestParam(defaultValue = "1") Integer pageNum,
                @RequestParam(defaultValue = "10") Integer pageSize,
                @RequestParam(required = false) String searchKey,
                @RequestParam(required = false) String startDate,
                @RequestParam(required = false) String endDate) {
                PageInfo<SaleRecordVO> pageInfo = saleRecordsService.selectSaleRecordsPage(pageNum, pageSize, searchKey, startDate, endDate);
               return Result.success(pageInfo);
        }


}
