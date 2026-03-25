/**
 * 数学工具类
 * 提供数学相关的操作
 */
public class MathUtil {
    
    // 私有构造方法，禁止实例化
    private MathUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 计算两个数的最大公约数
     * @param a 第一个数
     * @param b 第二个数
     * @return 最大公约数
     */
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    /**
     * 计算两个数的最小公倍数
     * @param a 第一个数
     * @param b 第二个数
     * @return 最小公倍数
     */
    public static int lcm(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return Math.abs(a * b) / gcd(a, b);
    }
    
    /**
     * 计算阶乘
     * @param n 非负整数
     * @return n的阶乘
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("阶乘参数不能为负数");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    /**
     * 计算斐波那契数列的第n项
     * @param n 项数（从0开始）
     * @return 斐波那契数列的第n项
     */
    public static long fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("参数不能为负数");
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }
    
    /**
     * 检查一个数是否为质数
     * @param n 要检查的数
     * @return 是否为质数
     */
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * 计算平方根（使用牛顿迭代法）
     * @param x 非负数
     * @return x的平方根
     */
    public static double sqrt(double x) {
        if (x < 0) {
            throw new IllegalArgumentException("参数不能为负数");
        }
        if (x == 0 || x == 1) {
            return x;
        }
        double guess = x / 2;
        double epsilon = 1e-10;
        while (Math.abs(guess * guess - x) > epsilon) {
            guess = (guess + x / guess) / 2;
        }
        return guess;
    }
    
    /**
     * 计算幂（使用快速幂算法）
     * @param base 底数
     * @param exponent 指数
     * @return base的exponent次幂
     */
    public static double power(double base, int exponent) {
        if (exponent == 0) {
            return 1;
        }
        if (exponent == 1) {
            return base;
        }
        if (exponent < 0) {
            return 1 / power(base, -exponent);
        }
        double result = 1;
        while (exponent > 0) {
            if (exponent % 2 == 1) {
                result *= base;
            }
            base *= base;
            exponent /= 2;
        }
        return result;
    }
    
    /**
     * 计算绝对值
     * @param x 数值
     * @return x的绝对值
     */
    public static int abs(int x) {
        return x < 0 ? -x : x;
    }
    
    /**
     * 计算绝对值
     * @param x 数值
     * @return x的绝对值
     */
    public static long abs(long x) {
        return x < 0 ? -x : x;
    }
    
    /**
     * 计算绝对值
     * @param x 数值
     * @return x的绝对值
     */
    public static double abs(double x) {
        return x < 0 ? -x : x;
    }
    
    /**
     * 限制数值在指定范围内
     * @param value 要限制的数值
     * @param min 最小值
     * @param max 最大值
     * @return 限制后的数值
     */
    public static int clamp(int value, int min, int max) {
        if (value < min) {
            return min;
        }
        if (value > max) {
            return max;
        }
        return value;
    }
    
    /**
     * 限制数值在指定范围内
     * @param value 要限制的数值
     * @param min 最小值
     * @param max 最大值
     * @return 限制后的数值
     */
    public static double clamp(double value, double min, double max) {
        if (value < min) {
            return min;
        }
        if (value > max) {
            return max;
        }
        return value;
    }
    
    /**
     * 计算数组的平均值
     * @param array 数值数组
     * @return 平均值
     */
    public static double average(double[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("数组不能为null或空");
        }
        double sum = 0;
        for (double value : array) {
            sum += value;
        }
        return sum / array.length;
    }
    
    /**
     * 计算数组的总和
     * @param array 数值数组
     * @return 总和
     */
    public static double sum(double[] array) {
        if (array == null) {
            return 0;
        }
        double sum = 0;
        for (double value : array) {
            sum += value;
        }
        return sum;
    }
    
    // 测试方法
    public static void main(String[] args) {
        // 测试最大公约数
        System.out.println("gcd(12, 18): " + gcd(12, 18));
        
        // 测试最小公倍数
        System.out.println("lcm(12, 18): " + lcm(12, 18));
        
        // 测试阶乘
        System.out.println("factorial(5): " + factorial(5));
        
        // 测试斐波那契数列
        System.out.println("fibonacci(10): " + fibonacci(10));
        
        // 测试质数检查
        System.out.println("isPrime(17): " + isPrime(17));
        System.out.println("isPrime(18): " + isPrime(18));
        
        // 测试平方根
        System.out.println("sqrt(16): " + sqrt(16));
        
        // 测试幂
        System.out.println("power(2, 10): " + power(2, 10));
        
        // 测试绝对值
        System.out.println("abs(-5): " + abs(-5));
        
        // 测试限制范围
        System.out.println("clamp(15, 0, 10): " + clamp(15, 0, 10));
        
        // 测试平均值
        double[] array = {1, 2, 3, 4, 5};
        System.out.println("average(array): " + average(array));
        
        // 测试总和
        System.out.println("sum(array): " + sum(array));
    }
}