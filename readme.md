# @ConfigurationProperties classes in the test roots

1. the classes annotated with `@ConfigurationProperties` are not recognized as beans if they are enabled by some test class
(via the `@EnableConfigurationProperties` or `@ConfigurationPropertiesScan` annotations)
However, the configuration properties defined by these classes are resolved

https://youtrack.jetbrains.com/issue/IDEA-377240/Spring-Boot-ConfigurationProperties-enabled-by-some-test-class-are-not-recognized-as-beans

See the test class `com.mytests.spring.springconfigurationpropertiesintests.SpringConfigurationPropertiesInTestsApplicationTests`:
these beans are shown as not available for autowiring.

2. The false `Not registered via @EnableConfigurationProperties, marked as Spring component, or scanned via @ConfigurationPropertiesScan`
error is shown for the `@ConfigurationProperties`-annotated class scanned by test configuration class
   (see `com.mytests.spring.scanned.TestConfigPropertiesScannedByTestConfig`)

3. No gutter icon for `@ConfigurationPropertiesScan` annotation in test class
   (see `com.mytests.spring.springconfigurationpropertiesintests.SpringConfigurationPropertiesInTestsApplicationTests` class)
4. Inner `@ConfigurationProperties` class in test class is not recognized as bean
   (see `com.mytests.spring.springconfigurationpropertiesintests.SpringConfigurationPropertiesInTestsApplicationTests` class)
5. Inner `@ConfigurationProperties` record doesn't have gutter for assigned properties
      (see `com.mytests.spring.springconfigurationpropertiesintests.SpringConfigurationPropertiesInTestsApplication` class)
6. The configuration properties defined in the test CP classes are resolved in the src `application.properties`
