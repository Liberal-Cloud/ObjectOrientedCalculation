package com.calculation.version2;

// 习题集系统类（版本2.0：提供Main入口，生成指定数量习题）
public class ExerciseSystem {
    public static void main(String[] args) {
        // 1. 生成50道加法习题
        ExerciseV2 addExercises = new ExerciseV2("add", 50);
        addExercises.generateExercises();
        addExercises.showFormattedExercises();

        // 2. 生成50道减法习题
        ExerciseV2 subtractExercises = new ExerciseV2("subtract", 50);
        subtractExercises.generateExercises();
        subtractExercises.showFormattedExercises();

        // 3. 生成50道加减法混合习题
        ExerciseV2 mixExercises = new ExerciseV2("mix", 50);
        mixExercises.generateExercises();
        mixExercises.showFormattedExercises();

        System.out.println("所有习题生成完成！");
    }
}