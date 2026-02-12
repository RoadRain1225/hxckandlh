package com.lihao.service;

import com.lihao.pojo.Clazz;
import com.lihao.pojo.ClazzQueryParam;
import com.lihao.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    /**
     * 查询所有班级的基本信息
     * @return
     */
    List<Clazz> finAll();

    /**
     * 分页查询班级信息
     * @param param 查询参数
     * @return 分页结果集
     */
    PageResult<Clazz> list(ClazzQueryParam param);


    /**
 * 添加班级信息
 * @param clazz
 */
    void addInfo(Clazz clazz);

    /**
     * 根据ID查询班级信息
     * @param id
     * @return
     */
    Clazz selectById(Integer id);

/**
 * 根据ID修改班级信息
 * @param clazz
 */
    void uptade(Clazz clazz);

    /**
     * 根据ID删除班级信息
     */
    void deleteById(Integer id);
}
