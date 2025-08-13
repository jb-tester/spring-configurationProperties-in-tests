package com.mytests.spring.springconfigurationpropertiesintests;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("outer.test.props")
class OuterConfigProperties {
   String p1;

    public String getP1() {
        return p1;
    }

    public void setP1(String p1) {
        this.p1 = p1;
    }
}