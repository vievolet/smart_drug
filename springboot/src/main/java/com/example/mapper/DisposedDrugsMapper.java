package com.example.mapper;

import com.example.entity.WarningActionRecord;
import org.apache.ibatis.annotations.Select;

import java.util.List;


public interface DisposedDrugsMapper {


    @Select("select * from warning_action_record where warning_action_record.drugname like CONCAT('%', #{name}, '%') " +
            " order by warning_action_record.id ")
    List<WarningActionRecord> selectAll(String name);
}
