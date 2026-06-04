package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.entity.User;
import com.example.springboot.exception.ServiceException;
import com.example.springboot.mapper.UserMapper;
import com.example.springboot.service.IUserService;
import com.example.springboot.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<User> selectAll() {
        return userMapper.selectList(null);
    }

    @Override
    public User selectById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public void insert(User user) {
        if (null == user.getUserName() || "".equals(user.getUserName())) {
            throw new ServiceException("请输入用户名，用户名不能为空");
        }

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        User one = userMapper.selectOne(queryWrapper.eq(User::getUserName, user.getUserName()));
        if (null != one) {
            throw new ServiceException("该用户名已经存在，请勿重复添加");
        }

        if (null == user.getPassword()) {
            user.setPassword("123");
        }

        if (null == user.getRole()) {
            user.setRole("USER");
        }

        userMapper.insert(user);
    }

    @Override
    public void update(User user) {
        userMapper.updateById(user);
    }

    @Override
    public void delete(Integer id) {
        userMapper.deleteById(id);
    }

    @Override
    public List<User> selectSearch(String userName) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(("" != userName && null != userName), User::getUserName, userName);
        return userMapper.selectList(queryWrapper);
    }

    @Override
    public IPage<User> selectPage(Integer pageNum, Integer pageSize, String userName) {
        Page<User> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(("" != userName && null != userName), User::getUserName, userName);
        return userMapper.selectPage(page, queryWrapper);
    }

    @Override
    public User login(User user) {
        if (null == user.getUserName() || "".equals(user.getUserName())) {
            throw new ServiceException("用户名不能为空");
        }

        if (null == user.getPassword() || "".equals(user.getPassword())) {
            throw new ServiceException("密码不能为空");
        }

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUserName, user.getUserName());
        queryWrapper.eq(User::getPassword, user.getPassword());
        User one = userMapper.selectOne(queryWrapper);
        
        if (null == one) {
            throw new ServiceException("用户名或密码输入错误");
        }

        String token = TokenUtils.createToken(one.getId().toString(), one.getPassword());
        one.setToken(token);
        return one;
    }

    @Override
    public void password(User user) {
        if (null == user.getPassword() || "".equals(user.getPassword())) {
            throw new ServiceException("初始密码不能为空");
        }

        if (null == user.getNewPassword() || "".equals(user.getNewPassword())) {
            throw new ServiceException("新密码不能为空");
        }

        if (null == user.getConfirmPassword() || "".equals(user.getConfirmPassword())) {
            throw new ServiceException("确认密码不能为空");
        }

        User one = userMapper.selectById(user.getId());
        if (!one.getPassword().equals(user.getPassword())) {
            throw new ServiceException("原始密码输入有误");
        }

        if (!user.getNewPassword().equals(user.getConfirmPassword())) {
            throw new ServiceException("确认密码输入有误");
        }

        if (one.getPassword().equals(user.getConfirmPassword())) {
            throw new ServiceException("确认密码跟原始密码一致，请重新输入");
        }

        one.setPassword(user.getNewPassword());
        userMapper.updateById(one);
    }
}