package org.apache.commons.io;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import java.util.Arrays;
import java.util.Collections;
import static org.junit.Assert.*;

public class JUnitTest {

    // 可选：在每个测试之前执行
    @Before
    public void setUp() {
        System.out.println("开始执行测试方法...");
    }

    // 可选：在每个测试之后执行
    @After
    public void tearDown() {
        System.out.println("测试方法执行完毕。");
    }

    // 测试1: getExtension 正常情况（没有注入缺陷）
    @Test
    public void testGetExtension() {
        // 用例：输入，期望扩展名
        assertEquals("txt", FilenameUtils.getExtension("file.txt"));
        assertEquals("", FilenameUtils.getExtension("noExtension"));
        assertEquals("", FilenameUtils.getExtension(".hidden"));
        assertEquals("java", FilenameUtils.getExtension("a/b/c.java"));
        assertEquals("JPG", FilenameUtils.getExtension("C:\\folder\\image.JPG"));
        assertNull(FilenameUtils.getExtension(null));
    }

    // 测试2: isExtension (Collection版本) - 该测试将暴露我们注入的缺陷（大小写不敏感）
    @Test
    public void testIsExtensionWithCollection_CaseSensitive() {
        // 正确行为应为大小写敏感。由于我们注入了缺陷，以下断言会失败
        assertFalse("JPG 不应匹配 jpg（大小写敏感）",
                FilenameUtils.isExtension("photo.JPG", Arrays.asList("jpg", "png")));

        assertTrue("jpg 应匹配 jpg",
                FilenameUtils.isExtension("photo.jpg", Arrays.asList("jpg", "png")));

        assertFalse("PDF 不应匹配 pdf",
                FilenameUtils.isExtension("doc.PDF", Collections.singletonList("pdf")));

        assertTrue("pdf 应匹配 pdf",
                FilenameUtils.isExtension("doc.pdf", Collections.singletonList("pdf")));

        // null 输入测试
        assertFalse(FilenameUtils.isExtension(null, Arrays.asList("txt")));

        // 无扩展名文件
        assertFalse(FilenameUtils.isExtension("file", Arrays.asList("txt")));

        // 空集合：根据源码，若扩展名集合为空，则判断文件名是否没有扩展名
        assertFalse(FilenameUtils.isExtension("file.txt", Collections.emptyList()));
        assertTrue(FilenameUtils.isExtension("file", Collections.emptyList()));
    }

    // 测试3: 另一个关键方法，例如 normalize（可选，增加覆盖）
    @Test
    public void testNormalize() {
        // normalize 方法没有注入缺陷，用于展示正常通过
        assertEquals("C:/path/to/file", FilenameUtils.normalize("C:\\path\\to\\file"));
        assertEquals("C:/path/file", FilenameUtils.normalize("C:/path/../path/to/../file"));
        assertNull(FilenameUtils.normalize(null));
    }
}