package com.lihao.Mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

/**
 * 根据班级ID查询班级人数
 * @param ClazzId
 * @return
 */
    int countByClazzId(Integer ClazzId);

    /**
     * 分组查询班级人数
     * @return
     */
    List<Map<String, Object>> getStudentByClazzId();

    /**
     * 查询班级人数
     * @return
     */
    List<Map<String, Object>> getStudentDegreeData();
}
