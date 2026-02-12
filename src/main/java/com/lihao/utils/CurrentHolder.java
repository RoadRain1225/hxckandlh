package com.lihao.utils;

public class CurrentHolder {


    //创建ThreadLocal 线程本地变量
    private static final ThreadLocal<Integer> CURRENT_LOCAL = new ThreadLocal<>();
    private static final ThreadLocal<String> CURRENT_LOCAL1 = new ThreadLocal<>();

    //存入当前用户ID
    public static void setCurrentId(Integer employeeId) {CURRENT_LOCAL.set(employeeId);}

    //存入当前用户名
    public static void setCurrentId(String username) {CURRENT_LOCAL1.set(username);}

    //获取当前用户ID
    public static Integer getCurrentId() {
        return CURRENT_LOCAL.get();
    }

    //获取当前用户名
    public static String getCurrentUsername() {return CURRENT_LOCAL1.get();}

    //删除ID
    public static void remove() {
        CURRENT_LOCAL.remove();
    }
    public static void remove1() {CURRENT_LOCAL1.remove();}
}
