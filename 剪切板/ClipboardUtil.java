import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard; // 系统剪贴板类
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;

// 重命名类，避免与系统Clipboard类冲突
public class ClipboardUtil {
    // 复制文本到剪贴板
    public static void copyToClipboard(String text) {
        // 1. 获取系统剪贴板实例
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        // 2. 将文本封装为StringSelection（实现了Transferable接口，剪贴板可识别）
        StringSelection selection = new StringSelection(text);
        // 3. 写入剪贴板（第二个参数是剪贴板所有者，这里传null即可）
        clipboard.setContents(selection, null);
    }

    // 从剪贴板读取文本
    public static String pasteFromClipboard() {
        // 1. 获取系统剪贴板实例
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        try {
            // 2. 读取剪贴板中的文本数据（指定数据类型为文本）
            // 若剪贴板中无文本数据，会抛出UnsupportedFlavorException
            return (String) clipboard.getData(DataFlavor.stringFlavor);
        } catch (UnsupportedFlavorException | IOException e) {
            // 异常处理：打印堆栈信息，返回空字符串
            e.printStackTrace();
            return "";
        }
    }

    // 测试方法：验证复制和粘贴功能
    public static void main(String[] args) {
        // 测试复制
        String testText = "Hello, Clipboard!";
        copyToClipboard(testText);
        System.out.println("已复制文本到剪贴板：" + testText);

        // 测试粘贴
        String pastedText = pasteFromClipboard();
        System.out.println("从剪贴板读取的文本：" + pastedText);
    }
}