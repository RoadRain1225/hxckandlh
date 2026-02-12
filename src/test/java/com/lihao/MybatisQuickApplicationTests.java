package com.lihao;

import com.lihao.Mapper.UserMapper;
import com.lihao.pojo.Dept;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class MybatisQuickApplicationTests {



    @Autowired
    private UserMapper userMapper;

    @Test
    public void testFindAll(){
        List<Dept> userList = userMapper.findAll();
        userList.forEach(System.out::println);

        System.out.println(userList);
    }

}
