import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 反射工具类
 * 提供Java反射相关的操作
 */
public class ReflectionUtil {
    
    // 私有构造方法，禁止实例化
    private ReflectionUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 创建类的实例
     * @param className 类名
     * @param <T> 实例类型
     * @return 类的实例
     * @throws Exception 反射异常
     */
    @SuppressWarnings("unchecked")
    public static <T> T newInstance(String className) throws Exception {
        Class<?> clazz = Class.forName(className);
        return (T) clazz.newInstance();
    }
    
    /**
     * 创建类的实例
     * @param clazz 类对象
     * @param <T> 实例类型
     * @return 类的实例
     * @throws Exception 反射异常
     */
    @SuppressWarnings("unchecked")
    public static <T> T newInstance(Class<?> clazz) throws Exception {
        return (T) clazz.newInstance();
    }
    
    /**
     * 获取类的所有字段
     * @param clazz 类对象
     * @return 字段列表
     */
    public static List<Field> getAllFields(Class<?> clazz) {
        List<Field> fields = new ArrayList<>();
        while (clazz != null) {
            fields.addAll(List.of(clazz.getDeclaredFields()));
            clazz = clazz.getSuperclass();
        }
        return fields;
    }
    
    /**
     * 获取类的所有方法
     * @param clazz 类对象
     * @return 方法列表
     */
    public static List<Method> getAllMethods(Class<?> clazz) {
        List<Method> methods = new ArrayList<>();
        while (clazz != null) {
            methods.addAll(List.of(clazz.getDeclaredMethods()));
            clazz = clazz.getSuperclass();
        }
        return methods;
    }
    
    /**
     * 获取类的所有构造方法
     * @param clazz 类对象
     * @return 构造方法列表
     */
    public static Constructor<?>[] getConstructors(Class<?> clazz) {
        return clazz.getDeclaredConstructors();
    }
    
    /**
     * 设置字段值
     * @param obj 对象
     * @param fieldName 字段名
     * @param value 字段值
     * @throws Exception 反射异常
     */
    public static void setFieldValue(Object obj, String fieldName, Object value) throws Exception {
        Field field = findField(obj.getClass(), fieldName);
        if (field == null) {
            throw new NoSuchFieldException("字段不存在: " + fieldName);
        }
        field.setAccessible(true);
        field.set(obj, value);
    }
    
    /**
     * 获取字段值
     * @param obj 对象
     * @param fieldName 字段名
     * @param <T> 字段类型
     * @return 字段值
     * @throws Exception 反射异常
     */
    @SuppressWarnings("unchecked")
    public static <T> T getFieldValue(Object obj, String fieldName) throws Exception {
        Field field = findField(obj.getClass(), fieldName);
        if (field == null) {
            throw new NoSuchFieldException("字段不存在: " + fieldName);
        }
        field.setAccessible(true);
        return (T) field.get(obj);
    }
    
    /**
     * 调用方法
     * @param obj 对象
     * @param methodName 方法名
     * @param args 方法参数
     * @param <T> 返回值类型
     * @return 方法返回值
     * @throws Exception 反射异常
     */
    @SuppressWarnings("unchecked")
    public static <T> T invokeMethod(Object obj, String methodName, Object... args) throws Exception {
        Class<?>[] parameterTypes = new Class[args.length];
        for (int i = 0; i < args.length; i++) {
            parameterTypes[i] = args[i].getClass();
        }
        Method method = findMethod(obj.getClass(), methodName, parameterTypes);
        if (method == null) {
            throw new NoSuchMethodException("方法不存在: " + methodName);
        }
        method.setAccessible(true);
        return (T) method.invoke(obj, args);
    }
    
    /**
     * 查找字段
     * @param clazz 类对象
     * @param fieldName 字段名
     * @return 字段对象
     */
    private static Field findField(Class<?> clazz, String fieldName) {
        while (clazz != null) {
            try {
                return clazz.getDeclaredField(fieldName);
            } catch (NoSuchFieldException e) {
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }
    
    /**
     * 查找方法
     * @param clazz 类对象
     * @param methodName 方法名
     * @param parameterTypes 参数类型
     * @return 方法对象
     */
    private static Method findMethod(Class<?> clazz, String methodName, Class<?>[] parameterTypes) {
        while (clazz != null) {
            try {
                return clazz.getDeclaredMethod(methodName, parameterTypes);
            } catch (NoSuchMethodException e) {
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }
    
    /**
     * 获取类的包名
     * @param clazz 类对象
     * @return 包名
     */
    public static String getPackageName(Class<?> clazz) {
        return clazz.getPackage().getName();
    }
    
    /**
     * 获取类的简单名称
     * @param clazz 类对象
     * @return 简单名称
     */
    public static String getSimpleName(Class<?> clazz) {
        return clazz.getSimpleName();
    }
    
    /**
     * 获取类的完整名称
     * @param clazz 类对象
     * @return 完整名称
     */
    public static String getFullName(Class<?> clazz) {
        return clazz.getName();
    }
    
    /**
     * 检查类是否为某个类的子类
     * @param clazz 要检查的类
     * @param superClass 父类
     * @return 是否为子类
     */
    public static boolean isSubclass(Class<?> clazz, Class<?> superClass) {
        return superClass.isAssignableFrom(clazz);
    }
    
    // 测试方法
    public static void main(String[] args) {
        try {
            // 测试创建实例
            TestClass test = newInstance("ReflectionUtil$TestClass");
            System.out.println("创建实例成功: " + test);
            
            // 测试设置字段值
            setFieldValue(test, "name", "Test");
            setFieldValue(test, "age", 20);
            System.out.println("设置字段值成功");
            
            // 测试获取字段值
            String name = getFieldValue(test, "name");
            int age = getFieldValue(test, "age");
            System.out.println("获取字段值: name=" + name + ", age=" + age);
            
            // 测试调用方法
            String result = invokeMethod(test, "sayHello", "World");
            System.out.println("调用方法结果: " + result);
            
            // 测试获取所有字段
            List<Field> fields = getAllFields(test.getClass());
            System.out.println("所有字段:");
            for (Field field : fields) {
                System.out.println("  " + field.getName());
            }
            
            // 测试获取所有方法
            List<Method> methods = getAllMethods(test.getClass());
            System.out.println("所有方法:");
            for (Method method : methods) {
                System.out.println("  " + method.getName());
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // 测试用的内部类
    static class TestClass {
        private String name;
        private int age;
        
        public TestClass() {
        }
        
        public String sayHello(String name) {
            return "Hello, " + name + "! I'm " + this.name + ", age " + age;
        }
    }
}