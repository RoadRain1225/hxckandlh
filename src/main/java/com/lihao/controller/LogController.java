package com.lihao.controller;

import com.lihao.annotation.Log;
import com.lihao.pojo.OperateLog;
import com.lihao.pojo.Result;
import com.lihao.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RequestMapping("/log")
@RestController
public class LogController {

    @Autowired  // 注入
    private EmpService empService;


    /**
     * 查询日志信息
     */
    @GetMapping("/page")

    public Result logList(OperateLog param){

        List<OperateLog> list1 = empService.logList(param);


        return Result.success(list1);
    }

}


