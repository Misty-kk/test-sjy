package com.Misty;

import org.apache.commons.io.FilenameUtils;
import java.util.Arrays;
import java.util.Collection;

public class MainTest {

    public static void main(String[] args) {
        System.out.println("========== 手动单元测试（不依赖工具）==========\n");

        // ---------- 测试1: getExtension 方法（正常情况）----------
        System.out.println("【测试1】FilenameUtils.getExtension()");
        testGetExtension();

        // ---------- 测试2: isExtension (Collection版本) —— 已注入缺陷 ----------
        System.out.println("\n【测试2】FilenameUtils.isExtension(Collection) - 已注入大小写不敏感缺陷");
        testIsExtensionWithCollection();

        System.out.println("\n========== 手动测试执行完毕 ==========");
    }

    // 测试 getExtension 方法
    private static void testGetExtension() {
        // 测试用例数组：{输入文件名, 期望的扩展名}
        String[][] testCases = {
                {"file.txt", "txt"},
                {"noExtension", ""},       // 无扩展名应返回空字符串
                {".hidden", ""},           // 只有点开头，无扩展名
                {"a/b/c.java", "java"},
                {"C:\\folder\\image.JPG", "JPG"},
                {null, null}               // 根据规范，null输入返回null
        };

        for (String[] tc : testCases) {
            String input = tc[0];
            String expected = tc[1];
            String actual = FilenameUtils.getExtension(input);
            boolean pass = (expected == null && actual == null) || (expected != null && expected.equals(actual));
            System.out.printf("输入: %-20s 期望: %-6s 实际: %-6s %s\n",
                    (input == null ? "null" : "\"" + input + "\""),
                    (expected == null ? "null" : "\"" + expected + "\""),
                    (actual == null ? "null" : "\"" + actual + "\""),
                    pass ? "✓ 通过" : "✗ 失败");
        }
    }

    // 测试 isExtension 方法（Collection版本）- 该版本已注入缺陷：大小写不敏感匹配
    private static void testIsExtensionWithCollection() {
        // 测试用例：{文件名, 扩展名集合, 期望结果（正确行为应为大小写敏感）}
        Object[][] testCases = {
                {"photo.JPG", new String[]{"jpg", "png"}, false},   // 正确应false，因JPG != jpg
                {"photo.jpg", new String[]{"jpg", "png"}, true},
                {"doc.PDF", new String[]{"pdf"}, false},            // 正确应false
                {"doc.pdf", new String[]{"pdf"}, true},
                {null, new String[]{"txt"}, false},
                {"file", new String[]{"txt"}, false},               // 无扩展名
                {"file.txt", new String[]{}, false}                 // 空集合，期望无扩展名时返回true? 根据源码：空集合时判断是否有扩展名
        };

        for (Object[] tc : testCases) {
            String fileName = (String) tc[0];
            String[] extArray = (String[]) tc[1];
            Collection<String> extensions = extArray == null ? null : Arrays.asList(extArray);
            boolean expected = (boolean) tc[2];
            boolean actual = FilenameUtils.isExtension(fileName, extensions);
            boolean pass = (expected == actual);
            System.out.printf("文件: %-12s 扩展名集合: %-15s 期望: %-5s 实际: %-5s %s\n",
                    (fileName == null ? "null" : "\"" + fileName + "\""),
                    (extensions == null ? "null" : extensions.toString()),
                    expected,
                    actual,
                    pass ? "✓ 通过" : "✗ 失败 【缺陷暴露】");
        }
    }
}