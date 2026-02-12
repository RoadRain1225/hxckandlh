package com.lihao.Mapper;


import com.lihao.pojo.*;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Mapper
@Component
public interface EmpMapper {

    @Select("select count(*) from emp order by update_time desc ")
    Long count();

    @Select("select e.*, d.name deptName from emp as e left join dept as d on e.dept_id = d.id order by e.entry_date desc limit #{start}, #{pageSize}")
    //List<Emp> finAll(@Param("start") Integer start ,@Param("pageSize") Integer pageSize); //阿里云架构需要标出参数
    List<Emp> finAll( Integer start , Integer pageSize); //阿里云架构需要标出参数


    //@Select("select e.*, d.name deptName from emp as e left join dept as d on e.dept_id = d.id")
    List<Emp> list(EmpQueryParam param);


    /**
     * 插入员工信息
     * @param emp
     */
    //mybatis返回 主键
    @Options(useGeneratedKeys = true, keyProperty = "id")  //这个横重要
    @Insert("insert into emp (image ,username,name,gender,job,entry_date,dept_id,phone,salary,create_time, update_time)" +
            " values (#{image},#{username},#{name},#{gender},#{job},#{entryDate},#{deptId},#{phone},#{salary},#{createTime},#{updateTime})")
    void insert(Emp emp);



    /**
     * 批量插入员工工作经历
     * @param exprList  工作经历集合
     */
    void exprInsert(List<EmpExpr> exprList);

    void deleteById(List<Integer> ids);



    /**
     * 更据ID查询员工基本信息
     * @param id
     * @return
     */

    Emp selectById(Integer id);

    /**
     * 更新员工信息
     * @param emp
     */

    void updateEmp(Emp emp);


    /**
     * 统计各个职位的员工人数
     * @return
     */
    @MapKey("pos")
    List<Map<String, Object>> GetJobData();

    @MapKey("name")

    List<Map> countEmpGenderData();


    @MapKey("name")
    List<Map<String, Object>> countEmpGenderData1();

    @Select("select * from emp ")
    List<Emp> selectFinall();

    /**
     * 根据用户名和密码查询员工信息
     *
     */
    @Select("select * from emp where username = #{username} and password = #{password}")
    LoginInfo selectByUsernameAndPassword(Emp emp);

    /**
     * 查询操作日志
     * @return
     */
    @Select("select * from operate_log order by operate_time ")
    List<OperateLog> logList();
}
