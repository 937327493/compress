package service;

import model.Point;

import java.util.ArrayList;
import java.util.List;

/**
 * 抽稀算法
 */
public class CompressServiceImpl {

    public <T> List<Point<T>> compress(List<Point<T>> points, double epsilon) {
        // 找到最大阈值点，即操作（1）
        double maxH = 0;
        int index = 0;
        int end = points.size();
        for (int i = 1; i < end - 1; i++) {
            double h = high(points.get(i), points.get(0), points.get(end - 1));
            if (h > maxH) {
                maxH = h;
                index = i;
            }
        }

        // 如果存在最大阈值点，就进行递归遍历出所有最大阈值点
        List<Point<T>> result = new ArrayList<>();
        if (maxH > epsilon) {
            List<Point<T>> leftPoints = new ArrayList<>();
            List<Point<T>> rightPoints = new ArrayList<>();
            // 分别提取出左曲线和右曲线的坐标点
            for (int i = 0; i < end; i++) {
                if (i <= index) {
                    leftPoints.add(points.get(i));
                    if (i == index) { rightPoints.add(points.get(i)); }
                } else {
                    rightPoints.add(points.get(i));
                }
            }

            // 分别保存两边遍历的结果
            List<Point<T>> leftResult = compress(leftPoints, epsilon);
            List<Point<T>> rightResult = compress(rightPoints, epsilon);

            // 将两边的结果整合
            rightResult.remove(0);
            leftResult.addAll(rightResult);
            result = leftResult;
        } else {// 如果不存在最大阈值点则返回当前遍历的子曲线的起始点
            result.add(points.get(0));
            result.add(points.get(end - 1));
        }
        return result;
    }


    /**
     * 计算点到直线的距离
     */
    public static double high(Point p, Point s, Point e) {
        double AB = distance(s, e);
        double CB = distance(p, s);
        double CA = distance(p, e);

        double square = helen(CB, CA, AB);

        return 2 * square / AB;
    }

    /**
     * 计算两点之间的距离
     */
    public static double distance(Point p1, Point p2) {
        double x1 = p1.getX();
        double y1 = p1.getY();

        double x2 = p2.getX();
        double y2 = p2.getY();

        return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
    }

    /**
     * 海伦公式，已知三边求三角形面积
     *
     * @return 面积
     */
    public static double helen(double CB, double CA, double AB) {
        double p = (CB + CA + AB) / 2;
        return Math.sqrt(p * (p - CB) * (p - CA) * (p - AB));
    }
}
