package com.lihao.controller;


import com.lihao.pojo.ClazzOption;
import com.lihao.pojo.JobOption;
import com.lihao.pojo.Result;
import com.lihao.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RequestMapping("/report")
@RestController
public class ReportData {

    @Autowired
    private ReportService reportService;


    /**
     * 统计各个职位的员工人数
     */
    @GetMapping("/empJobData")
    public Result empJobData(){
       JobOption<Object> jobPeople = reportService.jobData();


        return  Result.success(jobPeople);
    }


    /**
     * 统计员工性别信息
     */

    @GetMapping("/empGenderData")
    public Result empGenderData(){
        List<Map> genderList = reportService.getEmpGenderData();

        return Result.success(genderList);

    }

    @GetMapping("/empGenderData1")
    public Result empGenderData1(){
        List<Map<String,Object>> genderList = reportService.getEmpGenderData1();

        return Result.success(genderList);

    }


    /**
     * 统计班级人数信息
     */
@GetMapping("/studentCountData")
    public Result studentByClazzCountData(){
        ClazzOption StudentClazzCount = reportService.getClazzData();

        return Result.success(StudentClazzCount);

    }

    /**
     * 统计学员的学历信息
     */

    @GetMapping("/studentDegreeData")
    public Result studentDegreeData(){

        List<Map<String,Object>> degreeList = reportService.getStudentDegreeData();


        return Result.success(degreeList);
    }









}
