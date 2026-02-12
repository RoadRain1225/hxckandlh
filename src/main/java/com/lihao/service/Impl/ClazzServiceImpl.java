package com.lihao.service.Impl;


import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.lihao.Mapper.ClazzMapper;
import com.lihao.Mapper.StudentMapper;
import com.lihao.controller.ClazzStudentException;
import com.lihao.pojo.Clazz;
import com.lihao.pojo.ClazzQueryParam;
import com.lihao.pojo.PageResult;
import com.lihao.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;

    @Autowired
    private StudentMapper studentMapper;


    @Override
    public List<Clazz> finAll() {
        List<Clazz> list = clazzMapper.finAll();

        return list;
    }

    @Override
    public PageResult<Clazz> list(ClazzQueryParam param) {
        //1. 先开启分页（关键！必须在查询前调用）
        PageHelper.startPage(param.getPage(), param.getPageSize());
        //获取查询到的集合
         List<Clazz> clazzList  =  clazzMapper.list(param);

         //使用分页工具管理查询到的 数据 强制转换为Page<T>
        Page<Clazz> p = (Page<Clazz>) clazzList;


        //封装结果集
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Override
    public void addInfo(Clazz clazz) {
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz selectById(Integer id) {
        Clazz clazz = clazzMapper.selectById(id);
        return clazz;
    }

    @Override
    public void uptade(Clazz clazz) {
        //修改
        clazzMapper.updateById(clazz);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Integer id) {
        //1.需要校验这个ID对应的班级下是否有学生
         int count = studentMapper.countByClazzId(id);
        //1.1 有学生抛出异常
        if(count > 0){
            throw new ClazzStudentException("该班级里还有学生不能删除");
        }else {
            //1.2.没有学生可以删除
            clazzMapper.deleteById(id);
        }
    }
}
