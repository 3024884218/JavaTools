import java.util.*;

/**
 * 集合工具类
 * 提供集合的各种操作
 */
public class CollectionUtil {
    
    // 私有构造方法，禁止实例化
    private CollectionUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 判断集合是否为null或空
     * @param collection 要判断的集合
     * @return 是否为null或空
     */
    public static boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }
    
    /**
     * 判断集合是否不为null且不为空
     * @param collection 要判断的集合
     * @return 是否不为null且不为空
     */
    public static boolean isNotEmpty(Collection<?> collection) {
        return !isEmpty(collection);
    }
    
    /**
     * 获取集合大小
     * @param collection 集合
     * @return 集合大小，null返回0
     */
    public static int size(Collection<?> collection) {
        return collection == null ? 0 : collection.size();
    }
    
    /**
     * 合并两个集合
     * @param collection1 第一个集合
     * @param collection2 第二个集合
     * @param <T> 集合元素类型
     * @return 合并后的集合
     */
    public static <T> List<T> merge(Collection<T> collection1, Collection<T> collection2) {
        List<T> result = new ArrayList<>();
        if (collection1 != null) {
            result.addAll(collection1);
        }
        if (collection2 != null) {
            result.addAll(collection2);
        }
        return result;
    }
    
    /**
     * 将数组转换为列表
     * @param array 数组
     * @param <T> 数组元素类型
     * @return 转换后的列表
     */
    public static <T> List<T> arrayToList(T[] array) {
        if (array == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(array));
    }
    
    /**
     * 将列表转换为数组
     * @param list 列表
     * @param <T> 列表元素类型
     * @return 转换后的数组
     */
    @SuppressWarnings("unchecked")
    public static <T> T[] listToArray(List<T> list) {
        if (list == null) {
            return (T[]) new Object[0];
        }
        return list.toArray((T[]) new Object[list.size()]);
    }
    
    /**
     * 集合去重
     * @param collection 集合
     * @param <T> 集合元素类型
     * @return 去重后的集合
     */
    public static <T> List<T> distinct(Collection<T> collection) {
        if (collection == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(new HashSet<>(collection));
    }
    
    /**
     * 集合转字符串
     * @param collection 集合
     * @return 集合的字符串表示
     */
    public static String toString(Collection<?> collection) {
        if (collection == null) {
            return "null";
        }
        if (collection.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        int i = 0;
        for (Object item : collection) {
            sb.append(item);
            if (i < collection.size() - 1) {
                sb.append(", ");
            }
            i++;
        }
        sb.append("]");
        return sb.toString();
    }
    
    /**
     * 计算集合中元素出现的次数
     * @param collection 集合
     * @param element 要计算的元素
     * @param <T> 集合元素类型
     * @return 元素出现的次数
     */
    public static <T> int countOccurrences(Collection<T> collection, T element) {
        if (collection == null) {
            return 0;
        }
        int count = 0;
        for (T item : collection) {
            if (element == null && item == null) {
                count++;
            }
            if (element != null && element.equals(item)) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * 集合交集
     * @param collection1 第一个集合
     * @param collection2 第二个集合
     * @param <T> 集合元素类型
     * @return 两个集合的交集
     */
    public static <T> List<T> intersection(Collection<T> collection1, Collection<T> collection2) {
        if (collection1 == null || collection2 == null) {
            return new ArrayList<>();
        }
        List<T> result = new ArrayList<>();
        for (T item : collection1) {
            if (collection2.contains(item)) {
                result.add(item);
            }
        }
        return result;
    }
    
    /**
     * 集合并集
     * @param collection1 第一个集合
     * @param collection2 第二个集合
     * @param <T> 集合元素类型
     * @return 两个集合的并集
     */
    public static <T> List<T> union(Collection<T> collection1, Collection<T> collection2) {
        if (collection1 == null) {
            return collection2 == null ? new ArrayList<>() : new ArrayList<>(collection2);
        }
        if (collection2 == null) {
            return new ArrayList<>(collection1);
        }
        Set<T> set = new HashSet<>(collection1);
        set.addAll(collection2);
        return new ArrayList<>(set);
    }
    
    /**
     * 集合差集（collection1 - collection2）
     * @param collection1 第一个集合
     * @param collection2 第二个集合
     * @param <T> 集合元素类型
     * @return 两个集合的差集
     */
    public static <T> List<T> difference(Collection<T> collection1, Collection<T> collection2) {
        if (collection1 == null) {
            return new ArrayList<>();
        }
        if (collection2 == null) {
            return new ArrayList<>(collection1);
        }
        List<T> result = new ArrayList<>();
        for (T item : collection1) {
            if (!collection2.contains(item)) {
                result.add(item);
            }
        }
        return result;
    }
    
    // 测试方法
    public static void main(String[] args) {
        // 测试判空
        List<String> list1 = null;
        List<String> list2 = new ArrayList<>();
        List<String> list3 = Arrays.asList("a", "b", "c");
        
        System.out.println("isEmpty(list1): " + isEmpty(list1));
        System.out.println("isEmpty(list2): " + isEmpty(list2));
        System.out.println("isEmpty(list3): " + isEmpty(list3));
        System.out.println("isNotEmpty(list3): " + isNotEmpty(list3));
        
        // 测试大小
        System.out.println("\nsize(list1): " + size(list1));
        System.out.println("size(list3): " + size(list3));
        
        // 测试合并
        List<String> list4 = Arrays.asList("d", "e");
        List<String> merged = merge(list3, list4);
        System.out.println("\nmerge(list3, list4): " + toString(merged));
        
        // 测试数组转列表
        String[] array = {"x", "y", "z"};
        List<String> arrayList = arrayToList(array);
        System.out.println("\narrayToList(array): " + toString(arrayList));
        
        // 测试列表转数组
        String[] listArray = listToArray(list3);
        System.out.println("\nlistToArray(list3): " + Arrays.toString(listArray));
        
        // 测试去重
        List<String> listWithDuplicates = Arrays.asList("a", "b", "a", "c", "b");
        List<String> distinctList = distinct(listWithDuplicates);
        System.out.println("\ndistinct(listWithDuplicates): " + toString(distinctList));
        
        // 测试计数
        int count = countOccurrences(listWithDuplicates, "a");
        System.out.println("\ncountOccurrences(listWithDuplicates, \"a\"): " + count);
        
        // 测试交集
        List<String> list5 = Arrays.asList("b", "c", "d");
        List<String> intersection = intersection(list3, list5);
        System.out.println("\nintersection(list3, list5): " + toString(intersection));
        
        // 测试并集
        List<String> union = union(list3, list5);
        System.out.println("\nunion(list3, list5): " + toString(union));
        
        // 测试差集
        List<String> difference = difference(list3, list5);
        System.out.println("\ndifference(list3, list5): " + toString(difference));
    }
}