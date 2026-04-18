package com.example.service;

import com.example.entity.Account;
import com.example.entity.Admin;
import com.example.exception.CustomException;
import com.example.mapper.AdminMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class AdminService {

    @Resource
    private AdminMapper adminMapper;

    /**
     *登录
     */
    public Account login(Account account){
        Account dbAdmin = adminMapper.selectByUsername(account.getUsername());
        if(dbAdmin == null){
            //没用户
            throw new CustomException("账号或密码错误");
        }
        //如果查到账号，就比较密码
        //将表单传来的密码和数据库密码比较
        if(!account.getPassword().equals(dbAdmin.getPassword())){
            //不匹配就报错
            throw new CustomException("账号或密码错误");
        }
        return dbAdmin;
    }
}
