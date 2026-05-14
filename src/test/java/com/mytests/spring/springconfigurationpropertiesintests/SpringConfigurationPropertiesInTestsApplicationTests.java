package com.mytests.spring.springconfigurationpropertiesintests;

import com.mytests.spring.enabled.TestConfigPropertiesEnabledInTestConfig;
import com.mytests.spring.scanned.TestConfigPropertiesScannedByTestConfig;
import com.mytests.spring.src_scanned.SrcConfigPropsScannedByApp;
import com.mytests.spring.src_scanned.TestConfigPropsScannedByApp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
// no gutter for `@ConfigurationPropertiesScan` - fixed, but no scanned cp classes are found; also fixed
@ConfigurationPropertiesScan("com.mytests.spring.scanned")
@EnableConfigurationProperties({TestConfigPropertiesEnabledInTestConfig.class,
                                SrcConfigPropsEnabledByTestConfig.class,
                                SpringConfigurationPropertiesInTestsApplicationTests.InnerConfigProps.class})
// class has bean gutter icon now, but it is not a bean actually.
// Also, no gutter actions except diagrams-related work
// FIXED now: no gutter is shown again.
class SpringConfigurationPropertiesInTestsApplicationTests {


    @Autowired // false autowiring error - fixed
    TestConfigPropertiesScannedByTestConfig testConfigPropertiesScannedByTestConfig;
    @Autowired   // false autowiring error - fixed
    SrcConfigPropsEnabledByTestConfig srcConfigPropsEnabledByTestConfig;
    @Autowired // false autowiring error - fixed
    TestConfigPropertiesEnabledInTestConfig testConfigPropertiesEnabledInTestConfig;
    @Autowired // false autowiring error - fixed
    private InnerConfigProps innerConfigProps;
    @Autowired   // ok
    private SrcConfigPropsScannedByApp srcConfigPropsScannedByApp;
    @Autowired   // ok
    private SrcRecordConfigPropEnabledByApp srcRecordConfigPropEnabledByApp;
    @Autowired   // ok
    private SpringConfigurationPropertiesInTestsApplication.SrcInnerRecordConfigPropEnabledByApp srcInnerRecordConfigPropEnabledByApp;
    @Autowired   // ok
    private TestConfigPropsScannedByApp testConfigPropsScannedByApp;

    @Autowired
    ApplicationContext ctx;

    @Autowired(required = false) // should Not be available, but is shown as available
    InnerComponent innerComponent;
    @Autowired // ok
    OuterComponent outerComponent;

    @Test
    void testTestConfigPropsScannedByTest() {
        assertNotNull(testConfigPropertiesScannedByTestConfig);
        assertEquals("from test class scanned by test", testConfigPropertiesScannedByTestConfig.getP1());
    }
    @Test
    void testSrcConfigPropsEnabledByTest() {
        assertNotNull(srcConfigPropsEnabledByTestConfig);
        assertEquals("from src class enabled by test", srcConfigPropsEnabledByTestConfig.getP1());
    }
    @Test
    void testTestConfigPropsEnabledByTest() {
        assertNotNull(testConfigPropertiesEnabledInTestConfig);
        assertEquals("from test class enabled in test", testConfigPropertiesEnabledInTestConfig.getP1());
    }
    @Test
    void testInnerTestConfigPropsEnabledByTest() {
        assertNotNull(innerConfigProps);
        assertEquals("from inner test class enabled in test", innerConfigProps.p1);
    }
    @Test
    void testSrcRecordConfigPropsEnabledByTest() {
        assertNotNull(srcRecordConfigPropEnabledByApp);
        assertEquals("from src class enabled by app", srcRecordConfigPropEnabledByApp.p1());
    }
    @Test
    void  testSrcConfigPropsScannedByApp() {
        assertNotNull(srcConfigPropsScannedByApp);
        assertEquals("from src class scanned by app", srcConfigPropsScannedByApp.getProp1());
    }
    @Test
    void testTestConfigPropsScannedByApp() {
        assertNotNull(testConfigPropsScannedByApp);
        assertEquals("from test class scanned by app",  testConfigPropsScannedByApp.getP1());
    }

    @Test
    void testInnerTestConfigPropsScannedByApp() {
        assertNotNull(srcInnerRecordConfigPropEnabledByApp);
        assertEquals("from inner src class enabled by app", srcInnerRecordConfigPropEnabledByApp.p1());
    }
    @Test
    void testInnerComponent() {
        assertNull(innerComponent);
    }
    @Test
    void testOuterComponent() {
        assertNotNull(outerComponent);
    }

    @Test
    void testApplicationContextBeans() {
        System.out.println("****************");
        for (String name : ctx.getBeanDefinitionNames()) {
            System.out.println(name);
        }
        System.out.println("****************");
        var amount = ctx.getBeansOfType(SpringConfigurationPropertiesInTestsApplicationTests.class).size();
        assertEquals(0, amount);
    }

    // no bean gutter icon - fixed, but the actions don't work:
    // work: navigate to autowired candidates, diagrams
    // doesn't work: navigate to declaration
    // works partially: select in Spring beans - navigation is performed, but the test beans are not shown there (different known issue)
    @ConfigurationProperties("test.test-enabled.inner.props")
    record InnerConfigProps(String p1) {
        // no gutter for configuration property set in the test application.properties 
    }

    // this component is not scanned by the application context and should not be available
    @Component
    static
    class InnerComponent {
    }

}
