package com.example.mapper;

import com.example.entity.Admin;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface AdminInfMapper {
    @Select("select * from admin where username=#{username}")
    List<Admin> selectAll(String username);

    @Update("update admin set name=#{name},password=#{password},tel=#{tel} where username=#{username} ")
    void updateById(Admin admin);
}
