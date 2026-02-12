package com.lihao.service.Impl;

import com.lihao.Mapper.UserMapper;
import com.lihao.pojo.Dept;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements com.lihao.service.UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<Dept> findAll() {

        return userMapper.findAll();
    }

    @Override
    public void insert(Dept dept) {
        //要存入相关信息
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        userMapper.insert(dept);

    }

    @Override
    public void delete(Integer deptId) {
        //删除 相关部门
        userMapper.delete(deptId);
    }

    /**
     * //更具ID查询回显相关部门,返回的是单条数据
     *
     */
    @Override
    public Dept getById(Integer id) {

        Dept dept = userMapper.getById(id);
        return dept;
    }

    @Override
    public void update(Dept dept) {
        //更新修改日期
        dept.setUpdateTime(LocalDateTime.now());
         userMapper.update(dept);
    }

}
