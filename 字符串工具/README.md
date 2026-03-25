# 字符串工具 (StringUtil)

## 功能描述

`StringUtil` 是一个功能丰富的字符串工具类，提供了字符串的判空、截取、替换、转换等操作，方便在各种场景下使用。

## 核心功能

- **字符串判空**：判断字符串是否为 null 或空字符串
- **字符串截取**：截取字符串，超出长度则截断并添加省略号
- **字符串处理**：移除首尾空白、大小写转换
- **命名转换**：驼峰命名与下划线命名之间的转换
- **字符串操作**：重复、填充、计数、前缀后缀检查

## 方法说明

### 判空方法

#### `isEmpty(String str)`
- **功能**：判断字符串是否为 null 或空字符串
- **参数**：`str`：要判断的字符串
- **返回值**：是否为 null 或空字符串

#### `isNotEmpty(String str)`
- **功能**：判断字符串是否不为 null 且不为空字符串
- **参数**：`str`：要判断的字符串
- **返回值**：是否不为 null 且不为空字符串

### 截取方法

#### `truncate(String str, int maxLength)`
- **功能**：截取字符串，超出长度则截断并添加省略号
- **参数**：
  - `str`：原始字符串
  - `maxLength`：最大长度
- **返回值**：截取后的字符串

### 处理方法

#### `trim(String str)`
- **功能**：移除字符串首尾的空白字符
- **参数**：`str`：原始字符串
- **返回值**：移除首尾空白后的字符串

#### `capitalize(String str)`
- **功能**：大写字符串的第一个字符
- **参数**：`str`：原始字符串
- **返回值**：首字母大写后的字符串

#### `uncapitalize(String str)`
- **功能**：小写字符串的第一个字符
- **参数**：`str`：原始字符串
- **返回值**：首字母小写后的字符串

### 命名转换方法

#### `toCamelCase(String str, String separator)`
- **功能**：将字符串转换为驼峰命名
- **参数**：
  - `str`：原始字符串
  - `separator`：分隔符
- **返回值**：驼峰命名的字符串

#### `toSnakeCase(String str)`
- **功能**：将字符串转换为下划线命名
- **参数**：`str`：原始字符串
- **返回值**：下划线命名的字符串

### 操作方法

#### `repeat(String str, int times)`
- **功能**：重复字符串指定次数
- **参数**：
  - `str`：要重复的字符串
  - `times`：重复次数
- **返回值**：重复后的字符串

#### `leftPad(String str, int length, char padChar)`
- **功能**：左填充字符串到指定长度
- **参数**：
  - `str`：原始字符串
  - `length`：目标长度
  - `padChar`：填充字符
- **返回值**：填充后的字符串

#### `rightPad(String str, int length, char padChar)`
- **功能**：右填充字符串到指定长度
- **参数**：
  - `str`：原始字符串
  - `length`：目标长度
  - `padChar`：填充字符
- **返回值**：填充后的字符串

#### `countOccurrences(String str, String subStr)`
- **功能**：计算字符串中指定子字符串出现的次数
- **参数**：
  - `str`：原始字符串
  - `subStr`：子字符串
- **返回值**：出现次数

#### `startsWith(String str, String prefix)`
- **功能**：检查字符串是否以指定的前缀开始
- **参数**：
  - `str`：原始字符串
  - `prefix`：前缀
- **返回值**：是否以指定前缀开始

#### `endsWith(String str, String suffix)`
- **功能**：检查字符串是否以指定的后缀结束
- **参数**：
  - `str`：原始字符串
  - `suffix`：后缀
- **返回值**：是否以指定后缀结束

## 使用示例

```java
import StringUtil;

public class StringUtilDemo {
    public static void main(String[] args) {
        // 测试判空
        System.out.println("isEmpty(null): " + StringUtil.isEmpty(null));
        System.out.println("isEmpty(\"\"): " + StringUtil.isEmpty(""));
        System.out.println("isEmpty(\"  \"): " + StringUtil.isEmpty("  "));
        System.out.println("isNotEmpty(\"test\"): " + StringUtil.isNotEmpty("test"));
        
        // 测试截取
        System.out.println("\ntruncate(\"Hello World\", 5): " + StringUtil.truncate("Hello World", 5));
        
        // 测试trim
        System.out.println("\ntrim(\"  test  \"): " + StringUtil.trim("  test  "));
        
        // 测试大小写转换
        System.out.println("\ncapitalize(\"hello\"): " + StringUtil.capitalize("hello"));
        System.out.println("uncapitalize(\"Hello\"): " + StringUtil.uncapitalize("Hello"));
        
        // 测试命名转换
        System.out.println("\ntoCamelCase(\"hello_world\", \"_\"): " + StringUtil.toCamelCase("hello_world", "_"));
        System.out.println("toSnakeCase(\"helloWorld\"): " + StringUtil.toSnakeCase("helloWorld"));
        
        // 测试重复
        System.out.println("\nrepeat(\"a\", 5): " + StringUtil.repeat("a", 5));
        
        // 测试填充
        System.out.println("\nleftPad(\"123\", 5, '0'): " + StringUtil.leftPad("123", 5, '0'));
        System.out.println("rightPad(\"123\", 5, '0'): " + StringUtil.rightPad("123", 5, '0'));
        
        // 测试计数
        System.out.println("\ncountOccurrences(\"hello world hello\", \"hello\"): " + StringUtil.countOccurrences("hello world hello", "hello"));
        
        // 测试前缀后缀
        System.out.println("\nstartsWith(\"hello\", \"he\"): " + StringUtil.startsWith("hello", "he"));
        System.out.println("endsWith(\"hello\", \"lo\"): " + StringUtil.endsWith("hello", "lo"));
    }
}
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- 所有方法都对 null 输入进行了处理，不会抛出 NullPointerException
- 填充方法在字符串长度大于等于目标长度时，直接返回原字符串
- 计数方法在子字符串为空时返回 0

## 技术实现

- 使用 StringBuilder 进行字符串操作，提高性能
- 提供了丰富的重载方法，方便不同场景的使用
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要进行字符串判空的场景
- 需要处理字符串格式的场景
- 需要进行命名转换的场景
- 需要进行字符串填充、重复等操作的场景
- 任何需要处理字符串的场景