# 数学工具 (MathUtil)

## 功能描述

`MathUtil` 是一个功能丰富的数学工具类，提供了各种数学相关的操作，如最大公约数、最小公倍数、阶乘、斐波那契数列、质数检查等。

## 核心功能

- **数论操作**：最大公约数、最小公倍数、质数检查
- **数列计算**：阶乘、斐波那契数列
- **数值计算**：平方根、幂、绝对值、限制范围
- **数组计算**：平均值、总和

## 方法说明

### 数论方法

#### `gcd(int a, int b)`
- **功能**：计算两个数的最大公约数
- **参数**：
  - `a`：第一个数
  - `b`：第二个数
- **返回值**：最大公约数

#### `lcm(int a, int b)`
- **功能**：计算两个数的最小公倍数
- **参数**：
  - `a`：第一个数
  - `b`：第二个数
- **返回值**：最小公倍数

#### `isPrime(int n)`
- **功能**：检查一个数是否为质数
- **参数**：`n`：要检查的数
- **返回值**：是否为质数

### 数列方法

#### `factorial(int n)`
- **功能**：计算阶乘
- **参数**：`n`：非负整数
- **返回值**：n的阶乘

#### `fibonacci(int n)`
- **功能**：计算斐波那契数列的第n项
- **参数**：`n`：项数（从0开始）
- **返回值**：斐波那契数列的第n项

### 数值方法

#### `sqrt(double x)`
- **功能**：计算平方根（使用牛顿迭代法）
- **参数**：`x`：非负数
- **返回值**：x的平方根

#### `power(double base, int exponent)`
- **功能**：计算幂（使用快速幂算法）
- **参数**：
  - `base`：底数
  - `exponent`：指数
- **返回值**：base的exponent次幂

#### `abs(int x)`
- **功能**：计算绝对值
- **参数**：`x`：数值
- **返回值**：x的绝对值

#### `abs(long x)`
- **功能**：计算绝对值
- **参数**：`x`：数值
- **返回值**：x的绝对值

#### `abs(double x)`
- **功能**：计算绝对值
- **参数**：`x`：数值
- **返回值**：x的绝对值

#### `clamp(int value, int min, int max)`
- **功能**：限制数值在指定范围内
- **参数**：
  - `value`：要限制的数值
  - `min`：最小值
  - `max`：最大值
- **返回值**：限制后的数值

#### `clamp(double value, double min, double max)`
- **功能**：限制数值在指定范围内
- **参数**：
  - `value`：要限制的数值
  - `min`：最小值
  - `max`：最大值
- **返回值**：限制后的数值

### 数组方法

#### `average(double[] array)`
- **功能**：计算数组的平均值
- **参数**：`array`：数值数组
- **返回值**：平均值

#### `sum(double[] array)`
- **功能**：计算数组的总和
- **参数**：`array`：数值数组
- **返回值**：总和

## 使用示例

```java
import MathUtil;

public class MathUtilDemo {
    public static void main(String[] args) {
        // 测试最大公约数
        System.out.println("gcd(12, 18): " + MathUtil.gcd(12, 18));
        
        // 测试最小公倍数
        System.out.println("lcm(12, 18): " + MathUtil.lcm(12, 18));
        
        // 测试阶乘
        System.out.println("factorial(5): " + MathUtil.factorial(5));
        
        // 测试斐波那契数列
        System.out.println("fibonacci(10): " + MathUtil.fibonacci(10));
        
        // 测试质数检查
        System.out.println("isPrime(17): " + MathUtil.isPrime(17));
        System.out.println("isPrime(18): " + MathUtil.isPrime(18));
        
        // 测试平方根
        System.out.println("sqrt(16): " + MathUtil.sqrt(16));
        
        // 测试幂
        System.out.println("power(2, 10): " + MathUtil.power(2, 10));
        
        // 测试绝对值
        System.out.println("abs(-5): " + MathUtil.abs(-5));
        
        // 测试限制范围
        System.out.println("clamp(15, 0, 10): " + MathUtil.clamp(15, 0, 10));
        
        // 测试平均值
        double[] array = {1, 2, 3, 4, 5};
        System.out.println("average(array): " + MathUtil.average(array));
        
        // 测试总和
        System.out.println("sum(array): " + MathUtil.sum(array));
    }
}
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- 阶乘方法对于较大的n可能会导致溢出
- 斐波那契数列方法对于较大的n可能会导致溢出
- 平方根方法要求参数为非负数

## 技术实现

- 使用欧几里得算法计算最大公约数
- 使用快速幂算法计算幂
- 使用牛顿迭代法计算平方根
- 提供了丰富的重载方法，方便不同场景的使用
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要进行数论计算的场景
- 需要计算阶乘、斐波那契数列的场景
- 需要进行数值计算的场景
- 需要计算数组平均值、总和的场景
- 任何需要数学计算的场景