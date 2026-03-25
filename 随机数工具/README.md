# 随机数工具 (RandomUtil)

## 功能描述

`RandomUtil` 是一个功能丰富的随机数工具类，提供了各种随机数生成功能，如随机整数、浮点数、布尔值、字符串、UUID等。

## 核心功能

- **随机数值**：生成随机整数、长整数、浮点数、布尔值
- **随机字符串**：生成指定长度的随机字符串、随机数字字符串
- **随机选择**：从数组中随机选择元素
- **随机UUID**：生成随机UUID

## 方法说明

### 随机数值方法

#### `nextDouble()`
- **功能**：生成[0, 1)之间的随机浮点数
- **参数**：无
- **返回值**：[0, 1)之间的随机浮点数

#### `nextInt(int bound)`
- **功能**：生成[0, bound)之间的随机整数
- **参数**：`bound`：边界值（不包含）
- **返回值**：[0, bound)之间的随机整数

#### `nextInt(int min, int max)`
- **功能**：生成[min, max)之间的随机整数
- **参数**：
  - `min`：最小值（包含）
  - `max`：最大值（不包含）
- **返回值**：[min, max)之间的随机整数

#### `nextBoolean()`
- **功能**：生成随机布尔值
- **参数**：无
- **返回值**：随机布尔值

#### `nextLong()`
- **功能**：生成随机长整数
- **参数**：无
- **返回值**：随机长整数

#### `nextLong(long min, long max)`
- **功能**：生成[min, max)之间的随机长整数
- **参数**：
  - `min`：最小值（包含）
  - `max`：最大值（不包含）
- **返回值**：[min, max)之间的随机长整数

#### `nextDouble(double min, double max)`
- **功能**：生成[min, max)之间的随机浮点数
- **参数**：
  - `min`：最小值（包含）
  - `max`：最大值（不包含）
- **返回值**：[min, max)之间的随机浮点数

### 随机字符串方法

#### `randomString(int length)`
- **功能**：生成指定长度的随机字符串
- **参数**：`length`：字符串长度
- **返回值**：随机字符串

#### `randomNumberString(int length)`
- **功能**：生成指定长度的随机数字字符串
- **参数**：`length`：字符串长度
- **返回值**：随机数字字符串

### 随机选择方法

#### `randomElement(T[] array)`
- **功能**：从数组中随机选择一个元素
- **参数**：`array`：数组
- **返回值**：随机选择的元素

#### `randomElements(T[] array, int count)`
- **功能**：从数组中随机选择指定数量的元素（可重复）
- **参数**：
  - `array`：数组
  - `count`：选择数量
- **返回值**：随机选择的元素数组

### 其他方法

#### `randomUUID()`
- **功能**：生成随机UUID
- **参数**：无
- **返回值**：随机UUID字符串

## 使用示例

```java
import RandomUtil;

public class RandomUtilDemo {
    public static void main(String[] args) {
        // 测试随机浮点数
        System.out.println("nextDouble(): " + RandomUtil.nextDouble());
        
        // 测试随机整数
        System.out.println("nextInt(10): " + RandomUtil.nextInt(10));
        System.out.println("nextInt(5, 15): " + RandomUtil.nextInt(5, 15));
        
        // 测试随机布尔值
        System.out.println("nextBoolean(): " + RandomUtil.nextBoolean());
        
        // 测试随机长整数
        System.out.println("nextLong(): " + RandomUtil.nextLong());
        System.out.println("nextLong(100, 200): " + RandomUtil.nextLong(100, 200));
        
        // 测试随机浮点数范围
        System.out.println("nextDouble(1.5, 3.5): " + RandomUtil.nextDouble(1.5, 3.5));
        
        // 测试随机字符串
        System.out.println("randomString(10): " + RandomUtil.randomString(10));
        
        // 测试随机数字字符串
        System.out.println("randomNumberString(6): " + RandomUtil.randomNumberString(6));
        
        // 测试随机元素
        String[] array = {"a", "b", "c", "d", "e"};
        System.out.println("randomElement(array): " + RandomUtil.randomElement(array));
        
        // 测试随机选择多个元素
        Object[] elements = RandomUtil.randomElements(array, 3);
        System.out.print("randomElements(array, 3): [");
        for (int i = 0; i < elements.length; i++) {
            System.out.print(elements[i]);
            if (i < elements.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        
        // 测试随机UUID
        System.out.println("randomUUID(): " + RandomUtil.randomUUID());
    }
}
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- 所有随机数生成方法都使用同一个 Random 实例，确保随机性
- 随机选择方法要求数组不为 null 且不为空
- 随机字符串方法生成的字符串包含大小写字母和数字

## 技术实现

- 使用 `java.util.Random` 生成随机数
- 使用 `java.util.UUID` 生成UUID
- 提供了丰富的方法，方便不同场景的使用
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要生成随机数值的场景
- 需要生成随机字符串的场景
- 需要从数组中随机选择元素的场景
- 需要生成唯一标识符的场景
- 任何需要随机数据的场景