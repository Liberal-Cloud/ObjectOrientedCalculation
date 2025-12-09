package com.calculation.version2;

// 减法算式子类（继承抽象父类）
public class SubtractCalculation extends AbstractCalculation {

    // 调用父类构造方法
    public SubtractCalculation(int num1, int num2) {
        super(num1, num2);
        // 确保减法结果非负（适合小学习题场景）
        if (num1 < num2) {
            int temp = num1;
            num1 = num2;
            num2 = temp;
            this.num1 = num1;
            this.num2 = num2;
        }
    }

    // 实现抽象方法：减法逻辑
    @Override
    public void calculate() {
        this.result = this.num1 - this.num2;
    }

    // 重写toString：便于显示（如“8 - 2”）
    @Override
    public String toString() {
        return num1 + " - " + num2;
    }
}