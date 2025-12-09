package com.calculation.version2;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

// 算式类单元测试（版本2.0：覆盖父类与子类）
public class CalculationTestV2 {

    // 测试加法子类
    @Test
    public void testAddCalculation() {
        AbstractCalculation addCalc = new AddCalculation(7, 4);
        addCalc.calculate();
        assertEquals("加法计算错误", 11, addCalc.getResult());

        addCalc.setNum1(-3);
        addCalc.setNum2(5);
        addCalc.calculate();
        assertEquals("负数加法错误", 2, addCalc.getResult());
    }

    // 测试减法子类（含结果非负逻辑）
    @Test
    public void testSubtractCalculation() {
        // 测试num1 > num2场景
        AbstractCalculation subCalc1 = new SubtractCalculation(9, 3);
        subCalc1.calculate();
        assertEquals("减法计算错误（num1>num2）", 6, subCalc1.getResult());

        // 测试num1 < num2场景（应自动交换）
        AbstractCalculation subCalc2 = new SubtractCalculation(2, 8);
        subCalc2.calculate();
        assertEquals("减法交换逻辑错误（num1<num2）", 6, subCalc2.getResult());
        assertEquals("减法操作数交换错误", 8, subCalc2.getNum1());
        assertEquals("减法操作数交换错误", 2, subCalc2.getNum2());

        // 测试num1 = num2场景
        AbstractCalculation subCalc3 = new SubtractCalculation(5, 5);
        subCalc3.calculate();
        assertEquals("减法计算错误（num1=num2）", 0, subCalc3.getResult());
    }
}