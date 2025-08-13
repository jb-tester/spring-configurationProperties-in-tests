package com.mytests.spring.springconfigurationpropertiesintests;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@SpringBootTest
@EnableConfigurationProperties({OuterConfigProperties.class,
                                SrcConfigProps.class,
                                SpringConfigurationPropertiesInTestsApplicationTests.InnerConfigProps.class})
class SpringConfigurationPropertiesInTestsApplicationTests {

    @Autowired   // should be available but isn't
    SrcConfigProps srcConfigProps;
    @Autowired // should be available but isn't
    OuterConfigProperties outerConfigProperties;
    @Autowired // should be available but isn't
    private InnerConfigProps innerConfigProps;
    @Autowired(required = false) // should Not be available but is shown as available
    InnerComponent innerComponent;
    @Autowired // ok
    OuterComponent outerComponent;


    @Test
    void testSrcConfigProps() {
        assertNotNull(srcConfigProps);
    }
    @Test
    void testOuterConfigProps() {
        assertNotNull(outerConfigProperties);
    }
    @Test
    void testInnerConfigProps() {
        assertNotNull(innerConfigProps);
    }
    @Test
    void testInnerComponent() {
        assertNull(innerComponent);
    }
    @Test
    void testOuterComponent() {
        assertNotNull(outerComponent);
    }


    @ConfigurationProperties("inner.test.props")
    record InnerConfigProps(String p1) {}

    @Component
    static
    class InnerComponent {
    }

}
