package com.example.mapper;

import com.example.entity.StaffInformation;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface StaffInformationMapper {


    @Select("select drugs.drugid, drugs.drugname, drugs.manufacturer ,drugs.specification, drugs.approvalnumber, drugs.price, drug_batches.productiondate ,drug_batches.expirydate,drug_batches.batchnumber,drug_batches.stock " +
            " from drugs " +
            " join drug_batches on drugs.drugid = drug_batches.drugid " +
            " join drug_sub_category_rel on drugs.drugid = drug_sub_category_rel.drugid" + " where drug_sub_category_rel.subcategoryid = #{name}" +
            " order by drugs.drugid ")
    List<StaffInformation> selectAll(String name);


    @Update("update drugs set drugname=#{drugname}, manufacturer=#{manufacturer}, specification=#{specification}, approvalnumber=#{approvalnumber}, price=#{price}, image=#{image} where drugid=#{drugid}")
    void updateDrug(StaffInformation staffInformation);

    // 更新 drug_batches 表
    @Update("update drug_batches set drugname=#{drugname}, productiondate=#{productiondate}, supplier=#{supplier} ,expirydate=#{expirydate}, batchnumber=#{batchnumber}, stock=#{stock} where drugid=#{drugid}")
    void updateDrugBatches(StaffInformation staffInformation);

    @Delete("delete from staff_information where staff_id=#{staffId}")
    void deleteById(Integer staffId);




        @Select("select * from staff where staffname= #{staffname}")
        StaffInformation selectByUsername(String staffname);

        @Insert("insert into staff(staffname,staffpassword,role) value (#{staffname},#{staffpassword},#{role})")
        void InsertStaff(StaffInformation staffInformation);

}
