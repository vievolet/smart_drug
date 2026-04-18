package com.example.service;

import com.example.entity.Dept;
import com.example.entity.StaffInformation;
import com.example.mapper.DeptMapper;
import com.example.mapper.StaffInformationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class DeptService {
    @Resource

    private DeptMapper deptMapper;

    //total 是查询的总数，list是数据列表
    //pageNum当前页码，pageSize每页个数
    public PageInfo<Dept> selectPage(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);//PageHelper插件提供的一个方法，用于设置分页信息。当你调用这个方法后，MyBatis就会自动将接下来的查询结果进行分页
        List<Dept> deptList = deptMapper.selectAll();
        return PageInfo.of(deptList);//这个方法将staffInformationList列表封装在PageInfo对象中，并返回。PageInfo是一个分页信息类，它包含了当前页的数据列表、总的数据条数、当前页码、每页的数据条数等分页信息
    }

    //新增数据
    public void add(Dept dept) {

        deptMapper.insert(dept);
    }

    public void updateById(Dept dept) {
        deptMapper.updateById(dept);
    }

    public void deleteByName(String id) {
        deptMapper.deleteByName(id);
    }
}
//PageHelper会根据设置的分页信息，从获取到的所有数据中选取对应页码的数据。例如，如果pageNum是2，pageSize是5，那么就会选取第6到第10条数据。


