# 文本文件操作工具 (FileUtils)

## 功能描述

`FileUtils` 是一个通用的文件操作工具类，支持字符串写入和文件内容读取功能，默认使用 UTF-8 编码。

## 核心功能

- **写入字符串到文件**：支持覆盖写入和追加写入两种模式
- **读取文件内容**：将文件内容读取为字符串

## 方法说明

### 1. `writeStringToFile(String filePath, String content)`
- **功能**：覆盖写入字符串到指定文件（文件不存在则创建，存在则覆盖）
- **参数**：
  - `filePath`：文件路径（相对路径/绝对路径）
  - `content`：要写入的字符串内容
- **返回值**：无
- **异常**：`IOException` - 写入失败时抛出

### 2. `writeStringToFile(String filePath, String content, boolean append)`
- **功能**：写入字符串到指定文件（支持追加/覆盖）
- **参数**：
  - `filePath`：文件路径（相对路径/绝对路径）
  - `content`：要写入的字符串内容
  - `append`：是否追加写入（true=追加，false=覆盖）
- **返回值**：无
- **异常**：`IOException` - 写入失败时抛出

### 3. `readFileToString(String filePath)`
- **功能**：读取指定文件的全部内容为字符串
- **参数**：
  - `filePath`：文件路径（相对路径/绝对路径）
- **返回值**：文件的全部内容（UTF-8编码）
- **异常**：
  - `IOException` - 读取失败时抛出
  - `FileNotFoundException` - 文件不存在时抛出

## 使用示例

```java
import FileUtils;

public class FileUtilsDemo {
    public static void main(String[] args) {
        String testFilePath = "src/test.txt";
        String testContent = "Hello, FileUtils!\n这是测试内容：123456";

        try {
            // 1. 覆盖写入内容到文件
            FileUtils.writeStringToFile(testFilePath, testContent);
            System.out.println("写入成功，内容：\n" + testContent);

            // 2. 追加写入内容
            String appendContent = "\n这是追加的内容";
            FileUtils.writeStringToFile(testFilePath, appendContent, true);
            System.out.println("\n追加内容后，读取文件：");

            // 3. 读取文件内容
            String readContent = FileUtils.readFileToString(testFilePath);
            System.out.println(readContent);

        } catch (IOException e) {
            System.err.println("文件操作失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

## 注意事项

- 文件路径不能为空，否则会抛出 `IllegalArgumentException`
- 写入内容为 null 时，会写入空字符串
- 读取文件时，文件必须存在且为文件（非目录），否则会抛出异常
- 默认使用 UTF-8 编码，确保文件内容的正确读写

## 技术实现

- 使用 `FileOutputStream` 和 `BufferedWriter` 实现文件写入
- 使用 `FileInputStream` 和 `BufferedReader` 实现文件读取
- 使用 try-with-resources 自动关闭流，避免资源泄漏
- 按行读取文件内容，避免大文件内存溢出
- 保留文件中的换行符，确保读取内容与原文件一致

## 适用场景

- 需要在应用程序中读写文本文件的场景
- 配置文件的读写操作
- 日志文件的处理
- 数据文件的导入导出
- 自动化脚本中需要文件操作的情况