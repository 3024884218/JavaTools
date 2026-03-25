# 集合工具 (CollectionUtil)

## 功能描述

`CollectionUtil` 是一个功能丰富的集合工具类，提供了集合的各种操作，如判空、合并、转换、去重、交集、并集、差集等。

## 核心功能

- **集合判空**：判断集合是否为 null 或空
- **集合操作**：合并、去重、交集、并集、差集
- **集合转换**：数组与列表之间的转换

## 方法说明

### 判空方法

#### `isEmpty(Collection<?> collection)`
- **功能**：判断集合是否为 null 或空
- **参数**：`collection`：要判断的集合
- **返回值**：是否为 null 或空

#### `isNotEmpty(Collection<?> collection)`
- **功能**：判断集合是否不为 null 且不为空
- **参数**：`collection`：要判断的集合
- **返回值**：是否不为 null 且不为空

### 大小方法

#### `size(Collection<?> collection)`
- **功能**：获取集合大小
- **参数**：`collection`：集合
- **返回值**：集合大小，null 返回 0

### 合并方法

#### `merge(Collection<T> collection1, Collection<T> collection2)`
- **功能**：合并两个集合
- **参数**：
  - `collection1`：第一个集合
  - `collection2`：第二个集合
- **返回值**：合并后的集合

### 转换方法

#### `arrayToList(T[] array)`
- **功能**：将数组转换为列表
- **参数**：`array`：数组
- **返回值**：转换后的列表

#### `listToArray(List<T> list)`
- **功能**：将列表转换为数组
- **参数**：`list`：列表
- **返回值**：转换后的数组

### 操作方法

#### `distinct(Collection<T> collection)`
- **功能**：集合去重
- **参数**：`collection`：集合
- **返回值**：去重后的集合

#### `toString(Collection<?> collection)`
- **功能**：集合转字符串
- **参数**：`collection`：集合
- **返回值**：集合的字符串表示

#### `countOccurrences(Collection<T> collection, T element)`
- **功能**：计算集合中元素出现的次数
- **参数**：
  - `collection`：集合
  - `element`：要计算的元素
- **返回值**：元素出现的次数

#### `intersection(Collection<T> collection1, Collection<T> collection2)`
- **功能**：集合交集
- **参数**：
  - `collection1`：第一个集合
  - `collection2`：第二个集合
- **返回值**：两个集合的交集

#### `union(Collection<T> collection1, Collection<T> collection2)`
- **功能**：集合并集
- **参数**：
  - `collection1`：第一个集合
  - `collection2`：第二个集合
- **返回值**：两个集合的并集

#### `difference(Collection<T> collection1, Collection<T> collection2)`
- **功能**：集合差集（collection1 - collection2）
- **参数**：
  - `collection1`：第一个集合
  - `collection2`：第二个集合
- **返回值**：两个集合的差集

## 使用示例

```java
import CollectionUtil;
import java.util.*;

public class CollectionUtilDemo {
    public static void main(String[] args) {
        // 测试判空
        List<String> list1 = null;
        List<String> list2 = new ArrayList<>();
        List<String> list3 = Arrays.asList("a", "b", "c");
        
        System.out.println("isEmpty(list1): " + CollectionUtil.isEmpty(list1));
        System.out.println("isEmpty(list2): " + CollectionUtil.isEmpty(list2));
        System.out.println("isEmpty(list3): " + CollectionUtil.isEmpty(list3));
        System.out.println("isNotEmpty(list3): " + CollectionUtil.isNotEmpty(list3));
        
        // 测试大小
        System.out.println("\nsize(list1): " + CollectionUtil.size(list1));
        System.out.println("size(list3): " + CollectionUtil.size(list3));
        
        // 测试合并
        List<String> list4 = Arrays.asList("d", "e");
        List<String> merged = CollectionUtil.merge(list3, list4);
        System.out.println("\nmerge(list3, list4): " + CollectionUtil.toString(merged));
        
        // 测试数组转列表
        String[] array = {"x", "y", "z"};
        List<String> arrayList = CollectionUtil.arrayToList(array);
        System.out.println("\narrayToList(array): " + CollectionUtil.toString(arrayList));
        
        // 测试列表转数组
        String[] listArray = CollectionUtil.listToArray(list3);
        System.out.println("\nlistToArray(list3): " + Arrays.toString(listArray));
        
        // 测试去重
        List<String> listWithDuplicates = Arrays.asList("a", "b", "a", "c", "b");
        List<String> distinctList = CollectionUtil.distinct(listWithDuplicates);
        System.out.println("\ndistinct(listWithDuplicates): " + CollectionUtil.toString(distinctList));
        
        // 测试计数
        int count = CollectionUtil.countOccurrences(listWithDuplicates, "a");
        System.out.println("\ncountOccurrences(listWithDuplicates, \"a\"): " + count);
        
        // 测试交集
        List<String> list5 = Arrays.asList("b", "c", "d");
        List<String> intersection = CollectionUtil.intersection(list3, list5);
        System.out.println("\nintersection(list3, list5): " + CollectionUtil.toString(intersection));
        
        // 测试并集
        List<String> union = CollectionUtil.union(list3, list5);
        System.out.println("\nunion(list3, list5): " + CollectionUtil.toString(union));
        
        // 测试差集
        List<String> difference = CollectionUtil.difference(list3, list5);
        System.out.println("\ndifference(list3, list5): " + CollectionUtil.toString(difference));
    }
}
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- 所有方法都对 null 输入进行了处理，不会抛出 NullPointerException
- 合并方法在其中一个集合为 null 时，返回另一个集合
- 去重方法使用 HashSet 实现，会丢失原始顺序

## 技术实现

- 使用泛型确保类型安全
- 提供了丰富的方法，方便不同场景的使用
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要进行集合判空的场景
- 需要合并、去重、计算交集/并集/差集的场景
- 需要在数组和列表之间转换的场景
- 任何需要处理集合的场景