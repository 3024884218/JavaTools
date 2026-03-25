# 反射工具 (ReflectionUtil)

## 功能描述

`ReflectionUtil` 是一个功能丰富的反射工具类，提供了Java反射相关的操作，如创建实例、获取字段、调用方法等。

## 核心功能

- **实例创建**：通过类名或类对象创建实例
- **字段操作**：获取和设置字段值
- **方法调用**：调用对象的方法
- **类信息**：获取类的字段、方法、构造方法等信息

## 方法说明

### 实例创建方法

#### `newInstance(String className)`
- **功能**：创建类的实例
- **参数**：`className`：类名
- **返回值**：类的实例
- **异常**：反射异常

#### `newInstance(Class<?> clazz)`
- **功能**：创建类的实例
- **参数**：`clazz`：类对象
- **返回值**：类的实例
- **异常**：反射异常

### 字段方法

#### `getAllFields(Class<?> clazz)`
- **功能**：获取类的所有字段
- **参数**：`clazz`：类对象
- **返回值**：字段列表

#### `setFieldValue(Object obj, String fieldName, Object value)`
- **功能**：设置字段值
- **参数**：
  - `obj`：对象
  - `fieldName`：字段名
  - `value`：字段值
- **异常**：反射异常

#### `getFieldValue(Object obj, String fieldName)`
- **功能**：获取字段值
- **参数**：
  - `obj`：对象
  - `fieldName`：字段名
- **返回值**：字段值
- **异常**：反射异常

### 方法方法

#### `getAllMethods(Class<?> clazz)`
- **功能**：获取类的所有方法
- **参数**：`clazz`：类对象
- **返回值**：方法列表

#### `invokeMethod(Object obj, String methodName, Object... args)`
- **功能**：调用方法
- **参数**：
  - `obj`：对象
  - `methodName`：方法名
  - `args`：方法参数
- **返回值**：方法返回值
- **异常**：反射异常

### 构造方法方法

#### `getConstructors(Class<?> clazz)`
- **功能**：获取类的所有构造方法
- **参数**：`clazz`：类对象
- **返回值**：构造方法列表

### 类信息方法

#### `getPackageName(Class<?> clazz)`
- **功能**：获取类的包名
- **参数**：`clazz`：类对象
- **返回值**：包名

#### `getSimpleName(Class<?> clazz)`
- **功能**：获取类的简单名称
- **参数**：`clazz`：类对象
- **返回值**：简单名称

#### `getFullName(Class<?> clazz)`
- **功能**：获取类的完整名称
- **参数**：`clazz`：类对象
- **返回值**：完整名称

#### `isSubclass(Class<?> clazz, Class<?> superClass)`
- **功能**：检查类是否为某个类的子类
- **参数**：
  - `clazz`：要检查的类
  - `superClass`：父类
- **返回值**：是否为子类

## 使用示例

```java
import ReflectionUtil;

public class ReflectionUtilDemo {
    public static void main(String[] args) {
        try {
            // 测试创建实例
            TestClass test = ReflectionUtil.newInstance("ReflectionUtil$TestClass");
            System.out.println("创建实例成功: " + test);
            
            // 测试设置字段值
            ReflectionUtil.setFieldValue(test, "name", "Test");
            ReflectionUtil.setFieldValue(test, "age", 20);
            System.out.println("设置字段值成功");
            
            // 测试获取字段值
            String name = ReflectionUtil.getFieldValue(test, "name");
            int age = ReflectionUtil.getFieldValue(test, "age");
            System.out.println("获取字段值: name=" + name + ", age=" + age);
            
            // 测试调用方法
            String result = ReflectionUtil.invokeMethod(test, "sayHello", "World");
            System.out.println("调用方法结果: " + result);
            
            // 测试获取所有字段
            java.util.List<java.lang.reflect.Field> fields = ReflectionUtil.getAllFields(test.getClass());
            System.out.println("所有字段:");
            for (java.lang.reflect.Field field : fields) {
                System.out.println("  " + field.getName());
            }
            
            // 测试获取所有方法
            java.util.List<java.lang.reflect.Method> methods = ReflectionUtil.getAllMethods(test.getClass());
            System.out.println("所有方法:");
            for (java.lang.reflect.Method method : methods) {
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
```

## 依赖项

- Java 标准库（无需额外依赖）

## 注意事项

- 反射操作可能会影响性能，应谨慎使用
- 反射操作可能会破坏封装性，应谨慎使用
- 所有反射方法都可能抛出异常，应进行适当的异常处理

## 技术实现

- 使用 Java 反射 API 实现
- 提供了丰富的方法，方便不同场景的使用
- 所有方法都是静态的，可以直接通过类名调用

## 适用场景

- 需要在运行时动态创建实例的场景
- 需要在运行时动态获取或设置字段值的场景
- 需要在运行时动态调用方法的场景
- 需要获取类的元信息的场景
- 任何需要反射操作的场景