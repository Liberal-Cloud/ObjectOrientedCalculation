package com.calculation.version1;

import java.util.Random;

// 习题类（版本1.0：生成并显示加法习题）
public class Exercise {
    private Calculation[] calculations; // 存储多道算式
    private int exerciseCount; // 习题总数

    // 构造方法：初始化习题数量，创建算式数组
    public Exercise(int exerciseCount) {
        this.exerciseCount = exerciseCount;
        this.calculations = new Calculation[exerciseCount];
    }

    // 生成习题：随机生成操作数（1-100），创建算式对象
    public void generateExercises() {
        Random random = new Random();
        for (int i = 0; i < exerciseCount; i++) {
            int num1 = random.nextInt(100) + 1; // 1-100的随机数
            int num2 = random.nextInt(100) + 1;
            calculations[i] = new Calculation(num1, num2);
            calculations[i].calculate(); // 执行计算，保存结果
        }
    }

    // 显示习题：格式化输出每道题（如“1. 3 + 5 = 8”）
    public void showExercises() {
        System.out.println("===== 加法习题集（共" + exerciseCount + "道）=====");
        for (int i = 0; i < exerciseCount; i++) {
            Calculation calc = calculations[i];
            System.out.printf("%d. %d + %d = %d%n",
                    (i + 1), calc.getNum1(), calc.getNum2(), calc.getResult());
        }
    }

    // get方法：获取习题数组（用于测试）
    public Calculation[] getCalculations() {
        return calculations;
    }

    public int getExerciseCount() {
        return exerciseCount;
    }
}