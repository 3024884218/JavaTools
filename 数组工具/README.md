# 数组工具 (ArrayUtil)

## 功能描述

`ArrayUtil` 是一个功能丰富的数组工具类，提供了数组的各种操作，如判空、合并、查找、复制等。

## 核心功能

- **数组判空**：判断数组是否为 null 或空
- **数组操作**：合并、查找、复制、截取
- **数组转换**：数组转字符串

## 方法说明

### 判空方法

#### `isEmpty(Object[] array)`
- **功能**：判断数组是否为 null 或空
- **参数**：`array`：要判断的数组
- **返回值**：是否为 null 或空

#### `isNotEmpty(Object[] array)`
- **功能**：判断数组是否不为 null 且不为空
- **参数**：`array`：要判断的数组
- **返回值**：是否不为 null 且不为空

### 长度方法

#### `length(Object[] array)`
- **功能**：获取数组长度
- **参数**：`array`：数组
- **返回值**：数组长度，null 返回 0

### 合并方法

#### `merge(Object[] array1, Object[] array2)`
- **功能**：合并两个数组
- **参数**：
  - `array1`：第一个数组
  - `array2`：第二个数组
- **返回值**：合并后的数组

### 查找方法

#### `indexOf(Object[] array, Object element)`
- **功能**：查找元素在数组中的索引
- **参数**：
  - `array`：数组
  - `element`：要查找的元素
- **返回值**：元素在数组中的索引，未找到返回 -1

#### `contains(Object[] array, Object element)`
- **功能**：检查数组是否包含指定元素
- **参数**：
  - `array`：数组
  - `element`：要检查的元素
- **返回值**：是否包含指定元素

### 操作方法

#### `copy(Object[] array)`
- **功能**：复制数组
- **参数**：`array`：要复制的数组
- **返回值**：复制后的数组

#### `subArray(Object[] array, int start, int end)`
- **功能**：截取数组
- **参数**：
  - `array`：原始数组
  - `start`：开始索引（包含）
  - `end`：结束索引（不包含）
- **返回值**：截取后的数组

#### `toString(Object[] array)`
- **功能**：数组转字符串
- **参数**：`array`：数组
- **返回值**：数组的字符串表示

## 使用示例

```java
import ArrayUtil;

public class ArrayUtilDemo {
    public static void main(String[] args) {
        // 测试判空
        String[] array1 = null;
        String[] array2 = new String[0];
        String[] array3 = new String[]{"a", "b", "c"};
        
        System.out.println("isEmpty(array1): " + ArrayUtil.isEmpty(array1));
        System.out.println("isEmpty(array2): " + ArrayUtil.isEmpty(array2));
        System.out.println("isEmpty(array3): " + ArrayUtil.isEmpty(array3));
        System.out.println("isNotEmpty(array3): " + ArrayUtil.isNotEmpty(array3));
        
        // 测试长度
        System.out.println("\nlength(array1): " + ArrayUtil.length(array1));
        System.out.println("length(array3): " + ArrayUtil.length(array3));
        
        // 测试合并
        String[] array4 = new String[]{"d", "e"};
        Object[] merged = ArrayUtil.merge(array3, array4);
        System.out.println("\nmerge(array3, array4): " + ArrayUtil.toString(merged));
        
        // 测试索引
        System.out.println("\nindexOf(array3, \"b\"): " + ArrayUtil.indexOf(array3, "b"));
        System.out.println("indexOf(array3, \"d\"): " + ArrayUtil.indexOf(array3, "d"));
        
        // 测试包含
        System.out.println("\ncontains(array3, \"b\"): " + ArrayUtil.contains(array3, "b"));
        System.out.println("contains(array3, \"d\"): " + ArrayUtil.contains(array3, "d"));
        
        // 测试复制
        Object[] copied = ArrayUtil.copy(array3);
        System.out.println("\ncopy(array3): " + ArrayUtil.toString(copied));
        
        // 测试截取
        Object[] sub = ArrayUtil.subArray(array3, 1, 3);
        System.out.println("\nsubArray(array3, 1, 3): " + ArrayUtil.toString(sub));
    }
}
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- 所有方法都对 null 输入进行了处理，不会抛出 NullPointerException
- 合并方法在其中一个数列为 null 时，返回另一个数列
- 截取方法会自动处理边界情况，确保索引在有效范围内

## 技术实现

- 使用 `System.arraycopy` 进行数组复制，提高性能
- 提供了丰富的方法，方便不同场景的使用
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要进行数组判空的场景
- 需要合并、查找、复制、截取数组的场景
- 需要将数组转换为字符串的场景
- 任何需要处理数组的场景