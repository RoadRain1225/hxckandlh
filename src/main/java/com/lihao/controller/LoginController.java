package com.lihao.controller;

import com.lihao.pojo.Emp;
import com.lihao.pojo.LoginInfo;
import com.lihao.pojo.Result;
import com.lihao.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class LoginController {

    /**
     * 根据员工的username与password登入
     */

    @Autowired
    private EmpService empService;


    @PostMapping
    public Result login(@RequestBody Emp emp) {
        //根据员工的username与password查询是否存在
           LoginInfo loginInfo =  empService.selectByUsernameAndPassword(emp);
           if (loginInfo == null) {

               return Result.error("用户名或密码错误");
           }
        return Result.success(loginInfo);
    }

}
