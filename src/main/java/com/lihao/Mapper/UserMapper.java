package com.lihao.Mapper;

import com.lihao.pojo.Dept;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Mapper
@Component
public interface UserMapper {  //MyBatis 会通过 动态代理 技术为它自动生成实现类（无需我们手动编写）
    /**
     * 查询全部
     */
   // @Select("select * from user")
     List<Dept> findAll();



     @Insert("insert into homework02.dept ( name, create_time, update_time) values " +
             "( #{name}, #{createTime}, #{updateTime})")
    void insert(Dept dept);


    @Delete("delete from homework02.dept where id = #{id}")
    void delete(Integer deptId);


    //更据ID查询信息
    @Select("select * from homework02.dept where id =#{id}")
    Dept getById(Integer id);

    //更据返回体修改部门名
    @Update("update homework02.dept set name = #{name}, update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);   //什么要更新的数据就从返回体中获得，而返回体就封装在dept对象中

}
