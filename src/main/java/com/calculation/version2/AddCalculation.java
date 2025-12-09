package com.calculation.version2;

// 加法算式子类（继承抽象父类）
public class AddCalculation extends AbstractCalculation {

    // 调用父类构造方法
    public AddCalculation(int num1, int num2) {
        super(num1, num2);
    }

    // 实现抽象方法：加法逻辑
    @Override
    public void calculate() {
        this.result = this.num1 + this.num2;
    }

    // 重写toString：便于显示（如“3 + 5”）
    @Override
    public String toString() {
        return num1 + " + " + num2;
    }
}