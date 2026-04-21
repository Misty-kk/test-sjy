package com.misty.tests;

import org.apache.commons.io.JUnitTest;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.apache.commons.io.JUnitTest;
// 如果将来还有其他测试类，可以在这里导入

@RunWith(Suite.class)
@Suite.SuiteClasses({
        JUnitTest.class,
        // 可以添加更多测试类，例如：StringUtilsTest.class,
})
public class AllTestsSuite {
    // 这个类不需要任何代码，仅用于注解
}