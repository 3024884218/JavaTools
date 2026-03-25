package Main.JAVA;

import java.io.IOException;

/**
 * Windows显示器休眠/唤醒工具类
 * 🔥 零依赖、零转义问题、直接运行 🔥
 */
public class WindowsMonitorUtil {

    /**
     * 控制显示器休眠/唤醒
     * @param sleep true=休眠，false=唤醒
     * @return 操作是否成功
     */
    public static boolean setMonitorSleep(boolean sleep) {
        try {
            // 核心：用单行PowerShell命令，完全避开多行字符串转义
            String psCommand = sleep
                    ? "powershell -Command \"(Add-Type '[DllImport(\\\"user32.dll\\\")]public static extern int SendMessage(int hWnd, int Msg, int wParam, int lParam);' -Name a -Pas)::SendMessage(0xFFFF, 0x0112, 0xF170, 2)\""
                    : "powershell -Command \"(Add-Type '[DllImport(\\\"user32.dll\\\")]public static extern int SendMessage(int hWnd, int Msg, int wParam, int lParam);' -Name a -Pas)::SendMessage(0xFFFF, 0x0112, 0xF170, 1)\"";

            // 执行命令（直接用cmd调用，更稳定）
            Process process = Runtime.getRuntime().exec(new String[]{"cmd", "/c", psCommand});
            int exitCode = process.waitFor();

            // 打印PowerShell的输出/错误，方便排查
            new Thread(() -> {
                try {
                    process.getInputStream().transferTo(System.out);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();
            new Thread(() -> {
                try {
                    process.getErrorStream().transferTo(System.err);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();

            if (exitCode == 0) {
                System.out.println("✅ 操作成功：Windows显示器已" + (sleep ? "休眠" : "唤醒"));
                return true;
            } else {
                System.err.println("❌ 操作失败：PowerShell退出码=" + exitCode);
                return false;
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("❌ 操作异常：" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    public static void DisplaySleep(boolean sleep,int waitime ,int rousetime) {
        try {
            Thread.sleep(waitime);
            setMonitorSleep(sleep);
            Thread.sleep(rousetime);
            setMonitorSleep(false);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    // 测试方法
    public static void main(String[] args) throws InterruptedException {
       DisplaySleep(true,1000,1000);
    }
}