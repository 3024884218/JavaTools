package Main.JAVA;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * Windows系统开关机控制工具类
 * 注意：所有方法需要以管理员身份运行Java程序才能生效
 */
public class WindowsPowerManager {

    // 私有构造方法，禁止实例化工具类
    private WindowsPowerManager() {
        throw new UnsupportedOperationException("这是工具类，不能实例化");
    }

    /**
     * 延时关机
     * @param delaySeconds 延时秒数（最小0秒，0=立即关机）
     * @throws IOException 执行系统命令失败时抛出
     */
    public static void shutdown(int delaySeconds) throws IOException {
        validateDelay(delaySeconds);
        String command = String.format("shutdown /s /t %d /f", delaySeconds);
        executeCommand(command, "关机操作已提交，电脑将在" + delaySeconds + "秒后关机");
    }

    /**
     * 延时重启
     * @param delaySeconds 延时秒数（最小0秒，0=立即重启）
     * @throws IOException 执行系统命令失败时抛出
     */
    public static void restart(int delaySeconds) throws IOException {
        validateDelay(delaySeconds);
        String command = String.format("shutdown /r /t %d /f", delaySeconds);
        executeCommand(command, "重启操作已提交，电脑将在" + delaySeconds + "秒后重启");
    }

    /**
     * 取消挂起的关机/重启操作
     * @throws IOException 执行系统命令失败时抛出
     */
    public static void cancelPowerOperation() throws IOException {
        String command = "shutdown /a";
        executeCommand(command, "已取消所有挂起的关机/重启操作");
    }

    /**
     * 立即关机（无延时）
     * @throws IOException 执行系统命令失败时抛出
     */
    public static void shutdownImmediately() throws IOException {
        shutdown(0);
    }

    /**
     * 立即重启（无延时）
     * @throws IOException 执行系统命令失败时抛出
     */
    public static void restartImmediately() throws IOException {
        restart(0);
    }

    /**
     * 创建Windows定时唤醒任务
     * @param taskName 任务名称（自定义）
     * @param executeTime 执行时间（格式：HH:mm，如08:30）
     * @param executeProgram 唤醒后执行的程序路径（如notepad.exe、D:\\test.exe）
     * @throws IOException 执行系统命令失败时抛出
     */
    public static void createWakeUpTask(String taskName, String executeTime, String executeProgram) throws IOException {
        // 拼接创建计划任务的命令
        String command = String.format(
                "schtasks /create /tn %s /tr \"%s\" /sc daily /st %s /ru SYSTEM /f /waketorun",
                taskName, executeProgram, executeTime
        );
        executeCommand(command, "定时唤醒任务[" + taskName + "]创建成功，每天" + executeTime + "唤醒并执行：" + executeProgram);
    }

    /**
     * 删除指定的定时唤醒任务
     * @param taskName 任务名称
     * @throws IOException 执行系统命令失败时抛出
     */
    public static void deleteWakeUpTask(String taskName) throws IOException {
        String command = String.format("schtasks /delete /tn %s /f", taskName);
        executeCommand(command, "定时唤醒任务[" + taskName + "]已删除");
    }

    /**
     * 验证延时秒数是否合法
     * @param delaySeconds 延时秒数
     */
    private static void validateDelay(int delaySeconds) {
        if (delaySeconds < 0) {
            throw new IllegalArgumentException("延时秒数不能为负数，当前值：" + delaySeconds);
        }
    }

    /**
     * 统一执行系统命令的方法
     * @param command 要执行的系统命令
     * @param successMsg 执行成功的提示信息
     * @throws IOException 执行命令失败时抛出
     */
    private static void executeCommand(String command, String successMsg) throws IOException {
        try {
            // 使用ProcessBuilder替代Runtime.exec，更安全可控
            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", command);
            pb.redirectErrorStream(true); // 将错误流合并到标准输出流
            Process process = pb.start();

            // 等待命令执行完成（最多等待5秒）
            boolean finished = process.waitFor(5, TimeUnit.SECONDS);
            if (!finished) {
                process.destroy();
                throw new IOException("命令执行超时：" + command);
            }

            int exitCode = process.exitValue();
            if (exitCode == 0) {
                System.out.println("[成功] " + successMsg);
            } else {
                throw new IOException("命令执行失败，退出码：" + exitCode + "，命令：" + command);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // 恢复中断状态
            throw new IOException("命令执行被中断：" + command, e);
        }
    }

    // 测试方法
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