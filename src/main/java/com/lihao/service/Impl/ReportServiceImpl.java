package com.lihao.service.Impl;

import com.lihao.Mapper.EmpMapper;
import com.lihao.Mapper.StudentMapper;
import com.lihao.pojo.ClazzOption;
import com.lihao.pojo.JobOption;
import com.lihao.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private StudentMapper studentMapper;


    @Override
    public JobOption<Object> jobData() {
        //把查询到的数据封装到一个对象里、
        //1.方法一:创建一个对象，存放职业与人数两个属性，然后idea会把查询到的每一行数据封装到这个对象，然后我再把这个对象放到一个集合里
        //因为前端要返回的是需要把职业与对象分别放到一个集合里，这个这反而变麻烦，而且为了这个操作而单独创建对象不实用

        //2.方法二:把一行数据放到一个map集合中，再每一个map集合放到一个List集合中，再进行操作

        //获取数据
             List< Map<String,Object> >  jobDataList = empMapper.GetJobData();

             //进行操作
        List<Object> jobList = jobDataList.stream().map(jobMap -> jobMap.get("pos")).toList();
        List<Object> dataList = jobDataList.stream().map(jobMap -> jobMap.get("total")).toList();


        return new JobOption<Object>(jobList,dataList);
    }

    @Override
    public List<Map> getEmpGenderData() {
        return empMapper.countEmpGenderData();

    }

    @Override
    public List<Map<String,Object>> getEmpGenderData1() {
        List< Map<String,Object> >  EmpGenderData1 = empMapper.countEmpGenderData1();
        return EmpGenderData1;
    }

    @Override
    public ClazzOption getClazzData() {

         List< Map<String,Object> >  list  = studentMapper.getStudentByClazzId();

         List<String> clazzList = list.stream().map(clazzMap -> clazzMap.get("clazzList").toString()).toList();
         List<Integer> dataList = list.stream().map(clazzMap -> Integer.parseInt(clazzMap.get("dataList").toString())).toList();

        return new ClazzOption(clazzList,dataList) ;
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {

        List<Map<String, Object>>  list  = studentMapper.getStudentDegreeData();

        return list;
    }
}
