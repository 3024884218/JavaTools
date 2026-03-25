# Windows 显示器控制工具 (WindowsMonitorUtil)

## 功能描述

`WindowsMonitorUtil` 是一个专门用于 Windows 系统的显示器休眠/唤醒控制工具类，提供了控制显示器休眠和唤醒的功能，以及定时休眠唤醒的功能。

## 核心功能

- **控制显示器休眠**：使显示器进入休眠状态
- **控制显示器唤醒**：唤醒处于休眠状态的显示器
- **定时休眠唤醒**：设置延时后使显示器休眠，再设置延时后唤醒显示器

## 方法说明

### 1. `setMonitorSleep(boolean sleep)`
- **功能**：控制显示器休眠/唤醒
- **参数**：
  - `sleep`：true=休眠，false=唤醒
- **返回值**：操作是否成功

### 2. `DisplaySleep(boolean sleep, int waitime, int rousetime)`
- **功能**：定时休眠唤醒
- **参数**：
  - `sleep`：是否休眠
  - `waitime`：延时休眠的时间（毫秒）
  - `rousetime`：休眠后延时唤醒的时间（毫秒）
- **返回值**：无

## 使用示例

```java
import Main.JAVA.WindowsMonitorUtil;

public class MonitorUtilDemo {
    public static void main(String[] args) {
        try {
            // 示例1：直接控制显示器休眠
            // WindowsMonitorUtil.setMonitorSleep(true);
            
            // 示例2：直接控制显示器唤醒
            // WindowsMonitorUtil.setMonitorSleep(false);
            
            // 示例3：定时休眠唤醒（1秒后休眠，1秒后唤醒）
            WindowsMonitorUtil.DisplaySleep(true, 1000, 1000);
        } catch (Exception e) {
            System.err.println("操作失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

## 注意事项

- 该工具仅适用于 Windows 系统
- 使用 PowerShell 命令实现显示器控制，确保系统中 PowerShell 可用
- 操作过程中可能会有短暂的命令执行窗口闪烁
- 异常处理已内置，操作失败时会返回 false 并打印错误信息

## 技术实现

- 使用 PowerShell 命令调用 Windows API 实现显示器控制
- 使用 `SendMessage` 函数向系统发送显示器控制消息
- 使用 `Runtime.getRuntime().exec()` 执行系统命令
- 多线程处理命令输出，确保操作不会阻塞主线程
- 详细的成功和失败提示信息

## 适用场景

- 需要在应用程序中控制显示器状态的场景
- 自动化脚本中需要控制显示器休眠/唤醒的情况
- 需要定时控制显示器状态的场景
- 节能应用中需要自动关闭显示器的情况