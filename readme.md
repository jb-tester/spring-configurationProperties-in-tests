# @ConfigurationProperties classes in the test roots, enabled by test class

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

4. Inner `@ConfigurationProperties` record doesn't have gutter for assigned properties
      (see `com.mytests.spring.springconfigurationpropertiesintests.SpringConfigurationPropertiesInTestsApplication` class)
   https://youtrack.jetbrains.com/issue/IDEA-387678/Spring-Boot-inner-ConfigurationProperties-record-properties-dont-have-the-gutter-icons

5. The configuration properties defined in the test CP classes are resolved in the src `application.properties`
   https://youtrack.jetbrains.com/issue/IDEA-387679/Spring-Boot-configuration-properties-defined-in-the-test-ConfigurationProperties-should-not-be-available-in-the-src

