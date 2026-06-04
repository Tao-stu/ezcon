package com.example.springboot.common;

public class Result {

    public static final String SUCCESS = "200";
    public static final String ERROR = "500";

    private String code;
    private String msg;
    private Object data;

    public Result() {}

    public Result(String code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public static Result success() {
        return new Result(SUCCESS, "请求成功", null);
    }

    public static Result success(Object data) {
        return new Result(SUCCESS, "请求成功", data);
    }

    public static Result error() {
        return new Result(ERROR, "请求失败", null);
    }

    public static Result error(String msg) {
        return new Result(ERROR, msg, null);
    }

    public static Result error(String code, String msg) {
        return new Result(code, msg, null);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}