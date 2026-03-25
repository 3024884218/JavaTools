import java.util.regex.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 正则表达式工具类
 * 提供正则表达式相关的操作
 */
public class RegexUtil {
    
    // 私有构造方法，禁止实例化
    private RegexUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 检查字符串是否匹配正则表达式
     * @param input 输入字符串
     * @param regex 正则表达式
     * @return 是否匹配
     */
    public static boolean matches(String input, String regex) {
        if (input == null || regex == null) {
            return false;
        }
        return Pattern.matches(regex, input);
    }
    
    /**
     * 查找字符串中匹配正则表达式的部分
     * @param input 输入字符串
     * @param regex 正则表达式
     * @return 匹配的部分
     */
    public static String find(String input, String regex) {
        if (input == null || regex == null) {
            return null;
        }
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }
    
    /**
     * 查找字符串中所有匹配正则表达式的部分
     * @param input 输入字符串
     * @param regex 正则表达式
     * @return 匹配的部分列表
     */
    public static List<String> findAll(String input, String regex) {
        List<String> matches = new ArrayList<>();
        if (input == null || regex == null) {
            return matches;
        }
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        while (matcher.find()) {
            matches.add(matcher.group());
        }
        return matches;
    }
    
    /**
     * 替换字符串中匹配正则表达式的部分
     * @param input 输入字符串
     * @param regex 正则表达式
     * @param replacement 替换内容
     * @return 替换后的字符串
     */
    public static String replaceAll(String input, String regex, String replacement) {
        if (input == null || regex == null) {
            return input;
        }
        return input.replaceAll(regex, replacement);
    }
    
    /**
     * 替换字符串中第一个匹配正则表达式的部分
     * @param input 输入字符串
     * @param regex 正则表达式
     * @param replacement 替换内容
     * @return 替换后的字符串
     */
    public static String replaceFirst(String input, String regex, String replacement) {
        if (input == null || regex == null) {
            return input;
        }
        return input.replaceFirst(regex, replacement);
    }
    
    /**
     * 分割字符串
     * @param input 输入字符串
     * @param regex 正则表达式
     * @return 分割后的字符串数组
     */
    public static String[] split(String input, String regex) {
        if (input == null) {
            return new String[0];
        }
        if (regex == null) {
            return new String[]{input};
        }
        return input.split(regex);
    }
    
    /**
     * 检查是否为有效的邮箱地址
     * @param email 邮箱地址
     * @return 是否为有效的邮箱地址
     */
    public static boolean isEmail(String email) {
        if (email == null) {
            return false;
        }
        String regex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return matches(email, regex);
    }
    
    /**
     * 检查是否为有效的手机号码
     * @param phone 手机号码
     * @return 是否为有效的手机号码
     */
    public static boolean isPhone(String phone) {
        if (phone == null) {
            return false;
        }
        String regex = "^1[3-9]\\d{9}$";
        return matches(phone, regex);
    }
    
    /**
     * 检查是否为有效的URL
     * @param url URL
     * @return 是否为有效的URL
     */
    public static boolean isUrl(String url) {
        if (url == null) {
            return false;
        }
        String regex = "^(https?:\\/\\/)?([\\da-z.-]+)\\.([a-z.]{2,6})([/\\w .-]*)*\\/?$";
        return matches(url, regex);
    }
    
    /**
     * 检查是否为有效的IP地址
     * @param ip IP地址
     * @return 是否为有效的IP地址
     */
    public static boolean isIpAddress(String ip) {
        if (ip == null) {
            return false;
        }
        String regex = "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$";
        return matches(ip, regex);
    }
    
    // 测试方法
    public static void main(String[] args) {
        // 测试邮箱验证
        System.out.println("isEmail('test@example.com'): " + isEmail("test@example.com"));
        System.out.println("isEmail('invalid-email'): " + isEmail("invalid-email"));
        
        // 测试手机号码验证
        System.out.println("isPhone('13812345678'): " + isPhone("13812345678"));
        System.out.println("isPhone('12345678901'): " + isPhone("12345678901"));
        
        // 测试URL验证
        System.out.println("isUrl('https://www.example.com'): " + isUrl("https://www.example.com"));
        System.out.println("isUrl('invalid-url'): " + isUrl("invalid-url"));
        
        // 测试IP地址验证
        System.out.println("isIpAddress('192.168.1.1'): " + isIpAddress("192.168.1.1"));
        System.out.println("isIpAddress('999.999.999.999'): " + isIpAddress("999.999.999.999"));
        
        // 测试查找
        String input = "Hello, my phone is 13812345678 and my email is test@example.com";
        System.out.println("find(input, '\\d{11}'): " + find(input, "\d{11}"));
        
        // 测试查找所有
        List<String> emails = findAll(input, "[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}");
        System.out.println("findAll(input, email regex): " + emails);
        
        // 测试替换
        String replaced = replaceAll(input, "\\d{11}", "***");
        System.out.println("replaceAll(input, '\\d{11}', '***'): " + replaced);
    }
}