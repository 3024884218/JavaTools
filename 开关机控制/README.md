# Windows 开关机控制工具 (WindowsPowerManager)

## 功能描述

`WindowsPowerManager` 是一个专门用于 Windows 系统的开关机控制工具类，提供了延时关机、重启、取消操作以及创建定时唤醒任务等功能。

## 核心功能

- **延时关机**：设置指定秒数后关机
- **延时重启**：设置指定秒数后重启
- **取消操作**：取消挂起的关机/重启操作
- **立即关机**：无延时立即关机
- **立即重启**：无延时立即重启
- **创建定时唤醒任务**：创建 Windows 定时唤醒任务，指定时间唤醒并执行程序
- **删除定时唤醒任务**：删除指定的定时唤醒任务

## 方法说明

### 1. `shutdown(int delaySeconds)`
- **功能**：延时关机
- **参数**：
  - `delaySeconds`：延时秒数（最小0秒，0=立即关机）
- **返回值**：无
- **异常**：`IOException` - 执行系统命令失败时抛出

### 2. `restart(int delaySeconds)`
- **功能**：延时重启
- **参数**：
  - `delaySeconds`：延时秒数（最小0秒，0=立即重启）
- **返回值**：无
- **异常**：`IOException` - 执行系统命令失败时抛出

### 3. `cancelPowerOperation()`
- **功能**：取消挂起的关机/重启操作
- **参数**：无
- **返回值**：无
- **异常**：`IOException` - 执行系统命令失败时抛出

### 4. `shutdownImmediately()`
- **功能**：立即关机（无延时）
- **参数**：无
- **返回值**：无
- **异常**：`IOException` - 执行系统命令失败时抛出

### 5. `restartImmediately()`
- **功能**：立即重启（无延时）
- **参数**：无
- **返回值**：无
- **异常**：`IOException` - 执行系统命令失败时抛出

### 6. `createWakeUpTask(String taskName, String executeTime, String executeProgram)`
- **功能**：创建 Windows 定时唤醒任务
- **参数**：
  - `taskName`：任务名称（自定义）
  - `executeTime`：执行时间（格式：HH:mm，如08:30）
  - `executeProgram`：唤醒后执行的程序路径（如notepad.exe、D:\test.exe）
- **返回值**：无
- **异常**：`IOException` - 执行系统命令失败时抛出

### 7. `deleteWakeUpTask(String taskName)`
- **功能**：删除指定的定时唤醒任务
- **参数**：
  - `taskName`：任务名称
- **返回值**：无
- **异常**：`IOException` - 执行系统命令失败时抛出

## 使用示例

```java
import Main.JAVA.WindowsPowerManager;

public class PowerManagerDemo {
    public static void main(String[] args) {
        try {
            // 示例1：30秒后关机
            // WindowsPowerManager.shutdown(30);

            // 示例2：取消关机（取消上面的关机操作）
            // Thread.sleep(5000);
            // WindowsPowerManager.cancelPowerOperation();

            // 示例3：创建定时唤醒任务（每天8:00唤醒并打开记事本）
            // WindowsPowerManager.createWakeUpTask("DailyWakeUp", "08:00", "notepad.exe");

            // 示例4：删除定时唤醒任务
            // WindowsPowerManager.deleteWakeUpTask("DailyWakeUp");

            // 示例5：立即重启
            // WindowsPowerManager.restartImmediately();
        } catch (Exception e) {
            System.err.println("[失败] " + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

## 注意事项

- **重要**：所有方法需要以管理员身份运行 Java 程序才能生效
- 延时秒数不能为负数，否则会抛出 `IllegalArgumentException`
- 执行系统命令时可能会抛出 `IOException`，请确保捕获并处理这些异常
- 定时唤醒任务需要 Windows 计划任务服务正常运行

## 技术实现

- 使用 `ProcessBuilder` 执行 Windows 系统命令
- 利用 Windows 的 `shutdown` 命令实现关机和重启功能
- 利用 Windows 的 `schtasks` 命令实现定时唤醒任务的创建和删除
- 统一的命令执行方法，包含超时处理和错误检查
- 详细的成功和失败提示信息

## 适用场景

- 需要在应用程序中实现关机、重启功能
- 需要设置定时开关机的场景
- 自动化脚本中需要控制系统电源状态的情况
- 需要远程控制计算机开关机的场景