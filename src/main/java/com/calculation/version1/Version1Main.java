package com.calculation.version1;

// 版本1.0主类：验证习题生成与显示
public class Version1Main {
    public static void main(String[] args) {
        Exercise exercise = new Exercise(10); // 生成10道加法题
        exercise.generateExercises();
        exercise.showExercises();
    }
}