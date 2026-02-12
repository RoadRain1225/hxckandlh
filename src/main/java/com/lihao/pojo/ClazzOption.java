package com.lihao.pojo;

import java.util.List;

public class ClazzOption {
    private List<String> clazzList;
    private List<Integer> dataList;


    public ClazzOption() {
    }

    public ClazzOption(List<String> clazzList, List<Integer> dataList) {
        this.clazzList = clazzList;
        this.dataList = dataList;
    }

    /**
     * 获取
     * @return clazzList
     */
    public List<String> getClazzList() {
        return clazzList;
    }

    /**
     * 设置
     * @param clazzList
     */
    public void setClazzList(List<String> clazzList) {
        this.clazzList = clazzList;
    }

    /**
     * 获取
     * @return dataList
     */
    public List<Integer> getDataList() {
        return dataList;
    }

    /**
     * 设置
     * @param dataList
     */
    public void setDataList(List<Integer> dataList) {
        this.dataList = dataList;
    }

    public String toString() {
        return "ClazzOption{clazzList = " + clazzList + ", dataList = " + dataList + "}";
    }
}
