package com.lihao.service;

import com.lihao.pojo.*;

import java.util.List;

public interface EmpService {

    /**
     * 查询员工
     * @param page 第几页
     * @param pageSize  查几条
     * @return
     */
    PageResult<Emp> finAll(Integer page , Integer pageSize);

    /**
     * PageHelpery 分页工具实现分页查询
     * @return
     */
    PageResult<Emp> list(EmpQueryParam param);


    /**
     * 插入员工基本信息
     * @param emp 请求体
     */
    void save(Emp emp);

    /**
     * 批量删除员工信息
     *
     */
    void delete(List<Integer> ids);

    /**
     * 根据ID查询回显这个员工基本信息封装到emp对象中
     */
    Emp selectById(Integer id);

    /**
     * 修改员工数据
     */
    void uptade(Emp emp);

    /**
     * 查询所有员工信息
     */
    List<Emp> selectFinall();

    /**
     * 根据用户名与密码查询员工信息
     */
    LoginInfo selectByUsernameAndPassword(Emp emp);


    List<OperateLog> logList(OperateLog param);

}
