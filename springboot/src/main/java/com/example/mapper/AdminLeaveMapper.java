package com.example.mapper;

import com.example.entity.AdminLeave;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface AdminLeaveMapper {
    @Select("select * from staff_leave order by id desc")
    List<AdminLeave> selectAll();

    @Update("UPDATE staff_leave SET status = '已批准' WHERE id = #{id} ")
    void updateById(AdminLeave adminLeave);

    @Update("UPDATE staff_leave SET status = '已驳回' WHERE id = #{id} ")
    void UupdateById(AdminLeave adminLeave);
}