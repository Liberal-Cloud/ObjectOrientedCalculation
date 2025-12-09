package com.calculation.version1;

// 算式类（版本1.0：基础结构）
public class Calculation {
    // 成员变量（私有化，封装）
    private int num1;
    private int num2;
    private int result;

    // 构造方法：初始化操作数
    public Calculation(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    // 计算方法（版本1.0：暂支持加法逻辑，后续版本扩展）
    public void calculate() {
        this.result = this.num1 + this.num2;
    }

    // get/set方法（访问私有成员变量）
    public int getNum1() {
        return num1;
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public int getNum2() {
        return num2;
    }

    public void setNum2(int num2) {
        this.num2 = num2;
    }

    public int getResult() {
        return result;
    }

    public void setResult(int result) {
        this.result = result;
    }
}