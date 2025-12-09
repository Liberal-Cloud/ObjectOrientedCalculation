package com.calculation.version2;

import org.junit.Test;
import static org.junit.Assert.*;

// 习题类单元测试（版本2.0）
public class ExerciseTestV2 {

    // 测试加法题型生成
    @Test
    public void testGenerateAddExercises() {
        ExerciseV2 addEx = new ExerciseV2("add", 5);
        addEx.generateExercises();
        assertEquals("加法习题数量错误", 5, addEx.getExercises().length);

        // 验证所有习题均为AddCalculation类型
        for (AbstractCalculation calc : addEx.getExercises()) {
            assertTrue("加法题型生成错误", calc instanceof AddCalculation);
            int expected = calc.getNum1() + calc.getNum2();
            assertEquals("加法结果错误", expected, calc.getResult());
        }
    }

    // 测试减法题型生成
    @Test
    public void testGenerateSubtractExercises() {
        ExerciseV2 subEx = new ExerciseV2("subtract", 5);
        subEx.generateExercises();
        assertEquals("减法习题数量错误", 5, subEx.getExercises().length);

        // 验证所有习题均为SubtractCalculation类型，且结果非负
        for (AbstractCalculation calc : subEx.getExercises()) {
            assertTrue("减法题型生成错误", calc instanceof SubtractCalculation);
            assertTrue("减法结果应为非负", calc.getResult() >= 0);
        }
    }

    // 测试混合题型生成
    @Test
    public void testGenerateMixExercises() {
        ExerciseV2 mixEx = new ExerciseV2("mix", 10);
        mixEx.generateExercises();
        assertEquals("混合习题数量错误", 10, mixEx.getExercises().length);

        // 验证存在AddCalculation和SubtractCalculation两种类型
        boolean hasAdd = false;
        boolean hasSubtract = false;
        for (AbstractCalculation calc : mixEx.getExercises()) {
            if (calc instanceof AddCalculation) {
                hasAdd = true;
            } else if (calc instanceof SubtractCalculation) {
                hasSubtract = true;
            }
        }
        assertTrue("混合题型应包含加法", hasAdd);
        assertTrue("混合题型应包含减法", hasSubtract);
    }
}