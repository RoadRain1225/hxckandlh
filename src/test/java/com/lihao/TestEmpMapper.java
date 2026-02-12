package com.lihao;

import com.lihao.Mapper.EmpMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

@SpringBootTest
public class TestEmpMapper {
    @Autowired
    private EmpMapper empMapper;

    @Test
    public void testCountEmpGenderData() {
        List<Map> maps = empMapper.countEmpGenderData();
//看看更新码

        System.out.println(maps);
    }

}
