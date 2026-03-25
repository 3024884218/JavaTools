# 加密工具 (CryptoUtil)

## 功能描述

`CryptoUtil` 是一个功能丰富的加密工具类，提供了各种加密相关的操作，如MD5、SHA-1、SHA-256、Base64编码解码等。

## 核心功能

- **哈希算法**：MD5、SHA-1、SHA-256
- **Base64编码**：编码和解码
- **密钥生成**：生成随机密钥和盐值

## 方法说明

### 哈希方法

#### `md5(String input)`
- **功能**：生成MD5哈希值
- **参数**：`input`：输入字符串
- **返回值**：MD5哈希值（16进制字符串）

#### `sha1(String input)`
- **功能**：生成SHA-1哈希值
- **参数**：`input`：输入字符串
- **返回值**：SHA-1哈希值（16进制字符串）

#### `sha256(String input)`
- **功能**：生成SHA-256哈希值
- **参数**：`input`：输入字符串
- **返回值**：SHA-256哈希值（16进制字符串）

### Base64方法

#### `base64Encode(byte[] input)`
- **功能**：Base64编码
- **参数**：`input`：输入字节数组
- **返回值**：Base64编码后的字符串

#### `base64Encode(String input)`
- **功能**：Base64编码
- **参数**：`input`：输入字符串
- **返回值**：Base64编码后的字符串

#### `base64Decode(String input)`
- **功能**：Base64解码
- **参数**：`input`：Base64编码的字符串
- **返回值**：解码后的字节数组

#### `base64DecodeToString(String input)`
- **功能**：Base64解码
- **参数**：`input`：Base64编码的字符串
- **返回值**：解码后的字符串

### 密钥生成方法

#### `generateRandomKey(int keySize)`
- **功能**：生成随机密钥
- **参数**：`keySize`：密钥大小（位）
- **返回值**：随机密钥

#### `generateSalt(int saltSize)`
- **功能**：生成随机盐值
- **参数**：`saltSize`：盐值大小（字节）
- **返回值**：随机盐值

## 使用示例

```java
import CryptoUtil;

public class CryptoUtilDemo {
    public static void main(String[] args) {
        String input = "Hello, World!";
        
        // 测试MD5
        System.out.println("MD5: " + CryptoUtil.md5(input));
        
        // 测试SHA-1
        System.out.println("SHA-1: " + CryptoUtil.sha1(input));
        
        // 测试SHA-256
        System.out.println("SHA-256: " + CryptoUtil.sha256(input));
        
        // 测试Base64编码
        String encoded = CryptoUtil.base64Encode(input);
        System.out.println("Base64编码: " + encoded);
        
        // 测试Base64解码
        String decoded = CryptoUtil.base64DecodeToString(encoded);
        System.out.println("Base64解码: " + decoded);
        
        // 测试生成随机密钥
        byte[] key = CryptoUtil.generateRandomKey(256);
        System.out.println("随机密钥: " + CryptoUtil.base64Encode(key));
        
        // 测试生成随机盐值
        byte[] salt = CryptoUtil.generateSalt(16);
        System.out.println("随机盐值: " + CryptoUtil.base64Encode(salt));
    }
}
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- MD5 算法已不再安全，不建议用于密码存储
- SHA-1 算法也已不再安全，建议使用 SHA-256 或更安全的算法
- 生成的随机密钥和盐值应妥善保管

## 技术实现

- 使用 Java 标准库中的 `MessageDigest` 类实现哈希算法
- 使用 Java 8+ 中的 `Base64` 类实现 Base64 编码解码
- 使用 `SecureRandom` 生成随机密钥和盐值
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要计算哈希值的场景
- 需要进行 Base64 编码解码的场景
- 需要生成随机密钥和盐值的场景
- 任何需要加密操作的场景