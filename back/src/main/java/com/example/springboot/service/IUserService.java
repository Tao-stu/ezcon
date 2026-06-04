package com.example.springboot.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.springboot.entity.User;

import java.util.List;

public interface IUserService {
    List<User> selectAll();

    User selectById(Integer id);

    void insert(User user);

    void update(User user);

    void delete(Integer id);

    List<User> selectSearch(String userName);

    IPage<User> selectPage(Integer pageNum, Integer pageSize, String userName);

    User login(User user);

    void password(User user);
}