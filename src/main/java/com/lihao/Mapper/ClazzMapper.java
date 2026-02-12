package com.lihao.Mapper;

import com.lihao.pojo.Clazz;
import com.lihao.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Mapper
public interface ClazzMapper {

    /**
     * 查询所有班级信息
     */
    @Select("select * from clazz order by update_time desc ")
    List<Clazz> finAll();

    /**
     * 分页查询班级信息
     */
    List<Clazz> list(ClazzQueryParam param);

    /**
     * 添加班级信息
     */
    @Insert("insert into clazz(name,room,begin_date,end_date,master_id,subject,update_time,create_time) values(#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},now(),now())")
    void insert(Clazz clazz);

    /**
     * 根据ID查询班级信息
     */
    @Select("select * from clazz where id = #{id}")
    Clazz selectById(Integer id);

    /**
     * 根据ID修改班级信息
     */
    void updateById(Clazz clazz);

    /**
     * 根据ID删除班级信息
     */
    @Delete("delete from clazz where id = #{id}")
    void deleteById(Integer id);
}
