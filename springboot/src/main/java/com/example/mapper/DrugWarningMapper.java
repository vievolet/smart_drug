package com.example.mapper;

import com.example.entity.*;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface DrugWarningMapper {

    @Select("SELECT " +
            "drugs.drugid, drugs.drugname, drugs.manufacturer, drugs.specification, drugs.approvalnumber, " +
            "drugs.price, " +
            "drug_batches.batchnumber, " +
            "DATE_FORMAT(drug_batches.productiondate, '%Y-%m-%d') as productiondate, " +
            "DATE_FORMAT(drug_batches.expirydate, '%Y-%m-%d') as expirydate, " +
            "drug_batches.stock " +
            "FROM " +
            "drugs " +
            "JOIN " +
            "drug_batches ON drugs.drugid = drug_batches.drugid " +
            "WHERE " +
            "DATEDIFF(drug_batches.expirydate, CURRENT_DATE) <= #{warningDays} " +
            "AND drug_batches.stock > 0 " +
            "ORDER BY " +
            "drug_batches.expirydate ASC")
    List<DrugWarning> selectExpiryWarning(Integer expirywarning);

    @Select("SELECT " +
            " drugs.drugname, drugs.manufacturer, drugs.specification, drugs.approvalnumber, drugs.price, " +
            " SUM(drug_batches.stock) as totalStock, " +
            " COUNT(drug_batches.batchnumber) as batchCount " +
            " FROM " +
            "drugs " +
            " JOIN " +
            "drug_batches ON drugs.drugid = drug_batches.drugid " +
            " GROUP BY " +
            "drugs.drugname, drugs.manufacturer, drugs.specification, drugs.approvalnumber, drugs.price " +
            " HAVING " +
            "totalStock <= #{threshold} " +
            " ORDER BY " +
            "totalStock ASC")
    List<StockWarningInfo> getStockWarningList(@Param("threshold") Integer threshold);



    @Select("SELECT " +
            "batchnumber, productiondate, expirydate, stock " +
            "FROM " +
            "drug_batches " +
            "WHERE " +
            "drugname = #{drugname} " +
            "ORDER BY " +
            "expirydate ASC")
    List<BatchInfo> getBatchesByDrugName(@Param("drugname") String drugname);

    @Select("SELECT expiry_days as expiryDays, stock_threshold as stockThreshold FROM warning_settings LIMIT 1")
    DrugWarningSettings getWarningSettings();


    @Update("update warning_settings set expiry_days=#{expiryDays}, stock_threshold=#{stockThreshold} ")
    void updateWarningSettings(DrugWarningSettings drugWarningSettings);


    @Insert("INSERT INTO warning_action_record (drugname, manufacturer, specification, approvalnumber, batchnumber, expirydate, action_type, remark ,stock ) VALUES (#{drugname}, #{manufacturer}, #{specification}, #{approvalnumber}, #{batchnumber}, #{expirydate}, #{actionType}, #{remark}, #{stock})")
    void addhandleExpiryWarning(WarningActionRecord warningActionRecord);

    @Select("select drugid from drug_batches where batchnumber = #{batchnumber} LIMIT 1 ")
    Integer selectDrugIdByName(String batchnumber);

    @Delete("delete from drugs where drugid=#{drugid}")
    void deleteWarningByDrugId(Integer drugid);
}
