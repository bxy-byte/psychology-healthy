package com.jeesite.modules.subject.entity;
import java.io.File;
import java.util.Date;
/**
 * @program: PsychologyHealthy
 * @description: 读取嵌入式图片实体类
 * @author: ztf
 * @create: 2024-04-19 09:25
 **/

public class ExcelDataEntry {

    private Integer row;
    private Integer col;
    private Object data;
    private String dataType;

    public Integer getRow() {
        return row;
    }

    public void setRow(Integer row) {
        this.row = row;
    }

    public Integer getCol() {
        return col;
    }

    public void setCol(Integer col) {
        this.col = col;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
        if (data instanceof String) {
            setDataType("String");
        } else if (data instanceof Double) {
            setDataType("Double");
        } else if (data instanceof Integer) {
            setDataType("Integer");
        } else if (data instanceof File) {
            setDataType("File");
        } else if (data instanceof Date) {
            setDataType("Date");
        } else if (data instanceof Boolean) {
            setDataType("Boolean");
        } else {
            setDataType("String");
        }
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    @Override
    public String toString() {
        return "ExcelDataEntry{" +
                "row=" + row +
                ", col=" + col +
                ", data=" + data +
                ", dataType='" + dataType + '\'' +
                '}';
    }
}

