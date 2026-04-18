package com.example.service;
import com.example.entity.Drug;
import com.example.entity.SaleOrder;
import com.example.entity.SaleOrderItem;
import com.example.mapper.SaleRecordMapper;
import com.example.vo.BatchSaleRequest;
import com.example.vo.SaleItemRequest;
import com.example.vo.SaleRecordVO;
import com.github.pagehelper.IPage;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class SaleRecordsService {

    @Autowired
    private SaleRecordMapper saleRecordMapper;


    @Transactional
    public boolean addSaleRecord(Map<String, Object> saleRecord) {
        try {
            // 1. 提取前端传来的参数
            Integer drugId = (Integer) saleRecord.get("drugid");
            Integer quantity = (Integer) saleRecord.get("quantity");
            Float unitPrice = new Float(saleRecord.get("unitPrice").toString());
            Float totalPrice = new Float(saleRecord.get("totalPrice").toString());
            String customerName = (String) saleRecord.get("customerName");
            String customerPhone = (String) saleRecord.get("customerPhone");
            String staffId = (String) saleRecord.get("staffId");

            // 2. 生成订单号
            String orderNumber = generateOrderNumber();

            // 3. 创建订单主表记录
            SaleOrder saleOrder = new SaleOrder();
            saleOrder.setOrderNumber(orderNumber);
            saleOrder.setCustomerName(customerName);
            saleOrder.setCustomerPhone(customerPhone);
            saleOrder.setStaffId(staffId);
            saleOrder.setStaffName("管理员"); // 因为不使用staff表，这里直接设置为管理员
            saleOrder.setTotalAmount(totalPrice);
            saleOrder.setSaleTime(new Date());
            saleOrder.setCreateTime(new Date());
            saleRecordMapper.insert1(saleOrder);

            // 4. 创建订单明细表记录
            SaleOrderItem saleOrderItem = new SaleOrderItem();
            saleOrderItem.setOrderId(saleOrder.getOrderid());
            saleOrderItem.setDrugId(drugId);
            saleOrderItem.setQuantity(quantity);
            saleOrderItem.setUnitPrice(unitPrice);
            saleOrderItem.setTotalPrice(totalPrice);
            saleRecordMapper.insert2(saleOrderItem);

            // 5. 更新药品库存
            updateDrugStock(drugId, quantity);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("添加售出记录失败", e);
        }
    }

    @Transactional
    public boolean addBatchSaleRecords(BatchSaleRequest batchSaleRequest) {
        try {
            // 1. 生成订单号
            String orderNumber = generateOrderNumber();

            // 2. 创建订单主表记录
            SaleOrder saleOrder = new SaleOrder();
            saleOrder.setOrderNumber(orderNumber);
            saleOrder.setCustomerName(batchSaleRequest.getCustomerName());
            saleOrder.setCustomerPhone(batchSaleRequest.getCustomerPhone());
            saleOrder.setStaffId(batchSaleRequest.getStaffId());
            saleOrder.setStaffName("管理员"); // 因为不使用staff表，这里直接设置为管理员
            saleOrder.setTotalAmount(batchSaleRequest.getTotalAmount());
            saleOrder.setSaleTime(new Date());
            saleOrder.setCreateTime(new Date());
            saleRecordMapper.insert1(saleOrder);

            // 3. 创建订单明细表记录
            for (SaleItemRequest item : batchSaleRequest.getItems()) {
                SaleOrderItem saleOrderItem = new SaleOrderItem();
                saleOrderItem.setOrderId(saleOrder.getOrderid());
                saleOrderItem.setDrugId(item.getDrugid());
                saleOrderItem.setQuantity(item.getQuantity());
                saleOrderItem.setUnitPrice(item.getUnitPrice());
                saleOrderItem.setTotalPrice(item.getTotalPrice());
                saleRecordMapper.insert2(saleOrderItem);

                // 4. 更新药品库存
                updateDrugStock(item.getDrugid(), item.getQuantity());
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("批量添加售出记录失败", e);
        }
    }


    public PageInfo<SaleRecordVO> selectSaleRecordsPage(int pageNum, int pageSize, String searchKey, String startDate, String endDate) {
        // 开启PageHelper分页
        PageHelper.startPage(pageNum, pageSize);
        // 执行查询
        List<SaleRecordVO> saleRecordVOS=saleRecordMapper.selectSaleRecordsPage(searchKey, startDate, endDate);
        return PageInfo.of(saleRecordVOS);
    }


    /**
     * 生成订单号
     */
    private String generateOrderNumber() {
        // 生成格式为：年月日时分秒+4位随机数
        String timestamp = String.valueOf(System.currentTimeMillis());
        String random = String.valueOf((int) ((Math.random() * 9 + 1) * 1000));
        return "SO" + timestamp + random;
    }

    /**
     * 更新药品库存
     */
    private void updateDrugStock(Integer drugid, Integer quantity) {
        // 查询当前药品
        Drug drug = saleRecordMapper.selectById(drugid);
        if (drug == null) {
            throw new RuntimeException("药品不存在");
        }

        // 检查库存是否充足
        if (drug.getStock() < quantity) {
            throw new RuntimeException("药品库存不足");
        }

        // 更新库存
        int newStock = drug.getStock() - quantity;
        saleRecordMapper.updateById(drugid, newStock);
    }
}
