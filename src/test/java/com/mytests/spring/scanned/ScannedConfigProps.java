package com.mytests.spring.scanned;

import org.springframework.boot.context.properties.ConfigurationProperties;


@ConfigurationProperties(prefix = "scanned.test.props")
public class ScannedConfigProps {
    String p1;
    public String getP1() {
        return p1;
    }
    public void setP1(String p1) {
        this.p1 = p1;
    }

}
