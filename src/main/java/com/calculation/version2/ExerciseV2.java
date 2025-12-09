package com.calculation.version2;

import java.util.Random;

// 习题类（版本2.0：支持加法、减法、混合题型）
public class ExerciseV2 {
    private AbstractCalculation[] exercises; // 存储多道算式（父类引用指向子类对象）
    private int exerciseCount; // 习题总数
    private String type; // 题型："add"（加法）、"subtract"（减法）、"mix"（混合）

    // 构造方法：指定题型和数量
    public ExerciseV2(String type, int exerciseCount) {
        this.type = type;
        this.exerciseCount = exerciseCount;
        this.exercises = new AbstractCalculation[exerciseCount];
    }

    // 生成习题：根据题型生成对应算式
    public void generateExercises() {
        Random random = new Random();
        for (int i = 0; i < exerciseCount; i++) {
            int num1 = random.nextInt(100) + 1; // 1-100随机数
            int num2 = random.nextInt(100) + 1;

            switch (type.toLowerCase()) {
                case "add":
                    // 生成加法算式
                    exercises[i] = new AddCalculation(num1, num2);
                    break;
                case "subtract":
                    // 生成减法算式
                    exercises[i] = new SubtractCalculation(num1, num2);
                    break;
                case "mix":
                    // 生成混合算式（50%加法，50%减法）
                    if (random.nextBoolean()) {
                        exercises[i] = new AddCalculation(num1, num2);
                    } else {
                        exercises[i] = new SubtractCalculation(num1, num2);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("无效题型！支持：add/subtract/mix");
            }
            exercises[i].calculate(); // 执行计算，保存结果
        }
    }

    // 格式化显示习题（含题号、算式、结果）
    public void showFormattedExercises() {
        String title = "";
        switch (type.toLowerCase()) {
            case "add":
                title = "加法习题集";
                break;
            case "subtract":
                title = "减法习题集";
                break;
            case "mix":
                title = "加减法混合习题集";
                break;
        }

        System.out.println("===== " + title + "（共" + exerciseCount + "道）=====");
        for (int i = 0; i < exerciseCount; i++) {
            AbstractCalculation calc = exercises[i];
            System.out.printf("%2d. %s = %d%n",
                    (i + 1), calc.toString(), calc.getResult());
        }
        System.out.println("=====================================\n");
    }

    // get方法（用于测试）
    public AbstractCalculation[] getExercises() {
        return exercises;
    }

    public String getType() {
        return type;
    }

    public int getExerciseCount() {
        return exerciseCount;
    }
}