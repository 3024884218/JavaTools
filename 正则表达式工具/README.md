# 正则表达式工具 (RegexUtil)

## 功能描述

`RegexUtil` 是一个功能丰富的正则表达式工具类，提供了各种正则表达式相关的操作，如匹配、查找、替换、分割等，以及常用的验证功能。

## 核心功能

- **正则操作**：匹配、查找、替换、分割
- **常用验证**：邮箱、手机号码、URL、IP地址

## 方法说明

### 正则操作方法

#### `matches(String input, String regex)`
- **功能**：检查字符串是否匹配正则表达式
- **参数**：
  - `input`：输入字符串
  - `regex`：正则表达式
- **返回值**：是否匹配

#### `find(String input, String regex)`
- **功能**：查找字符串中匹配正则表达式的部分
- **参数**：
  - `input`：输入字符串
  - `regex`：正则表达式
- **返回值**：匹配的部分

#### `findAll(String input, String regex)`
- **功能**：查找字符串中所有匹配正则表达式的部分
- **参数**：
  - `input`：输入字符串
  - `regex`：正则表达式
- **返回值**：匹配的部分列表

#### `replaceAll(String input, String regex, String replacement)`
- **功能**：替换字符串中匹配正则表达式的部分
- **参数**：
  - `input`：输入字符串
  - `regex`：正则表达式
  - `replacement`：替换内容
- **返回值**：替换后的字符串

#### `replaceFirst(String input, String regex, String replacement)`
- **功能**：替换字符串中第一个匹配正则表达式的部分
- **参数**：
  - `input`：输入字符串
  - `regex`：正则表达式
  - `replacement`：替换内容
- **返回值**：替换后的字符串

#### `split(String input, String regex)`
- **功能**：分割字符串
- **参数**：
  - `input`：输入字符串
  - `regex`：正则表达式
- **返回值**：分割后的字符串数组

### 验证方法

#### `isEmail(String email)`
- **功能**：检查是否为有效的邮箱地址
- **参数**：`email`：邮箱地址
- **返回值**：是否为有效的邮箱地址

#### `isPhone(String phone)`
- **功能**：检查是否为有效的手机号码
- **参数**：`phone`：手机号码
- **返回值**：是否为有效的手机号码

#### `isUrl(String url)`
- **功能**：检查是否为有效的URL
- **参数**：`url`：URL
- **返回值**：是否为有效的URL

#### `isIpAddress(String ip)`
- **功能**：检查是否为有效的IP地址
- **参数**：`ip`：IP地址
- **返回值**：是否为有效的IP地址

## 使用示例

```java
import RegexUtil;

public class RegexUtilDemo {
    public static void main(String[] args) {
        // 测试邮箱验证
        System.out.println("isEmail('test@example.com'): " + RegexUtil.isEmail("test@example.com"));
        System.out.println("isEmail('invalid-email'): " + RegexUtil.isEmail("invalid-email"));
        
        // 测试手机号码验证
        System.out.println("isPhone('13812345678'): " + RegexUtil.isPhone("13812345678"));
        System.out.println("isPhone('12345678901'): " + RegexUtil.isPhone("12345678901"));
        
        // 测试URL验证
        System.out.println("isUrl('https://www.example.com'): " + RegexUtil.isUrl("https://www.example.com"));
        System.out.println("isUrl('invalid-url'): " + RegexUtil.isUrl("invalid-url"));
        
        // 测试IP地址验证
        System.out.println("isIpAddress('192.168.1.1'): " + RegexUtil.isIpAddress("192.168.1.1"));
        System.out.println("isIpAddress('999.999.999.999'): " + RegexUtil.isIpAddress("999.999.999.999"));
        
        // 测试查找
        String input = "Hello, my phone is 13812345678 and my email is test@example.com";
        System.out.println("find(input, '\\d{11}'): " + RegexUtil.find(input, "\\d{11}"));
        
        // 测试查找所有
        java.util.List<String> emails = RegexUtil.findAll(input, "[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}");
        System.out.println("findAll(input, email regex): " + emails);
        
        // 测试替换
        String replaced = RegexUtil.replaceAll(input, "\\d{11}", "***");
        System.out.println("replaceAll(input, '\\d{11}', '***'): " + replaced);
    }
}
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- 正则表达式可能会影响性能，应谨慎使用复杂的正则表达式
- 正则表达式中的特殊字符需要进行转义
- 验证方法使用的正则表达式可能不是最严格的，应根据实际需求进行调整

## 技术实现

- 使用 Java 标准库中的 `Pattern` 和 `Matcher` 类实现正则表达式操作
- 提供了丰富的方法，方便不同场景的使用
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要进行正则表达式匹配的场景
- 需要进行字符串查找、替换、分割的场景
- 需要验证邮箱、手机号码、URL、IP地址的场景
- 任何需要正则表达式操作的场景