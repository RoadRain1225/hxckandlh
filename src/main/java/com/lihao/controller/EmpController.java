package com.lihao.controller;

import com.lihao.annotation.Log;
import com.lihao.pojo.*;
import com.lihao.service.EmpService;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;



    //员工管理查询
    @GetMapping
    public Result list(EmpQueryParam  param){  //参数一致就不用加注解了

        System.out.println(param.toString());


        PageResult<Emp> list1 = empService.list(param);


        return Result.success(list1);
    }


    /**
     * 保存员工的基本信息
     *
     */
   @Log
    @PostMapping
    public Result save(@RequestBody Emp emp){
        System.out.println(emp);
        //插入员工基本信息
        //批量保存员工的工作经历
        empService.save(emp);


        return Result.success();
    }


    /**
     * 批量删除员工信息
     *
     */
    @Log
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){

        empService.delete(ids);


        return Result.success();
    }

    /**
     * 根据ID查询回显这个员工基本信息封装到emp对象中
     */
    @GetMapping("/{id}")
    public Result get(@PathVariable Integer id){
        //查询回显出这个员工的基本信息
          Emp emp = empService.selectById(id);

        return  Result.success(emp);
    }

/**
 * 修改员工信息
 */
@Log
@PutMapping
    public Result update(@RequestBody Emp emp){

    empService.uptade(emp);

        return Result.success();
    }

    /**
     * 班级管理班主任查询所有员工信息
     */
    @GetMapping("/list")
    public Result list(){

        List<Emp> list = empService.selectFinall();

        return Result.success(list);
    }


    }


