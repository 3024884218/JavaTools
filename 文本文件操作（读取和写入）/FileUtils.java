import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * 通用文件操作工具类
 * 支持字符串写入、文件内容读取，默认使用UTF-8编码
 */
public class FileUtils {

    // 私有化构造方法，禁止实例化工具类
    private FileUtils() {}

    /**
     * 覆盖写入字符串到指定文件（文件不存在则创建，存在则覆盖）
     * @param filePath 文件路径（相对路径/绝对路径）
     * @param content  要写入的字符串内容
     * @throws IOException 写入失败时抛出IO异常
     */
    public static void writeStringToFile(String filePath, String content) throws IOException {
        writeStringToFile(filePath, content, false);
    }

    /**
     * 写入字符串到指定文件（支持追加/覆盖）
     * @param filePath 文件路径（相对路径/绝对路径）
     * @param content  要写入的字符串内容
     * @param append   是否追加写入（true=追加，false=覆盖）
     * @throws IOException 写入失败时抛出IO异常
     */
    public static void writeStringToFile(String filePath, String content, boolean append) throws IOException {
        // 校验参数
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("文件路径不能为空");
        }
        if (content == null) {
            content = ""; // 空内容则写入空字符串
        }

        // 使用try-with-resources自动关闭流，避免资源泄漏
        try (FileOutputStream fos = new FileOutputStream(filePath, append);
             OutputStreamWriter osw = new OutputStreamWriter(fos, StandardCharsets.UTF_8);
             BufferedWriter writer = new BufferedWriter(osw)) {

            writer.write(content);
            writer.flush(); // 强制刷入磁盘，确保内容写入
        }
    }

    /**
     * 读取指定文件的全部内容为字符串
     * @param filePath 文件路径（相对路径/绝对路径）
     * @return 文件的全部内容（UTF-8编码）
     * @throws IOException 读取失败时抛出IO异常
     */
    public static String readFileToString(String filePath) throws IOException {
        // 校验参数
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("文件路径不能为空");
        }
        File file = new File(filePath);
        if (!file.exists()) {
            throw new FileNotFoundException("文件不存在：" + filePath);
        }
        if (!file.isFile()) {
            throw new IOException("路径不是文件：" + filePath);
        }

        // 读取文件内容（按行读取，避免大文件内存溢出）
        StringBuilder sb = new StringBuilder();
        try (FileInputStream fis = new FileInputStream(file);
             InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader reader = new BufferedReader(isr)) {

            String line;
            // 逐行读取，保留换行符（如需去除换行符，可去掉 + "\n"）
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
            // 移除最后一个多余的换行符（如果文件非空）
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        return sb.toString();
    }

    // 测试方法（可直接运行验证功能）
    public static void main(String[] args) {
        String testFilePath = "src/test.txt";
        String testContent = "Hello, FileUtils!\n这是测试内容：123456";

        try {
            // 1. 覆盖写入内容到文件
            FileUtils.writeStringToFile(testFilePath, testContent);
            System.out.println("写入成功，内容：\n" + testContent);

            // 2. 追加写入内容
            String appendContent = "\n这是追加的内容";
            FileUtils.writeStringToFile(testFilePath, appendContent, true);
            System.out.println("\n追加内容后，读取文件：");

            // 3. 读取文件内容
            String readContent = FileUtils.readFileToString(testFilePath);
            System.out.println(readContent);

        } catch (IOException e) {
            System.err.println("文件操作失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
}