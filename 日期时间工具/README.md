# 日期时间工具 (DateTimeUtil)

## 功能描述

`DateTimeUtil` 是一个功能丰富的日期时间工具类，提供了日期时间的格式化、解析、计算等功能，基于 Java 8 的 `java.time` 包实现。

## 核心功能

- **日期时间格式化**：将日期时间对象格式化为指定格式的字符串
- **字符串解析**：将字符串解析为日期时间对象
- **获取当前时间**：获取当前日期、时间、日期时间
- **日期时间计算**：计算两个日期时间之间的差值
- **日期时间修改**：对日期时间进行加减操作

## 方法说明

### 格式化方法

#### `formatDate(LocalDate date, String pattern)`
- **功能**：格式化 LocalDate 为字符串
- **参数**：
  - `date`：LocalDate 对象
  - `pattern`：日期格式
- **返回值**：格式化后的日期字符串

#### `formatDate(LocalDate date)`
- **功能**：格式化 LocalDate 为默认格式(yyyy-MM-dd)
- **参数**：`date`：LocalDate 对象
- **返回值**：格式化后的日期字符串

#### `formatTime(LocalTime time, String pattern)`
- **功能**：格式化 LocalTime 为字符串
- **参数**：
  - `time`：LocalTime 对象
  - `pattern`：时间格式
- **返回值**：格式化后的时间字符串

#### `formatTime(LocalTime time)`
- **功能**：格式化 LocalTime 为默认格式(HH:mm:ss)
- **参数**：`time`：LocalTime 对象
- **返回值**：格式化后的时间字符串

#### `formatDateTime(LocalDateTime dateTime, String pattern)`
- **功能**：格式化 LocalDateTime 为字符串
- **参数**：
  - `dateTime`：LocalDateTime 对象
  - `pattern`：日期时间格式
- **返回值**：格式化后的日期时间字符串

#### `formatDateTime(LocalDateTime dateTime)`
- **功能**：格式化 LocalDateTime 为默认格式(yyyy-MM-dd HH:mm:ss)
- **参数**：`dateTime`：LocalDateTime 对象
- **返回值**：格式化后的日期时间字符串

### 解析方法

#### `parseDate(String dateStr, String pattern)`
- **功能**：解析字符串为 LocalDate
- **参数**：
  - `dateStr`：日期字符串
  - `pattern`：日期格式
- **返回值**：LocalDate 对象

#### `parseDate(String dateStr)`
- **功能**：解析默认格式(yyyy-MM-dd)的字符串为 LocalDate
- **参数**：`dateStr`：日期字符串
- **返回值**：LocalDate 对象

#### `parseTime(String timeStr, String pattern)`
- **功能**：解析字符串为 LocalTime
- **参数**：
  - `timeStr`：时间字符串
  - `pattern`：时间格式
- **返回值**：LocalTime 对象

#### `parseTime(String timeStr)`
- **功能**：解析默认格式(HH:mm:ss)的字符串为 LocalTime
- **参数**：`timeStr`：时间字符串
- **返回值**：LocalTime 对象

#### `parseDateTime(String dateTimeStr, String pattern)`
- **功能**：解析字符串为 LocalDateTime
- **参数**：
  - `dateTimeStr`：日期时间字符串
  - `pattern`：日期时间格式
- **返回值**：LocalDateTime 对象

#### `parseDateTime(String dateTimeStr)`
- **功能**：解析默认格式(yyyy-MM-dd HH:mm:ss)的字符串为 LocalDateTime
- **参数**：`dateTimeStr`：日期时间字符串
- **返回值**：LocalDateTime 对象

### 获取当前时间方法

#### `getCurrentDate()`
- **功能**：获取当前日期
- **参数**：无
- **返回值**：当前 LocalDate

#### `getCurrentTime()`
- **功能**：获取当前时间
- **参数**：无
- **返回值**：当前 LocalTime

#### `getCurrentDateTime()`
- **功能**：获取当前日期时间
- **参数**：无
- **返回值**：当前 LocalDateTime

### 计算方法

#### `daysBetween(LocalDate startDate, LocalDate endDate)`
- **功能**：计算两个日期之间的天数差
- **参数**：
  - `startDate`：开始日期
  - `endDate`：结束日期
- **返回值**：天数差

#### `hoursBetween(LocalDateTime startDateTime, LocalDateTime endDateTime)`
- **功能**：计算两个日期时间之间的小时差
- **参数**：
  - `startDateTime`：开始日期时间
  - `endDateTime`：结束日期时间
- **返回值**：小时差

#### `minutesBetween(LocalDateTime startDateTime, LocalDateTime endDateTime)`
- **功能**：计算两个日期时间之间的分钟差
- **参数**：
  - `startDateTime`：开始日期时间
  - `endDateTime`：结束日期时间
- **返回值**：分钟差

### 修改方法

#### `plusDays(LocalDate date, long days)`
- **功能**：日期加上指定天数
- **参数**：
  - `date`：原始日期
  - `days`：要加的天数
- **返回值**：新的日期

#### `plusDays(LocalDateTime dateTime, long days)`
- **功能**：日期时间加上指定天数
- **参数**：
  - `dateTime`：原始日期时间
  - `days`：要加的天数
- **返回值**：新的日期时间

#### `plusHours(LocalDateTime dateTime, long hours)`
- **功能**：日期时间加上指定小时数
- **参数**：
  - `dateTime`：原始日期时间
  - `hours`：要加的小时数
- **返回值**：新的日期时间

#### `plusMinutes(LocalDateTime dateTime, long minutes)`
- **功能**：日期时间加上指定分钟数
- **参数**：
  - `dateTime`：原始日期时间
  - `minutes`：要加的分钟数
- **返回值**：新的日期时间

## 使用示例

```java
import DateTimeUtil;

public class DateTimeUtilDemo {
    public static void main(String[] args) {
        // 测试格式化
        LocalDate currentDate = DateTimeUtil.getCurrentDate();
        LocalTime currentTime = DateTimeUtil.getCurrentTime();
        LocalDateTime currentDateTime = DateTimeUtil.getCurrentDateTime();
        
        System.out.println("当前日期: " + DateTimeUtil.formatDate(currentDate));
        System.out.println("当前时间: " + DateTimeUtil.formatTime(currentTime));
        System.out.println("当前日期时间: " + DateTimeUtil.formatDateTime(currentDateTime));
        
        // 测试解析
        String dateStr = "2024-01-01";
        String timeStr = "12:00:00";
        String dateTimeStr = "2024-01-01 12:00:00";
        
        LocalDate parsedDate = DateTimeUtil.parseDate(dateStr);
        LocalTime parsedTime = DateTimeUtil.parseTime(timeStr);
        LocalDateTime parsedDateTime = DateTimeUtil.parseDateTime(dateTimeStr);
        
        System.out.println("解析日期: " + parsedDate);
        System.out.println("解析时间: " + parsedTime);
        System.out.println("解析日期时间: " + parsedDateTime);
        
        // 测试日期计算
        LocalDate startDate = LocalDate.of(2024, 1, 1);
        LocalDate endDate = LocalDate.of(2024, 1, 10);
        System.out.println("天数差: " + DateTimeUtil.daysBetween(startDate, endDate));
        
        // 测试日期时间计算
        LocalDateTime startDateTime = LocalDateTime.of(2024, 1, 1, 10, 0, 0);
        LocalDateTime endDateTime = LocalDateTime.of(2024, 1, 1, 12, 30, 0);
        System.out.println("小时差: " + DateTimeUtil.hoursBetween(startDateTime, endDateTime));
        System.out.println("分钟差: " + DateTimeUtil.minutesBetween(startDateTime, endDateTime));
        
        // 测试日期时间修改
        LocalDateTime modifiedDateTime = DateTimeUtil.plusDays(currentDateTime, 1);
        System.out.println("加1天后: " + DateTimeUtil.formatDateTime(modifiedDateTime));
        
        modifiedDateTime = DateTimeUtil.plusHours(currentDateTime, 2);
        System.out.println("加2小时后: " + DateTimeUtil.formatDateTime(modifiedDateTime));
        
        modifiedDateTime = DateTimeUtil.plusMinutes(currentDateTime, 30);
        System.out.println("加30分钟后: " + DateTimeUtil.formatDateTime(modifiedDateTime));
    }
}
```

## 依赖项

- Java 8 或更高版本（使用 java.time 包）

## 注意事项

- 所有解析方法在输入字符串为空时返回 null
- 计算方法在输入参数为 null 时会抛出 IllegalArgumentException
- 修改方法在输入参数为 null 时返回 null

## 技术实现

- 使用 Java 8 的 java.time 包，提供了更现代、更安全的日期时间处理
- 使用 DateTimeFormatter 进行日期时间的格式化和解析
- 使用 ChronoUnit 进行日期时间的计算
- 提供了丰富的重载方法，方便不同场景的使用

## 适用场景

- 需要处理日期时间的应用程序
- 日志记录中的时间戳处理
- 业务逻辑中的时间计算
- 数据导入导出中的日期时间格式转换
- 任何需要处理日期时间的场景