package com.calculation.version1;

import org.junit.Test;
import static org.junit.Assert.*;

// 习题类单元测试（版本1.0）
public class ExerciseTest {

    // 测试习题生成数量是否正确
    @Test
    public void testGenerateExercises_Count() {
        int testCount = 10; // 测试生成10道题
        Exercise exercise = new Exercise(testCount);
        exercise.generateExercises();
        assertEquals("习题数量生成错误", testCount, exercise.getCalculations().length);
    }

    // 测试习题计算结果是否正确
    @Test
    public void testGenerateExercises_Result() {
        Exercise exercise = new Exercise(5);
        exercise.generateExercises();
        Calculation[] calcs = exercise.getCalculations();

        for (Calculation calc : calcs) {
            // 验证结果是否等于操作数1+操作数2
            int expected = calc.getNum1() + calc.getNum2();
            assertEquals("习题计算结果错误", expected, calc.getResult());
        }
    }
}