package com.calculation.version2;

// 抽象算式父类（版本2.0）
public abstract class AbstractCalculation {
    protected int num1; // 保护级：子类可访问
    protected int num2;
    protected int result;

    // 构造方法：初始化操作数
    public AbstractCalculation(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    // 抽象计算方法：子类必须实现具体逻辑
    public abstract void calculate();

    // get/set方法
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