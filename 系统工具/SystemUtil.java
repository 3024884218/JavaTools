import java.io.*;
import java.util.Properties;

/**
 * 系统工具类
 * 提供系统相关的操作
 */
public class SystemUtil {
    
    // 私有构造方法，禁止实例化
    private SystemUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 获取操作系统名称
     * @return 操作系统名称
     */
    public static String getOsName() {
        return System.getProperty("os.name");
    }
    
    /**
     * 获取操作系统版本
     * @return 操作系统版本
     */
    public static String getOsVersion() {
        return System.getProperty("os.version");
    }
    
    /**
     * 获取Java版本
     * @return Java版本
     */
    public static String getJavaVersion() {
        return System.getProperty("java.version");
    }
    
    /**
     * 获取Java安装目录
     * @return Java安装目录
     */
    public static String getJavaHome() {
        return System.getProperty("java.home");
    }
    
    /**
     * 获取用户主目录
     * @return 用户主目录
     */
    public static String getUserHome() {
        return System.getProperty("user.home");
    }
    
    /**
     * 获取用户当前工作目录
     * @return 用户当前工作目录
     */
    public static String getCurrentDir() {
        return System.getProperty("user.dir");
    }
    
    /**
     * 获取系统临时目录
     * @return 系统临时目录
     */
    public static String getTempDir() {
        return System.getProperty("java.io.tmpdir");
    }
    
    /**
     * 获取系统环境变量
     * @param key 环境变量键
     * @return 环境变量值
     */
    public static String getEnv(String key) {
        return System.getenv(key);
    }
    
    /**
     * 执行系统命令
     * @param command 命令
     * @return 命令执行结果
     * @throws IOException IO异常
     * @throws InterruptedException 中断异常
     */
    public static String executeCommand(String command) throws IOException, InterruptedException {
        Process process = Runtime.getRuntime().exec(command);
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
            process.waitFor();
            return output.toString();
        }
    }
    
    /**
     * 获取系统属性
     * @param key 属性键
     * @return 属性值
     */
    public static String getSystemProperty(String key) {
        return System.getProperty(key);
    }
    
    /**
     * 设置系统属性
     * @param key 属性键
     * @param value 属性值
     * @return 之前的属性值
     */
    public static String setSystemProperty(String key, String value) {
        return System.setProperty(key, value);
    }
    
    /**
     * 获取所有系统属性
     * @return 系统属性
     */
    public static Properties getAllSystemProperties() {
        return System.getProperties();
    }
    
    // 测试方法
    public static void main(String[] args) {
        // 测试获取操作系统信息
        System.out.println("操作系统名称: " + getOsName());
        System.out.println("操作系统版本: " + getOsVersion());
        
        // 测试获取Java信息
        System.out.println("Java版本: " + getJavaVersion());
        System.out.println("Java安装目录: " + getJavaHome());
        
        // 测试获取目录信息
        System.out.println("用户主目录: " + getUserHome());
        System.out.println("当前工作目录: " + getCurrentDir());
        System.out.println("系统临时目录: " + getTempDir());
        
        // 测试获取环境变量
        System.out.println("PATH环境变量: " + getEnv("PATH"));
        
        // 测试执行系统命令
        try {
            String result = executeCommand("echo Hello World");
            System.out.println("命令执行结果: " + result.trim());
        } catch (Exception e) {
            System.out.println("命令执行失败: " + e.getMessage());
        }
    }
}