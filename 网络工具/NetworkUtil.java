import java.net.*;
import java.io.*;

/**
 * 网络工具类
 * 提供网络相关的操作
 */
public class NetworkUtil {
    
    // 私有构造方法，禁止实例化
    private NetworkUtil() {
        throw new UnsupportedOperationException("工具类不能实例化");
    }
    
    /**
     * 获取本地IP地址
     * @return 本地IP地址
     */
    public static String getLocalIpAddress() {
        try {
            InetAddress localHost = InetAddress.getLocalHost();
            return localHost.getHostAddress();
        } catch (UnknownHostException e) {
            return "127.0.0.1";
        }
    }
    
    /**
     * 获取主机名
     * @return 主机名
     */
    public static String getHostName() {
        try {
            InetAddress localHost = InetAddress.getLocalHost();
            return localHost.getHostName();
        } catch (UnknownHostException e) {
            return "localhost";
        }
    }
    
    /**
     * 检查网络连接是否可用
     * @return 网络连接是否可用
     */
    public static boolean isNetworkAvailable() {
        try {
            InetAddress address = InetAddress.getByName("www.baidu.com");
            return address.isReachable(3000);
        } catch (IOException e) {
            return false;
        }
    }
    
    /**
     * 检查端口是否被占用
     * @param port 端口号
     * @return 端口是否被占用
     */
    public static boolean isPortOccupied(int port) {
        try (ServerSocket socket = new ServerSocket(port)) {
            return false;
        } catch (IOException e) {
            return true;
        }
    }
    
    /**
     * 获取可用端口
     * @return 可用端口号
     */
    public static int getAvailablePort() {
        try (ServerSocket socket = new ServerSocket(0)) {
            return socket.getLocalPort();
        } catch (IOException e) {
            throw new RuntimeException("无法获取可用端口", e);
        }
    }
    
    /**
     * 发送HTTP GET请求
     * @param urlString URL字符串
     * @return 响应内容
     * @throws IOException IO异常
     */
    public static String sendGetRequest(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            return response.toString();
        } finally {
            connection.disconnect();
        }
    }
    
    /**
     * 发送HTTP POST请求
     * @param urlString URL字符串
     * @param data 请求数据
     * @return 响应内容
     * @throws IOException IO异常
     */
    public static String sendPostRequest(String urlString, String data) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
        connection.setDoOutput(true);
        connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        
        try (OutputStream os = connection.getOutputStream()) {
            os.write(data.getBytes());
            os.flush();
        }
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            return response.toString();
        } finally {
            connection.disconnect();
        }
    }
    
    // 测试方法
    public static void main(String[] args) {
        // 测试获取本地IP地址
        System.out.println("本地IP地址: " + getLocalIpAddress());
        
        // 测试获取主机名
        System.out.println("主机名: " + getHostName());
        
        // 测试网络连接
        System.out.println("网络连接是否可用: " + isNetworkAvailable());
        
        // 测试端口占用
        System.out.println("端口8080是否被占用: " + isPortOccupied(8080));
        
        // 测试获取可用端口
        System.out.println("可用端口: " + getAvailablePort());
        
        // 测试HTTP GET请求
        try {
            String response = sendGetRequest("https://www.baidu.com");
            System.out.println("HTTP GET响应长度: " + response.length());
        } catch (IOException e) {
            System.out.println("HTTP GET请求失败: " + e.getMessage());
        }
    }
}