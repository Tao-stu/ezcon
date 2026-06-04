package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

public interface UserMapper extends BaseMapper<User> {

    void add(User user);

    void deleteById(Integer id);

    void update(User user);

    User selectById(Integer id);

    List<User> selectAll();

    void batchInsert(List<User> list);
}