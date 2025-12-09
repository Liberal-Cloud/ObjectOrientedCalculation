package com.calculation.version1;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

// 算式类单元测试（版本1.0）
public class CalculationTest {

    // 测试加法计算逻辑
    @Test
    public void testCalculate() {
        // 1. 准备测试数据：创建算式对象（操作数1=3，操作数2=5）
        Calculation calculation = new Calculation(3, 5);
        // 2. 执行计算方法
        calculation.calculate();
        // 3. 断言：验证结果是否为8（3+5=8）
        assertEquals("加法计算错误", 8, calculation.getResult());

        // 补充测试用例：负数+正数
        calculation.setNum1(-2);
        calculation.setNum2(4);
        calculation.calculate();
        assertEquals("负数加法计算错误", 2, calculation.getResult());

        // 补充测试用例：零参与计算
        calculation.setNum1(0);
        calculation.setNum2(9);
        calculation.calculate();
        assertEquals("零参与加法计算错误", 9, calculation.getResult());
    }
}