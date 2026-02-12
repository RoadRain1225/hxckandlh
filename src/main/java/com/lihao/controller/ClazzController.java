package com.lihao.controller;


import com.lihao.pojo.Clazz;
import com.lihao.pojo.ClazzQueryParam;
import com.lihao.pojo.PageResult;
import com.lihao.pojo.Result;
import com.lihao.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("/clazzs")
@RestController
public class ClazzController {
    @Autowired
    private ClazzService clazzService;




    /**
     * 该接口用于班级列表数据的条件分页查询
     * @return
     */
    @GetMapping
    public Result list(ClazzQueryParam  param){

        System.out.println(param.toString());
        //查询到的数据用分页工具管理
        PageResult<Clazz> list1 = clazzService.list(param);
        System.out.println(list1.toString());
        System.out.println("测试一下Git有没有生效");

        //需要返回的是一个Clazz分页结果集
    return Result.success(list1);
    }

    /**
     * 该接口用于添加班级信息
     * @return
     */

    @PostMapping
    public Result addInfo(@RequestBody Clazz clazz){
        clazzService.addInfo(clazz);

        return Result.success();
    }

    /**
     * 该接口用于根据主键ID查询班级的信息
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        Clazz clazz = clazzService.selectById(id);
        return Result.success(clazz);
    }

    /**
     * 根据ID修改班级信息
     */
    @PutMapping
    public Result updateClazz(@RequestBody Clazz clazz) {

        clazzService.uptade(clazz);

        return Result.success();

    }

    /**
     * 根据ID删除班级信息
     */

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        clazzService.deleteById(id);
        return Result.success();
    }



}
