import java.util.Random;

/**
 * 随机数工具类
 * 提供各种随机数生成功能
 */
public class RandomUtil {
    
    private static final Random RANDOM = new Random();
    
    // 私有构造方法，禁止实例化
    private RandomUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 生成[0, 1)之间的随机浮点数
     * @return [0, 1)之间的随机浮点数
     */
    public static double nextDouble() {
        return RANDOM.nextDouble();
    }
    
    /**
     * 生成[0, bound)之间的随机整数
     * @param bound 边界值（不包含）
     * @return [0, bound)之间的随机整数
     */
    public static int nextInt(int bound) {
        return RANDOM.nextInt(bound);
    }
    
    /**
     * 生成[min, max)之间的随机整数
     * @param min 最小值（包含）
     * @param max 最大值（不包含）
     * @return [min, max)之间的随机整数
     */
    public static int nextInt(int min, int max) {
        if (min >= max) {
            throw new IllegalArgumentException("最小值必须小于最大值");
        }
        return min + RANDOM.nextInt(max - min);
    }
    
    /**
     * 生成随机布尔值
     * @return 随机布尔值
     */
    public static boolean nextBoolean() {
        return RANDOM.nextBoolean();
    }
    
    /**
     * 生成随机长整数
     * @return 随机长整数
     */
    public static long nextLong() {
        return RANDOM.nextLong();
    }
    
    /**
     * 生成[min, max)之间的随机长整数
     * @param min 最小值（包含）
     * @param max 最大值（不包含）
     * @return [min, max)之间的随机长整数
     */
    public static long nextLong(long min, long max) {
        if (min >= max) {
            throw new IllegalArgumentException("最小值必须小于最大值");
        }
        return min + (long) (RANDOM.nextDouble() * (max - min));
    }
    
    /**
     * 生成[min, max)之间的随机浮点数
     * @param min 最小值（包含）
     * @param max 最大值（不包含）
     * @return [min, max)之间的随机浮点数
     */
    public static double nextDouble(double min, double max) {
        if (min >= max) {
            throw new IllegalArgumentException("最小值必须小于最大值");
        }
        return min + RANDOM.nextDouble() * (max - min);
    }
    
    /**
     * 生成指定长度的随机字符串
     * @param length 字符串长度
     * @return 随机字符串
     */
    public static String randomString(int length) {
        if (length <= 0) {
            return "";
        }
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(RANDOM.nextInt(chars.length())));
        }
        return sb.toString();
    }
    
    /**
     * 生成指定长度的随机数字字符串
     * @param length 字符串长度
     * @return 随机数字字符串
     */
    public static String randomNumberString(int length) {
        if (length <= 0) {
            return "";
        }
        String chars = "0123456789";
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(RANDOM.nextInt(chars.length())));
        }
        return sb.toString();
    }
    
    /**
     * 从数组中随机选择一个元素
     * @param array 数组
     * @param <T> 数组元素类型
     * @return 随机选择的元素
     */
    public static <T> T randomElement(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("数组不能为null或空");
        }
        return array[RANDOM.nextInt(array.length)];
    }
    
    /**
     * 从数组中随机选择指定数量的元素（可重复）
     * @param array 数组
     * @param count 选择数量
     * @param <T> 数组元素类型
     * @return 随机选择的元素数组
     */
    public static <T> T[] randomElements(T[] array, int count) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("数组不能为null或空");
        }
        if (count <= 0) {
            return (T[]) new Object[0];
        }
        @SuppressWarnings("unchecked")
        T[] result = (T[]) new Object[count];
        for (int i = 0; i < count; i++) {
            result[i] = array[RANDOM.nextInt(array.length)];
        }
        return result;
    }
    
    /**
     * 生成随机UUID
     * @return 随机UUID字符串
     */
    public static String randomUUID() {
        return java.util.UUID.randomUUID().toString();
    }
    
    // 测试方法
    public static void main(String[] args) {
        // 测试随机浮点数
        System.out.println("nextDouble(): " + nextDouble());
        
        // 测试随机整数
        System.out.println("nextInt(10): " + nextInt(10));
        System.out.println("nextInt(5, 15): " + nextInt(5, 15));
        
        // 测试随机布尔值
        System.out.println("nextBoolean(): " + nextBoolean());
        
        // 测试随机长整数
        System.out.println("nextLong(): " + nextLong());
        System.out.println("nextLong(100, 200): " + nextLong(100, 200));
        
        // 测试随机浮点数范围
        System.out.println("nextDouble(1.5, 3.5): " + nextDouble(1.5, 3.5));
        
        // 测试随机字符串
        System.out.println("randomString(10): " + randomString(10));
        
        // 测试随机数字字符串
        System.out.println("randomNumberString(6): " + randomNumberString(6));
        
        // 测试随机元素
        String[] array = {"a", "b", "c", "d", "e"};
        System.out.println("randomElement(array): " + randomElement(array));
        
        // 测试随机选择多个元素
        Object[] elements = randomElements(array, 3);
        System.out.print("randomElements(array, 3): [");
        for (int i = 0; i < elements.length; i++) {
            System.out.print(elements[i]);
            if (i < elements.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        
        // 测试随机UUID
        System.out.println("randomUUID(): " + randomUUID());
    }
}