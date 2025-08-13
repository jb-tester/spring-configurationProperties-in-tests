# @ConfigurationProperties classes in the test roots

the classes annotated with `@ConfigurationProperties` are not recognized as beans if they are enabled by some test class
(via the `@EnableConfigurationProperties` or `@ConfigurationPropertiesScan` annotations)
However, the configuration properties defined by these classes are resolved

https://youtrack.jetbrains.com/issue/IDEA-377240/Spring-Boot-ConfigurationProperties-enabled-by-some-test-class-are-not-recognized-as-beans

