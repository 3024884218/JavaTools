# 剪贴板工具 (ClipboardUtil)

## 功能描述

`ClipboardUtil` 是一个简单易用的 Java 剪贴板操作工具类，提供了复制文本到剪贴板和从剪贴板读取文本的功能。

## 核心功能

- **复制文本到剪贴板**：将指定的字符串内容复制到系统剪贴板
- **从剪贴板读取文本**：读取系统剪贴板中的文本内容

## 方法说明

### 1. `copyToClipboard(String text)`
- **功能**：复制文本到系统剪贴板
- **参数**：
  - `text`：要复制的文本字符串
- **返回值**：无

### 2. `pasteFromClipboard()`
- **功能**：从系统剪贴板读取文本
- **参数**：无
- **返回值**：剪贴板中的文本内容，如果读取失败返回空字符串

## 使用示例

```java
import ClipboardUtil;

public class ClipboardDemo {
    public static void main(String[] args) {
        // 测试复制
        String testText = "Hello, Clipboard!";
        ClipboardUtil.copyToClipboard(testText);
        System.out.println("已复制文本到剪贴板：" + testText);

        // 测试粘贴
        String pastedText = ClipboardUtil.pasteFromClipboard();
        System.out.println("从剪贴板读取的文本：" + pastedText);
    }
}
```

## 依赖项

- Java AWT 库（Java 标准库，无需额外引入）

## 注意事项

- 该工具仅支持文本类型的剪贴板操作
- 在某些安全环境中，可能需要特殊权限才能访问剪贴板
- 异常处理已内置，读取失败时会返回空字符串并打印错误信息

## 技术实现

- 使用 `java.awt.Toolkit` 获取系统剪贴板实例
- 使用 `StringSelection` 封装文本数据
- 使用 `DataFlavor.stringFlavor` 读取剪贴板中的文本数据
- 使用 try-catch 处理可能的异常情况

## 适用场景

- 需要在应用程序中实现复制粘贴功能
- 需要与系统剪贴板交互的场景
- 自动化脚本中需要操作剪贴板的情况