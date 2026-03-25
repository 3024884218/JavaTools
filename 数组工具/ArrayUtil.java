/**
 * 数组工具类
 * 提供数组的各种操作
 */
public class ArrayUtil {
    
    // 私有构造方法，禁止实例化
    private ArrayUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 判断数组是否为null或空
     * @param array 要判断的数组
     * @return 是否为null或空
     */
    public static boolean isEmpty(Object[] array) {
        return array == null || array.length == 0;
    }
    
    /**
     * 判断数组是否不为null且不为空
     * @param array 要判断的数组
     * @return 是否不为null且不为空
     */
    public static boolean isNotEmpty(Object[] array) {
        return !isEmpty(array);
    }
    
    /**
     * 获取数组长度
     * @param array 数组
     * @return 数组长度，null返回0
     */
    public static int length(Object[] array) {
        return array == null ? 0 : array.length;
    }
    
    /**
     * 合并两个数组
     * @param array1 第一个数组
     * @param array2 第二个数组
     * @return 合并后的数组
     */
    public static Object[] merge(Object[] array1, Object[] array2) {
        if (array1 == null) {
            return array2;
        }
        if (array2 == null) {
            return array1;
        }
        Object[] result = new Object[array1.length + array2.length];
        System.arraycopy(array1, 0, result, 0, array1.length);
        System.arraycopy(array2, 0, result, array1.length, array2.length);
        return result;
    }
    
    /**
     * 查找元素在数组中的索引
     * @param array 数组
     * @param element 要查找的元素
     * @return 元素在数组中的索引，未找到返回-1
     */
    public static int indexOf(Object[] array, Object element) {
        if (array == null) {
            return -1;
        }
        for (int i = 0; i < array.length; i++) {
            if (element == null && array[i] == null) {
                return i;
            }
            if (element != null && element.equals(array[i])) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * 检查数组是否包含指定元素
     * @param array 数组
     * @param element 要检查的元素
     * @return 是否包含指定元素
     */
    public static boolean contains(Object[] array, Object element) {
        return indexOf(array, element) != -1;
    }
    
    /**
     * 复制数组
     * @param array 要复制的数组
     * @return 复制后的数组
     */
    public static Object[] copy(Object[] array) {
        if (array == null) {
            return null;
        }
        Object[] copy = new Object[array.length];
        System.arraycopy(array, 0, copy, 0, array.length);
        return copy;
    }
    
    /**
     * 截取数组
     * @param array 原始数组
     * @param start 开始索引（包含）
     * @param end 结束索引（不包含）
     * @return 截取后的数组
     */
    public static Object[] subArray(Object[] array, int start, int end) {
        if (array == null) {
            return null;
        }
        if (start < 0) {
            start = 0;
        }
        if (end > array.length) {
            end = array.length;
        }
        if (start >= end) {
            return new Object[0];
        }
        Object[] result = new Object[end - start];
        System.arraycopy(array, start, result, 0, end - start);
        return result;
    }
    
    /**
     * 数组转字符串
     * @param array 数组
     * @return 数组的字符串表示
     */
    public static String toString(Object[] array) {
        if (array == null) {
            return "null";
        }
        if (array.length == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]);
            if (i < array.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
    
    // 测试方法
    public static void main(String[] args) {
        // 测试判空
        String[] array1 = null;
        String[] array2 = new String[0];
        String[] array3 = new String[]{"a", "b", "c"};
        
        System.out.println("isEmpty(array1): " + isEmpty(array1));
        System.out.println("isEmpty(array2): " + isEmpty(array2));
        System.out.println("isEmpty(array3): " + isEmpty(array3));
        System.out.println("isNotEmpty(array3): " + isNotEmpty(array3));
        
        // 测试长度
        System.out.println("\nlength(array1): " + length(array1));
        System.out.println("length(array3): " + length(array3));
        
        // 测试合并
        String[] array4 = new String[]{"d", "e"};
        Object[] merged = merge(array3, array4);
        System.out.println("\nmerge(array3, array4): " + toString(merged));
        
        // 测试索引
        System.out.println("\nindexOf(array3, \"b\"): " + indexOf(array3, "b"));
        System.out.println("indexOf(array3, \"d\"): " + indexOf(array3, "d"));
        
        // 测试包含
        System.out.println("\ncontains(array3, \"b\"): " + contains(array3, "b"));
        System.out.println("contains(array3, \"d\"): " + contains(array3, "d"));
        
        // 测试复制
        Object[] copied = copy(array3);
        System.out.println("\ncopy(array3): " + toString(copied));
        
        // 测试截取
        Object[] sub = subArray(array3, 1, 3);
        System.out.println("\nsubArray(array3, 1, 3): " + toString(sub));
    }
}