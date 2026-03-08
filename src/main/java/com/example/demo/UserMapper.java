package com.example.demo;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper  // 这个注解告诉Spring，这是一个MyBatis的接口
public interface UserMapper {

    @Select("SELECT * FROM user WHERE id = #{id}")  // 这里直接写SQL语句
    User findById(Integer id);  // 这个方法会根据上面的SQL查询，返回一个User对象
}