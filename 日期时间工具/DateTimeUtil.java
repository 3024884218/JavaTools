import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * 日期时间工具类
 * 提供日期时间的格式化、解析、计算等功能
 */
public class DateTimeUtil {
    
    // 常用日期格式
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String TIME_FORMAT = "HH:mm:ss";
    public static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    
    // 私有构造方法，禁止实例化
    private DateTimeUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 格式化LocalDate为字符串
     * @param date LocalDate对象
     * @param pattern 日期格式
     * @return 格式化后的日期字符串
     */
    public static String formatDate(LocalDate date, String pattern) {
        if (date == null) {
            return null;
        }
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * 格式化LocalDate为默认格式(yyyy-MM-dd)
     * @param date LocalDate对象
     * @return 格式化后的日期字符串
     */
    public static String formatDate(LocalDate date) {
        return formatDate(date, DATE_FORMAT);
    }
    
    /**
     * 格式化LocalTime为字符串
     * @param time LocalTime对象
     * @param pattern 时间格式
     * @return 格式化后的时间字符串
     */
    public static String formatTime(LocalTime time, String pattern) {
        if (time == null) {
            return null;
        }
        return time.format(DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * 格式化LocalTime为默认格式(HH:mm:ss)
     * @param time LocalTime对象
     * @return 格式化后的时间字符串
     */
    public static String formatTime(LocalTime time) {
        return formatTime(time, TIME_FORMAT);
    }
    
    /**
     * 格式化LocalDateTime为字符串
     * @param dateTime LocalDateTime对象
     * @param pattern 日期时间格式
     * @return 格式化后的日期时间字符串
     */
    public static String formatDateTime(LocalDateTime dateTime, String pattern) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * 格式化LocalDateTime为默认格式(yyyy-MM-dd HH:mm:ss)
     * @param dateTime LocalDateTime对象
     * @return 格式化后的日期时间字符串
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        return formatDateTime(dateTime, DATETIME_FORMAT);
    }
    
    /**
     * 解析字符串为LocalDate
     * @param dateStr 日期字符串
     * @param pattern 日期格式
     * @return LocalDate对象
     */
    public static LocalDate parseDate(String dateStr, String pattern) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * 解析默认格式(yyyy-MM-dd)的字符串为LocalDate
     * @param dateStr 日期字符串
     * @return LocalDate对象
     */
    public static LocalDate parseDate(String dateStr) {
        return parseDate(dateStr, DATE_FORMAT);
    }
    
    /**
     * 解析字符串为LocalTime
     * @param timeStr 时间字符串
     * @param pattern 时间格式
     * @return LocalTime对象
     */
    public static LocalTime parseTime(String timeStr, String pattern) {
        if (timeStr == null || timeStr.trim().isEmpty()) {
            return null;
        }
        return LocalTime.parse(timeStr, DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * 解析默认格式(HH:mm:ss)的字符串为LocalTime
     * @param timeStr 时间字符串
     * @return LocalTime对象
     */
    public static LocalTime parseTime(String timeStr) {
        return parseTime(timeStr, TIME_FORMAT);
    }
    
    /**
     * 解析字符串为LocalDateTime
     * @param dateTimeStr 日期时间字符串
     * @param pattern 日期时间格式
     * @return LocalDateTime对象
     */
    public static LocalDateTime parseDateTime(String dateTimeStr, String pattern) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty()) {
            return null;
        }
        return LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * 解析默认格式(yyyy-MM-dd HH:mm:ss)的字符串为LocalDateTime
     * @param dateTimeStr 日期时间字符串
     * @return LocalDateTime对象
     */
    public static LocalDateTime parseDateTime(String dateTimeStr) {
        return parseDateTime(dateTimeStr, DATETIME_FORMAT);
    }
    
    /**
     * 获取当前日期
     * @return 当前LocalDate
     */
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }
    
    /**
     * 获取当前时间
     * @return 当前LocalTime
     */
    public static LocalTime getCurrentTime() {
        return LocalTime.now();
    }
    
    /**
     * 获取当前日期时间
     * @return 当前LocalDateTime
     */
    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }
    
    /**
     * 计算两个日期之间的天数差
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 天数差
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("日期不能为空");
        }
        return ChronoUnit.DAYS.between(startDate, endDate);
    }
    
    /**
     * 计算两个日期时间之间的小时差
     * @param startDateTime 开始日期时间
     * @param endDateTime 结束日期时间
     * @return 小时差
     */
    public static long hoursBetween(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            throw new IllegalArgumentException("日期时间不能为空");
        }
        return ChronoUnit.HOURS.between(startDateTime, endDateTime);
    }
    
    /**
     * 计算两个日期时间之间的分钟差
     * @param startDateTime 开始日期时间
     * @param endDateTime 结束日期时间
     * @return 分钟差
     */
    public static long minutesBetween(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            throw new IllegalArgumentException("日期时间不能为空");
        }
        return ChronoUnit.MINUTES.between(startDateTime, endDateTime);
    }
    
    /**
     * 日期加上指定天数
     * @param date 原始日期
     * @param days 要加的天数
     * @return 新的日期
     */
    public static LocalDate plusDays(LocalDate date, long days) {
        if (date == null) {
            return null;
        }
        return date.plusDays(days);
    }
    
    /**
     * 日期时间加上指定天数
     * @param dateTime 原始日期时间
     * @param days 要加的天数
     * @return 新的日期时间
     */
    public static LocalDateTime plusDays(LocalDateTime dateTime, long days) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.plusDays(days);
    }
    
    /**
     * 日期时间加上指定小时数
     * @param dateTime 原始日期时间
     * @param hours 要加的小时数
     * @return 新的日期时间
     */
    public static LocalDateTime plusHours(LocalDateTime dateTime, long hours) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.plusHours(hours);
    }
    
    /**
     * 日期时间加上指定分钟数
     * @param dateTime 原始日期时间
     * @param minutes 要加的分钟数
     * @return 新的日期时间
     */
    public static LocalDateTime plusMinutes(LocalDateTime dateTime, long minutes) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.plusMinutes(minutes);
    }
    
    // 测试方法
    public static void main(String[] args) {
        // 测试格式化
        LocalDate currentDate = getCurrentDate();
        LocalTime currentTime = getCurrentTime();
        LocalDateTime currentDateTime = getCurrentDateTime();
        
        System.out.println("当前日期: " + formatDate(currentDate));
        System.out.println("当前时间: " + formatTime(currentTime));
        System.out.println("当前日期时间: " + formatDateTime(currentDateTime));
        
        // 测试解析
        String dateStr = "2024-01-01";
        String timeStr = "12:00:00";
        String dateTimeStr = "2024-01-01 12:00:00";
        
        LocalDate parsedDate = parseDate(dateStr);
        LocalTime parsedTime = parseTime(timeStr);
        LocalDateTime parsedDateTime = parseDateTime(dateTimeStr);
        
        System.out.println("解析日期: " + parsedDate);
        System.out.println("解析时间: " + parsedTime);
        System.out.println("解析日期时间: " + parsedDateTime);
        
        // 测试日期计算
        LocalDate startDate = LocalDate.of(2024, 1, 1);
        LocalDate endDate = LocalDate.of(2024, 1, 10);
        System.out.println("天数差: " + daysBetween(startDate, endDate));
        
        // 测试日期时间计算
        LocalDateTime startDateTime = LocalDateTime.of(2024, 1, 1, 10, 0, 0);
        LocalDateTime endDateTime = LocalDateTime.of(2024, 1, 1, 12, 30, 0);
        System.out.println("小时差: " + hoursBetween(startDateTime, endDateTime));
        System.out.println("分钟差: " + minutesBetween(startDateTime, endDateTime));
        
        // 测试日期时间修改
        LocalDateTime modifiedDateTime = plusDays(currentDateTime, 1);
        System.out.println("加1天后: " + formatDateTime(modifiedDateTime));
        
        modifiedDateTime = plusHours(currentDateTime, 2);
        System.out.println("加2小时后: " + formatDateTime(modifiedDateTime));
        
        modifiedDateTime = plusMinutes(currentDateTime, 30);
        System.out.println("加30分钟后: " + formatDateTime(modifiedDateTime));
    }
}