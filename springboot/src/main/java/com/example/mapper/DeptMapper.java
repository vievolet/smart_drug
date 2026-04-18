package com.example.mapper;

import com.example.entity.Dept;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface DeptMapper {

    @Select("select * from dept order by id  ")
    List<Dept> selectAll();

    @Insert("insert into dept(name,description,principal) values(#{name},#{description},#{principal})")
    void insert(Dept dept);

    @Update("update dept set name=#{name},description=#{description},principal=#{principal} where id=#{id}")
    void updateById(Dept dept);

    @Delete("delete from dept where id=#{id}")
    void deleteByName(String id);

}
