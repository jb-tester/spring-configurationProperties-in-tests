package com.mytests.spring.scanned;

import org.springframework.boot.context.properties.ConfigurationProperties;

// 'Not registered via @EnableConfigurationProperties, marked as Spring component, or scanned via @ConfigurationPropertiesScan'
// error is shown, though this CP class is scanned by SpringConfigurationPropertiesInTestsApplicationTests class
@ConfigurationProperties(prefix = "test.test-scanned.props")
public class TestConfigPropertiesScannedByTestConfig {
    String p1;
    public String getP1() {
        return p1;
    }
    // gutter is ok
    public void setP1(String p1) {
        this.p1 = p1;
    }

}
