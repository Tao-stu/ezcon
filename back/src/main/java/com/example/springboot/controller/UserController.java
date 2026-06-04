package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.entity.User;
import com.example.springboot.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private IUserService userService;

    @GetMapping("/selectAll")
    public Result selectAll() {
        return Result.success(userService.selectAll());
    }

    @GetMapping("/selectById")
    public Result selectById(@RequestParam Integer id) {
        return Result.success(userService.selectById(id));
    }

    @PostMapping
    public Result insert(@RequestBody User user) {
        if (null == user.getId()) {
            userService.insert(user);
        } else {
            userService.update(user);
        }
        return Result.success();
    }

    @DeleteMapping("/delete")
    public Result delete(@RequestParam Integer id) {
        userService.delete(id);
        return Result.success();
    }

    @GetMapping("/selectSearch")
    public Result selectSearch(@RequestParam String userName) {
        return Result.success(userService.selectSearch(userName));
    }

    @GetMapping("/selectPage")
    public Result selectByPage(@RequestParam Integer pageNum,
                               @RequestParam Integer pageSize,
                               @RequestParam String userName) {
        return Result.success(userService.selectPage(pageNum, pageSize, userName));
    }

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        return Result.success(userService.login(user));
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        userService.insert(user);
        return Result.success();
    }

    @PostMapping("/password")
    public Result password(@RequestBody User user) {
        userService.password(user);
        return Result.success();
    }
}