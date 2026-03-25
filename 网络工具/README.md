# 网络工具 (NetworkUtil)

## 功能描述

`NetworkUtil` 是一个功能丰富的网络工具类，提供了各种网络相关的操作，如获取本地IP地址、检查网络连接、发送HTTP请求等。

## 核心功能

- **网络信息**：获取本地IP地址、主机名
- **网络状态**：检查网络连接是否可用、端口是否被占用
- **端口操作**：获取可用端口
- **HTTP请求**：发送HTTP GET和POST请求

## 方法说明

### 网络信息方法

#### `getLocalIpAddress()`
- **功能**：获取本地IP地址
- **参数**：无
- **返回值**：本地IP地址

#### `getHostName()`
- **功能**：获取主机名
- **参数**：无
- **返回值**：主机名

### 网络状态方法

#### `isNetworkAvailable()`
- **功能**：检查网络连接是否可用
- **参数**：无
- **返回值**：网络连接是否可用

#### `isPortOccupied(int port)`
- **功能**：检查端口是否被占用
- **参数**：`port`：端口号
- **返回值**：端口是否被占用

### 端口方法

#### `getAvailablePort()`
- **功能**：获取可用端口
- **参数**：无
- **返回值**：可用端口号

### HTTP请求方法

#### `sendGetRequest(String urlString)`
- **功能**：发送HTTP GET请求
- **参数**：`urlString`：URL字符串
- **返回值**：响应内容
- **异常**：IO异常

#### `sendPostRequest(String urlString, String data)`
- **功能**：发送HTTP POST请求
- **参数**：
  - `urlString`：URL字符串
  - `data`：请求数据
- **返回值**：响应内容
- **异常**：IO异常

## 使用示例

```java
import NetworkUtil;

public class NetworkUtilDemo {
    public static void main(String[] args) {
        // 测试获取本地IP地址
        System.out.println("本地IP地址: " + NetworkUtil.getLocalIpAddress());
        
        // 测试获取主机名
        System.out.println("主机名: " + NetworkUtil.getHostName());
        
        // 测试网络连接
        System.out.println("网络连接是否可用: " + NetworkUtil.isNetworkAvailable());
        
        // 测试端口占用
        System.out.println("端口8080是否被占用: " + NetworkUtil.isPortOccupied(8080));
        
        // 测试获取可用端口
        System.out.println("可用端口: " + NetworkUtil.getAvailablePort());
        
        // 测试HTTP GET请求
        try {
            String response = NetworkUtil.sendGetRequest("https://www.baidu.com");
            System.out.println("HTTP GET响应长度: " + response.length());
        } catch (Exception e) {
            System.out.println("HTTP GET请求失败: " + e.getMessage());
        }
    }
}
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- 网络操作可能会抛出异常，应进行适当的异常处理
- HTTP请求可能会受到网络环境的影响，应设置合理的超时时间
- 端口操作可能需要管理员权限

## 技术实现

- 使用 Java 标准库中的 `InetAddress` 类获取网络信息
- 使用 `ServerSocket` 检查端口是否被占用和获取可用端口
- 使用 `HttpURLConnection` 发送HTTP请求
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要获取网络信息的场景
- 需要检查网络状态的场景
- 需要进行端口操作的场景
- 需要发送HTTP请求的场景
- 任何需要网络操作的场景