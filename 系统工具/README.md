# 系统工具 (SystemUtil)

## 功能描述

`SystemUtil` 是一个功能丰富的系统工具类，提供了各种系统相关的操作，如获取操作系统信息、执行系统命令等。

## 核心功能

- **系统信息**：获取操作系统名称、版本、Java版本等
- **目录信息**：获取用户主目录、当前工作目录、系统临时目录
- **环境变量**：获取系统环境变量
- **系统命令**：执行系统命令
- **系统属性**：获取和设置系统属性

## 方法说明

### 系统信息方法

#### `getOsName()`
- **功能**：获取操作系统名称
- **参数**：无
- **返回值**：操作系统名称

#### `getOsVersion()`
- **功能**：获取操作系统版本
- **参数**：无
- **返回值**：操作系统版本

#### `getJavaVersion()`
- **功能**：获取Java版本
- **参数**：无
- **返回值**：Java版本

#### `getJavaHome()`
- **功能**：获取Java安装目录
- **参数**：无
- **返回值**：Java安装目录

### 目录信息方法

#### `getUserHome()`
- **功能**：获取用户主目录
- **参数**：无
- **返回值**：用户主目录

#### `getCurrentDir()`
- **功能**：获取用户当前工作目录
- **参数**：无
- **返回值**：用户当前工作目录

#### `getTempDir()`
- **功能**：获取系统临时目录
- **参数**：无
- **返回值**：系统临时目录

### 环境变量方法

#### `getEnv(String key)`
- **功能**：获取系统环境变量
- **参数**：`key`：环境变量键
- **返回值**：环境变量值

### 系统命令方法

#### `executeCommand(String command)`
- **功能**：执行系统命令
- **参数**：`command`：命令
- **返回值**：命令执行结果
- **异常**：IO异常、中断异常

### 系统属性方法

#### `getSystemProperty(String key)`
- **功能**：获取系统属性
- **参数**：`key`：属性键
- **返回值**：属性值

#### `setSystemProperty(String key, String value)`
- **功能**：设置系统属性
- **参数**：
  - `key`：属性键
  - `value`：属性值
- **返回值**：之前的属性值

#### `getAllSystemProperties()`
- **功能**：获取所有系统属性
- **参数**：无
- **返回值**：系统属性

## 使用示例

```java
import SystemUtil;

public class SystemUtilDemo {
    public static void main(String[] args) {
        // 测试获取操作系统信息
        System.out.println("操作系统名称: " + SystemUtil.getOsName());
        System.out.println("操作系统版本: " + SystemUtil.getOsVersion());
        
        // 测试获取Java信息
        System.out.println("Java版本: " + SystemUtil.getJavaVersion());
        System.out.println("Java安装目录: " + SystemUtil.getJavaHome());
        
        // 测试获取目录信息
        System.out.println("用户主目录: " + SystemUtil.getUserHome());
        System.out.println("当前工作目录: " + SystemUtil.getCurrentDir());
        System.out.println("系统临时目录: " + SystemUtil.getTempDir());
        
        // 测试获取环境变量
        System.out.println("PATH环境变量: " + SystemUtil.getEnv("PATH"));
        
        // 测试执行系统命令
        try {
            String result = SystemUtil.executeCommand("echo Hello World");
            System.out.println("命令执行结果: " + result.trim());
        } catch (Exception e) {
            System.out.println("命令执行失败: " + e.getMessage());
        }
    }
}
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- 执行系统命令可能需要管理员权限
- 执行系统命令可能会有安全风险，应谨慎使用
- 系统属性的修改可能会影响整个JVM的行为

## 技术实现

- 使用 Java 标准库中的 `System` 类获取系统信息和属性
- 使用 `Runtime.getRuntime().exec()` 执行系统命令
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要获取系统信息的场景
- 需要获取目录信息的场景
- 需要获取环境变量的场景
- 需要执行系统命令的场景
- 任何需要系统操作的场景