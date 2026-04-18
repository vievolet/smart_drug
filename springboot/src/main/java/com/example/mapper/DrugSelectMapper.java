package com.example.mapper;

import com.example.entity.DrugSelect;
import com.example.entity.TableDrugSubCategoryRelData;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface DrugSelectMapper {

    @Select("select drugs.drugid, drugs.drugname, drugs.manufacturer ,drugs.specification, drugs.approvalnumber, drugs.price, drugs.image, drug_batches.supplier , drug_batches.productiondate ,drug_batches.expirydate,drug_batches.batchnumber,drug_batches.stock " +
            " from drugs " +
            " join drug_batches on drugs.drugid = drug_batches.drugid " +
            "where drugs.drugname like CONCAT('%', #{name}, '%') " +
            "or drugs.manufacturer like CONCAT('%', #{name}, '%') " +
            " order by drugs.drugid ")
    List<DrugSelect> selectAll(String name);

    @Insert("INSERT INTO drugs (drugname, manufacturer, specification, approvalnumber, price) VALUES (#{drugname}, #{manufacturer}, #{specification}, #{approvalnumber}, #{price})")
    @Options(useGeneratedKeys = true, keyProperty = "drugid", keyColumn = "drugid")
    void addDrugs(DrugSelect drugSelect);

    @Insert("INSERT INTO drug_batches (drugname, drugid, productiondate, supplier,  expirydate, batchnumber, stock) VALUES (#{drugname}, #{drugid}, #{productiondate}, #{supplier}, #{expirydate}, #{batchnumber}, #{stock})")
    void addDrugBatches(DrugSelect drugSelect);

    @Insert("<script>" +
            "INSERT INTO drug_sub_category_rel (drugid, subcategoryid) VALUES " +
            " <foreach collection='list' item='item' separator=','>" +
            " (#{item.drugid}, #{item.subcategoryid})" +
            " </foreach>" +
            " </script>")
    void addDrugSubCategoryRel(@Param("list") List<TableDrugSubCategoryRelData> list);

    @Delete("delete from drugs where drugid=#{drugid}")
    void delete(Integer drugid);

}
