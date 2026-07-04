package model;


import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Point<T> {
    /**
     * 原始数据取出的x属性
     */
    private double x;

    /**
     * 原始数据取出的y属性
     */
    private double y;

    /**
     * 原始数据
     */
    private T data;
}
