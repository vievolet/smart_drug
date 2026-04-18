package com.example.mapper;


import com.example.entity.StaffLeave;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface StaffLeaveMapper {

    @Select("select * from staff_leave where employee_id=#{employ_id} order by id desc")
     List<StaffLeave> selectAll(String employ_id);

    @Insert("insert into staff_leave (employee_id,name,dept,cause,start,end) values(#{employ_id},#{name},#{dept},#{cause},#{start},#{end})")
    void insert(StaffLeave staffLeave);

    @Delete("delete from staff_leave where id=#{id}")
    void deleteById(Integer id);

    @Select("select * from staff_leave where id=#{id}")
    StaffLeave selectById(int id);

}
