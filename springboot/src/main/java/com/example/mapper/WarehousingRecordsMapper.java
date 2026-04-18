package com.example.mapper;

import com.example.entity.WarehousingRecords;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface WarehousingRecordsMapper {

    @Select("select * from incoming_goods_records  where drugname like CONCAT('%', #{name}, '%') " +
            "or supplier like CONCAT('%', #{name}, '%') " +
            " order by record_id ")
    List<WarehousingRecords> selectAll(String name);
}
