package com.example.mapper;

import com.example.entity.StaffInformation;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface StaffInfMapper {
    @Select("select * from staff_information where staff_id=#{staffId}")
    List<StaffInformation> selectAll(String staffId);

    @Update("update staff_information set staff_name=#{staffName},staff_sex=#{staffSex},staff_age=#{staffAge},staff_address=#{staffAddress},password=#{password},staff_tel=#{staffTel} where staff_id=#{staffId} ")
    void updateById(StaffInformation staffInformation);
}
