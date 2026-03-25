import java.security.*;
import java.util.Base64;

/**
 * 加密工具类
 * 提供加密相关的操作
 */
public class CryptoUtil {
    
    // 私有构造方法，禁止实例化
    private CryptoUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 生成MD5哈希值
     * @param input 输入字符串
     * @return MD5哈希值（16进制字符串）
     */
    public static String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5算法不存在", e);
        }
    }
    
    /**
     * 生成SHA-1哈希值
     * @param input 输入字符串
     * @return SHA-1哈希值（16进制字符串）
     */
    public static String sha1(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] bytes = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-1算法不存在", e);
        }
    }
    
    /**
     * 生成SHA-256哈希值
     * @param input 输入字符串
     * @return SHA-256哈希值（16进制字符串）
     */
    public static String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256算法不存在", e);
        }
    }
    
    /**
     * Base64编码
     * @param input 输入字节数组
     * @return Base64编码后的字符串
     */
    public static String base64Encode(byte[] input) {
        return Base64.getEncoder().encodeToString(input);
    }
    
    /**
     * Base64编码
     * @param input 输入字符串
     * @return Base64编码后的字符串
     */
    public static String base64Encode(String input) {
        return Base64.getEncoder().encodeToString(input.getBytes());
    }
    
    /**
     * Base64解码
     * @param input Base64编码的字符串
     * @return 解码后的字节数组
     */
    public static byte[] base64Decode(String input) {
        return Base64.getDecoder().decode(input);
    }
    
    /**
     * Base64解码
     * @param input Base64编码的字符串
     * @return 解码后的字符串
     */
    public static String base64DecodeToString(String input) {
        return new String(Base64.getDecoder().decode(input));
    }
    
    /**
     * 生成随机密钥
     * @param keySize 密钥大小（位）
     * @return 随机密钥
     */
    public static byte[] generateRandomKey(int keySize) {
        SecureRandom random = new SecureRandom();
        byte[] key = new byte[keySize / 8];
        random.nextBytes(key);
        return key;
    }
    
    /**
     * 生成随机盐值
     * @param saltSize 盐值大小（字节）
     * @return 随机盐值
     */
    public static byte[] generateSalt(int saltSize) {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[saltSize];
        random.nextBytes(salt);
        return salt;
    }
    
    // 测试方法
    public static void main(String[] args) {
        String input = "Hello, World!";
        
        // 测试MD5
        System.out.println("MD5: " + md5(input));
        
        // 测试SHA-1
        System.out.println("SHA-1: " + sha1(input));
        
        // 测试SHA-256
        System.out.println("SHA-256: " + sha256(input));
        
        // 测试Base64编码
        String encoded = base64Encode(input);
        System.out.println("Base64编码: " + encoded);
        
        // 测试Base64解码
        String decoded = base64DecodeToString(encoded);
        System.out.println("Base64解码: " + decoded);
        
        // 测试生成随机密钥
        byte[] key = generateRandomKey(256);
        System.out.println("随机密钥: " + base64Encode(key));
        
        // 测试生成随机盐值
        byte[] salt = generateSalt(16);
        System.out.println("随机盐值: " + base64Encode(salt));
    }
}