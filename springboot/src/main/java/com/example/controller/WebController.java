package com.example.controller;

import cn.hutool.core.util.ObjectUtil;
import com.example.common.Result;
import com.example.common.RoleEnum;
import com.example.entity.Account;
import com.example.service.AdminService;
import com.example.service.StaffInformationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
public class WebController {
    @Resource
    private AdminService adminService;
    @Resource
    private StaffInformationService staffInformationService;

    /**
     * 默认请求接口
     */
    @GetMapping("/")
    public Result hello() {
        return Result.success();
    }


/**
 * 登录接口
 */

@PostMapping("/login")// 是一个注解，它将 HTTP POST 请求映射到 /login 路径。当你的应用收到一个发送到 /login 的 POST 请求时，这个方法会被调用
public Result login(@RequestBody Account account) {
    // 是一个公开的方法，名为 login，它接受一个 Admin 类型的参数 admin，并返回一个 Result 类型的对象

    Account dbAccount;
    if(RoleEnum.ADMIN.name().equals(account.getRole())){//管理员
        dbAccount = adminService.login(account);
    }else if(RoleEnum.STAFF.name().equals(account.getRole())){//学生登录
        dbAccount = staffInformationService.login(account);
    }else{
        return Result.error("身份错误");
    }

    return Result.success(dbAccount);
}


@PostMapping("/register")// 是一个注解，它将 HTTP POST 请求映射到 /login 路径。当你的应用收到一个发送到 /login 的 POST 请求时，这个方法会被调用
public Result register(@RequestBody Account account) {
    if(ObjectUtil.isEmpty(account.getUsername())||ObjectUtil.isEmpty(account.getPassword())){
        return Result.error("请输入账号和密码");
    }
    // 是一个公开的方法，名为 login，它接受一个 Admin 类型的参数 admin，并返回一个 Result 类型的对象
    staffInformationService.register(account);
    return Result.success();
}

}
//@RequestBody Admin admin 是一个注解，它告诉 Spring Boot 框架将 HTTP 请求的 body 部分转换为 Admin 类型的对象。这通常用于处理发送 JSON 或 XML 数据的请求。