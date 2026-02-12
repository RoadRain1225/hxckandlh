package com.lihao.service;

import com.lihao.pojo.ClazzOption;
import com.lihao.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {

    /**
     * 统计各个职位的员工人数
     */
    JobOption<Object> jobData();

    /**
     * 统计员工性别信息
     * @return
     */
    List<Map> getEmpGenderData();

    List<Map<String,Object>> getEmpGenderData1();

    /**
     * 分组统计班级人数信息
     */
    ClazzOption getClazzData();

    /**
     * 统计班级人数信息
     */
    List<Map<String, Object>> getStudentDegreeData();
}
