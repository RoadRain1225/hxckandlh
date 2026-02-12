package com.lihao.pojo;

import java.time.LocalDateTime;

public class OperateLog {
    private Integer id; //ID
    private Integer operateEmpId; //操作人ID
    private LocalDateTime operateTime; //操作时间
    private String className; //操作类名
    private String methodName; //操作方法名
    private String methodParams; //操作方法参数
    private String returnValue; //操作方法返回值
    private Long costTime; //操作耗时
    private String operateEmpName;  //操作人姓名

    private Integer page = 1;  // 当前页
    private Integer pageSize = 15;  // 每页显示的记录数


    public OperateLog() {
    }

    public OperateLog(Integer id, Integer operateEmpId, LocalDateTime operateTime, String className, String methodName, String methodParams, String returnValue, Long costTime, String operateEmpName, Integer page, Integer pageSize) {
        this.id = id;
        this.operateEmpId = operateEmpId;
        this.operateTime = operateTime;
        this.className = className;
        this.methodName = methodName;
        this.methodParams = methodParams;
        this.returnValue = returnValue;
        this.costTime = costTime;
        this.operateEmpName = operateEmpName;
        this.page = page;
        this.pageSize = pageSize;
    }

    /**
     * 获取
     * @return id
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取
     * @return operateEmpId
     */
    public Integer getOperateEmpId() {
        return operateEmpId;
    }

    /**
     * 设置
     * @param operateEmpId
     */
    public void setOperateEmpId(Integer operateEmpId) {
        this.operateEmpId = operateEmpId;
    }

    /**
     * 获取
     * @return operateTime
     */
    public LocalDateTime getOperateTime() {
        return operateTime;
    }

    /**
     * 设置
     * @param operateTime
     */
    public void setOperateTime(LocalDateTime operateTime) {
        this.operateTime = operateTime;
    }

    /**
     * 获取
     * @return className
     */
    public String getClassName() {
        return className;
    }

    /**
     * 设置
     * @param className
     */
    public void setClassName(String className) {
        this.className = className;
    }

    /**
     * 获取
     * @return methodName
     */
    public String getMethodName() {
        return methodName;
    }

    /**
     * 设置
     * @param methodName
     */
    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    /**
     * 获取
     * @return methodParams
     */
    public String getMethodParams() {
        return methodParams;
    }

    /**
     * 设置
     * @param methodParams
     */
    public void setMethodParams(String methodParams) {
        this.methodParams = methodParams;
    }

    /**
     * 获取
     * @return returnValue
     */
    public String getReturnValue() {
        return returnValue;
    }

    /**
     * 设置
     * @param returnValue
     */
    public void setReturnValue(String returnValue) {
        this.returnValue = returnValue;
    }

    /**
     * 获取
     * @return costTime
     */
    public Long getCostTime() {
        return costTime;
    }

    /**
     * 设置
     * @param costTime
     */
    public void setCostTime(Long costTime) {
        this.costTime = costTime;
    }

    /**
     * 获取
     * @return operateEmpName
     */
    public String getOperateEmpName() {
        return operateEmpName;
    }

    /**
     * 设置
     * @param operateEmpName
     */
    public void setOperateEmpName(String operateEmpName) {
        this.operateEmpName = operateEmpName;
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

    public String toString() {
        return "OperateLog{id = " + id + ", operateEmpId = " + operateEmpId + ", operateTime = " + operateTime + ", className = " + className + ", methodName = " + methodName + ", methodParams = " + methodParams + ", returnValue = " + returnValue + ", costTime = " + costTime + ", operateEmpName = " + operateEmpName + ", page = " + page + ", pageSize = " + pageSize + "}";
    }
}