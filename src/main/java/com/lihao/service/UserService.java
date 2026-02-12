package com.lihao.service;

import com.lihao.pojo.Dept;

import java.util.List;

public interface UserService {
    /**
     * 查询所有用户
     */
    public List<Dept> findAll();

    void insert(Dept dept);

    void delete(Integer deptId);


    /**
     * 查询回显数据
     * @param id 要查询的ID值
     * @return   返回要修改的部门信息
     */
    Dept getById(Integer id);

    void update(Dept dept);
}

