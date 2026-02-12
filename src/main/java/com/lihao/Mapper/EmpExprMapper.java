package com.lihao.Mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {


    void deleteByEmpId(List<Integer> empIds);
}
