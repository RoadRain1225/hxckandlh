package com.lihao.controller;



import com.lihao.pojo.Result;
import com.lihao.pojo.Dept;
import com.lihao.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 查询用户列表
     */
    @GetMapping("/depts")
    public  Result list(){
        List<Dept> usersList = userService.findAll();
        Result result = Result.success(usersList);
        return result;
    }


    /**
     * 删除部门
     * @param deptId  删除部门的ID
     * @return Result.success()
     */

    @DeleteMapping("/depts")
    public Result delete(@RequestParam(value = "id") Integer deptId){    //如果参数的名字与返回的JSON字段名一致就不用加("id")

        System.out.println("删除部门的ID为："+deptId);
        userService.delete(deptId);

        return Result.success();
    }


    /**
     * 新增部门
     * @return
     */
    @PostMapping("/depts")
    public Result insert(@RequestBody Dept dept){
        System.out.println("添加的部门wei："+dept.getName());
        //要把添加的部门信息存入
        userService.insert(dept);

        return Result.success();

    }


    /**
     * 查询回显数据
     * @param id 要查询的ID值
     * @return   返回要修改的部门信息
     */
    @GetMapping("/depts/{id}")
    public Result getById(@PathVariable("id") Integer id){  //查询回显查的是路径值，删除部门，依靠的是参数值
        System.out.println("要更改的部门ID为："+ id);
       Dept dept = userService.getById(id);
        return Result.success(dept);
    }


    /**
     * 更改部门信息
     */

    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept ){
         userService.update(dept);

        return Result.success();
    }








}
