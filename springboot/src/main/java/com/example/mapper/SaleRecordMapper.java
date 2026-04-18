package com.example.mapper;

import com.example.entity.Drug;
import com.example.entity.SaleOrder;
import com.example.entity.SaleOrderItem;
import com.example.vo.SaleRecordVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface SaleRecordMapper {

    /**
     * 根据订单号查询订单
     */
    @Select("SELECT * FROM sale_order WHERE order_number = #{orderNumber}")
    SaleOrder selectByOrderNumber(String orderNumber);

    @Select("SELECT * FROM sale_order_item WHERE order_id = #{orderId}")
    List<SaleOrderItem> selectByOrderId(String orderId);

    @Select("<script>" +
            "SELECT " +
            "    so.order_id, " +
            "    so.order_number, " +
            "    soi.drug_id, " +
            "    d.drugname, " +
            "    d.manufacturer, " +
            "    d.specification, " +
            "    soi.quantity, " +
            "    soi.unit_price AS price, " +
            "    soi.total_price, " +
            "    so.sale_time, " +
            "    so.customer_name, " +
            "    so.customer_phone, " +
            "    so.staff_name " +
            "FROM " +
            "    sale_order so " +
            "JOIN " +
            "    sale_order_item soi ON so.order_id = soi.order_id " +
            "JOIN " +
            "    drugs d ON soi.drug_id = d.drugid " +
            "<where> " +
            "    <if test='searchKey != null and searchKey != \"\"'> " +
            "        AND ( " +
            "            so.order_number LIKE CONCAT('%', #{searchKey}, '%') " +
            "            OR so.customer_name LIKE CONCAT('%', #{searchKey}, '%') " +
            "            OR d.drugname LIKE CONCAT('%', #{searchKey}, '%') " +
            "        ) " +
            "    </if> " +
            "    <if test='startDate != null and startDate != \"\"'> " +
            "        AND DATE(so.sale_time) &gt;= #{startDate} " +
            "    </if> " +
            "    <if test='endDate != null and endDate != \"\"'> " +
            "        AND DATE(so.sale_time) &lt;= #{endDate} " +
            "    </if> " +
            "</where> " +
            "ORDER BY so.sale_time DESC" +
            "</script>")
    List<SaleRecordVO> selectSaleRecordsPage(
            @Param("searchKey") String searchKey,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate);

    /**
     * 根据药品名称模糊查询
     */
    @Select("SELECT * FROM drug WHERE drugname LIKE CONCAT('%', #{drugname}, '%')")
    List<Drug> selectByDrugname(String drugname);


    @Insert("insert into sale_order (order_number, customer_name, customer_phone ,staff_id, staff_name, total_amount ,sale_time, create_time ) values (#{orderNumber}, #{customerName}, #{customerPhone}, #{staffId}, #{staffName}, #{totalAmount}, #{saleTime}, #{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "orderid", keyColumn = "order_id")
    void insert1(SaleOrder saleOrder);

    @Insert("insert into sale_order_item (order_id, drug_id, quantity ,unit_price, total_price ) values (#{orderId}, #{drugId}, #{quantity}, #{unitPrice}, #{totalPrice})")
    void insert2(SaleOrderItem saleOrderItem);


    @Select("select * from drug_batches where drugid = #{drugid}")
    Drug selectById(Integer drugid);

    @Update("update drug_batches set stock=#{stock} where drugid=#{drugid}")
    void updateById(@Param("drugid") Integer drugid, @Param("stock") Integer stock);


}




