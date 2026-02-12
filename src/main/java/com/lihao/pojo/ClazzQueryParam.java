package com.lihao.pojo;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 用来存储前端参数，防止代码过于臃肿
 */
public class ClazzQueryParam {

    private Integer page = 1; //页码
    private Integer pageSize = 10; //每页展示记录数
    private String name; //班级名称
    @DateTimeFormat(pattern = "yyyy/MM/dd")
    private LocalDate begin; //班级开始时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end; //班级结束时间


    public ClazzQueryParam() {
    }

    public ClazzQueryParam(Integer page, Integer pageSize, String name, LocalDate begin, LocalDate end) {
        this.page = page;
        this.pageSize = pageSize;
        this.name = name;
        this.begin = begin;
        this.end = end;
    }

    /**
     * 获取
     * @return page
     */
    public Integer getPage() {
        return page;
    }

    /**
     * 设置
     * @param page
     */
    public void setPage(Integer page) {
        this.page = page;
    }

    /**
     * 获取
     * @return pageSize
     */
    public Integer getPageSize() {
        return pageSize;
    }

    /**
     * 设置
     * @param pageSize
     */
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return begin
     */
    public LocalDate getBegin() {
        return begin;
    }

    /**
     * 设置
     * @param begin
     */
    public void setBegin(LocalDate begin) {
        this.begin = begin;
    }

    /**
     * 获取
     * @return end
     */
    public LocalDate getEnd() {
        return end;
    }

    /**
     * 设置
     * @param end
     */
    public void setEnd(LocalDate end) {
        this.end = end;
    }

    public String toString() {
        return "ClazzQueryParam{page = " + page + ", pageSize = " + pageSize + ", name = " + name + ", begin = " + begin + ", end = " + end + "}";
    }
}
