package org.example.demo03_tools;

import dev.langchain4j.agent.tool.Tool;

/**
 * 计算器工具类
 * 演示如何创建多个工具供 AI 调用
 */
public class CalculatorTool {

    @Tool("执行加法运算")
    public double add(double a, double b) {
        System.out.println("[Tool] 计算：" + a + " + " + b);
        return a + b;
    }

    @Tool("执行减法运算")
    public double subtract(double a, double b) {
        System.out.println("[Tool] 计算：" + a + " - " + b);
        return a - b;
    }

    @Tool("执行乘法运算")
    public double multiply(double a, double b) {
        System.out.println("[Tool] 计算：" + a + " * " + b);
        return a * b;
    }

    @Tool("执行除法运算")
    public double divide(double a, double b) {
        System.out.println("[Tool] 计算：" + a + " / " + b);
        if (b == 0) {
            return Double.NaN; // 除零错误
        }
        return a / b;
    }
}
