/**
 * 字符串工具类
 * 提供字符串的判空、截取、替换等操作
 */
public class StringUtil {
    
    // 私有构造方法，禁止实例化
    private StringUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 判断字符串是否为null或空字符串
     * @param str 要判断的字符串
     * @return 是否为null或空字符串
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    /**
     * 判断字符串是否不为null且不为空字符串
     * @param str 要判断的字符串
     * @return 是否不为null且不为空字符串
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }
    
    /**
     * 截取字符串，超出长度则截断并添加省略号
     * @param str 原始字符串
     * @param maxLength 最大长度
     * @return 截取后的字符串
     */
    public static String truncate(String str, int maxLength) {
        if (str == null) {
            return null;
        }
        if (maxLength <= 0) {
            return "";
        }
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength) + "...";
    }
    
    /**
     * 移除字符串首尾的空白字符
     * @param str 原始字符串
     * @return 移除首尾空白后的字符串
     */
    public static String trim(String str) {
        if (str == null) {
            return null;
        }
        return str.trim();
    }
    
    /**
     * 大写字符串的第一个字符
     * @param str 原始字符串
     * @return 首字母大写后的字符串
     */
    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
    
    /**
     * 小写字符串的第一个字符
     * @param str 原始字符串
     * @return 首字母小写后的字符串
     */
    public static String uncapitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toLowerCase() + str.substring(1);
    }
    
    /**
     * 将字符串转换为驼峰命名
     * @param str 原始字符串
     * @param separator 分隔符
     * @return 驼峰命名的字符串
     */
    public static String toCamelCase(String str, String separator) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        String[] parts = str.split(separator);
        if (parts.length == 1) {
            return parts[0];
        }
        StringBuilder sb = new StringBuilder(parts[0].toLowerCase());
        for (int i = 1; i < parts.length; i++) {
            sb.append(capitalize(parts[i].toLowerCase()));
        }
        return sb.toString();
    }
    
    /**
     * 将字符串转换为下划线命名
     * @param str 原始字符串
     * @return 下划线命名的字符串
     */
    public static String toSnakeCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isUpperCase(c) && i > 0) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(c));
        }
        return sb.toString();
    }
    
    /**
     * 重复字符串指定次数
     * @param str 要重复的字符串
     * @param times 重复次数
     * @return 重复后的字符串
     */
    public static String repeat(String str, int times) {
        if (str == null) {
            return null;
        }
        if (times <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length() * times);
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    /**
     * 左填充字符串到指定长度
     * @param str 原始字符串
     * @param length 目标长度
     * @param padChar 填充字符
     * @return 填充后的字符串
     */
    public static String leftPad(String str, int length, char padChar) {
        if (str == null) {
            str = "";
        }
        if (str.length() >= length) {
            return str;
        }
        int padLength = length - str.length();
        return repeat(String.valueOf(padChar), padLength) + str;
    }
    
    /**
     * 右填充字符串到指定长度
     * @param str 原始字符串
     * @param length 目标长度
     * @param padChar 填充字符
     * @return 填充后的字符串
     */
    public static String rightPad(String str, int length, char padChar) {
        if (str == null) {
            str = "";
        }
        if (str.length() >= length) {
            return str;
        }
        int padLength = length - str.length();
        return str + repeat(String.valueOf(padChar), padLength);
    }
    
    /**
     * 计算字符串中指定子字符串出现的次数
     * @param str 原始字符串
     * @param subStr 子字符串
     * @return 出现次数
     */
    public static int countOccurrences(String str, String subStr) {
        if (str == null || subStr == null || subStr.isEmpty()) {
            return 0;
        }
        int count = 0;
        int index = 0;
        while ((index = str.indexOf(subStr, index)) != -1) {
            count++;
            index += subStr.length();
        }
        return count;
    }
    
    /**
     * 检查字符串是否以指定的前缀开始
     * @param str 原始字符串
     * @param prefix 前缀
     * @return 是否以指定前缀开始
     */
    public static boolean startsWith(String str, String prefix) {
        if (str == null || prefix == null) {
            return false;
        }
        return str.startsWith(prefix);
    }
    
    /**
     * 检查字符串是否以指定的后缀结束
     * @param str 原始字符串
     * @param suffix 后缀
     * @return 是否以指定后缀结束
     */
    public static boolean endsWith(String str, String suffix) {
        if (str == null || suffix == null) {
            return false;
        }
        return str.endsWith(suffix);
    }
    
    // 测试方法
    public static void main(String[] args) {
        // 测试判空
        System.out.println("isEmpty(null): " + isEmpty(null));
        System.out.println("isEmpty(\"\"): " + isEmpty(""));
        System.out.println("isEmpty(\"  \"): " + isEmpty("  "));
        System.out.println("isNotEmpty(\"test\"): " + isNotEmpty("test"));
        
        // 测试截取
        System.out.println("\ntruncate(\"Hello World\", 5): " + truncate("Hello World", 5));
        
        // 测试trim
        System.out.println("\ntrim(\"  test  \"): " + trim("  test  "));
        
        // 测试大小写转换
        System.out.println("\ncapitalize(\"hello\"): " + capitalize("hello"));
        System.out.println("uncapitalize(\"Hello\"): " + uncapitalize("Hello"));
        
        // 测试命名转换
        System.out.println("\ntoCamelCase(\"hello_world\", \"_\"): " + toCamelCase("hello_world", "_"));
        System.out.println("toSnakeCase(\"helloWorld\"): " + toSnakeCase("helloWorld"));
        
        // 测试重复
        System.out.println("\nrepeat(\"a\", 5): " + repeat("a", 5));
        
        // 测试填充
        System.out.println("\nleftPad(\"123\", 5, '0'): " + leftPad("123", 5, '0'));
        System.out.println("rightPad(\"123\", 5, '0'): " + rightPad("123", 5, '0'));
        
        // 测试计数
        System.out.println("\ncountOccurrences(\"hello world hello\", \"hello\"): " + countOccurrences("hello world hello", "hello"));
        
        // 测试前缀后缀
        System.out.println("\nstartsWith(\"hello\", \"he\"): " + startsWith("hello", "he"));
        System.out.println("endsWith(\"hello\", \"lo\"): " + endsWith("hello", "lo"));
    }
}