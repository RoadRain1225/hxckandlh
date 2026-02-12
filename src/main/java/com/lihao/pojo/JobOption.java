package com.lihao.pojo;

import java.util.List;

public class JobOption<T> {
    private List<T> jobList;
    private List<T> dataList;


    public JobOption() {
    }

    public JobOption(List<T> jobList, List<T> dataList) {
        this.jobList = jobList;
        this.dataList = dataList;
    }

    /**
     * 获取
     * @return jobList
     */
    public List<T> getJobList() {
        return jobList;
    }

    /**
     * 设置
     * @param jobList
     */
    public void setJobList(List<T> jobList) {
        this.jobList = jobList;
    }

    /**
     * 获取
     * @return dataList
     */
    public List<T> getDataList() {
        return dataList;
    }

    /**
     * 设置
     * @param dataList
     */
    public void setDataList(List<T> dataList) {
        this.dataList = dataList;
    }

    public String toString() {
        return "JobOption{jobList = " + jobList + ", dataList = " + dataList + "}";
    }
}