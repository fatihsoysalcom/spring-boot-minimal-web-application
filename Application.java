import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

// This is a Spring Boot application.
// @SpringBootApplication combines @Configuration, @EnableAutoConfiguration, and @ComponentScan.
// It simplifies setup by automatically configuring Spring based on classpath dependencies
// and scanning for components in the current package and sub-packages.
// This single annotation replaces much of the manual configuration (e.g., XML or extensive Java config)
// that would be required in a traditional Spring Framework application to achieve similar functionality.
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        // Spring Boot's main method. It bootstraps the application.
        // This single line handles the initialization of the Spring context,
        // auto-configuration, and starting the embedded web server.
        // In traditional Spring, this would involve more explicit setup of web contexts,
        // DispatcherServlet, and server deployment.
        SpringApplication.run(Application.class, args);
    }
}

// A simple service class.
// In a traditional Spring Framework application, you might define this as a <bean> in XML
// or as a @Bean method in a @Configuration class.
// Spring Boot's @ComponentScan (part of @SpringBootApplication) automatically discovers
// and registers this component as a Spring bean.
@Service
class MyService {
    public String getGreeting() {
        return "Hello from MyService!";
    }
}

// A REST controller.
// In traditional Spring Framework web applications, you would manually configure a DispatcherServlet
// and component scanning for controllers, often in web.xml or a dedicated WebApplicationInitializer.
// Spring Boot automatically configures all of this, including an embedded web server.
@RestController
class MyController {

    private final MyService myService;

    // Dependency Injection: Spring automatically injects an instance of MyService here.
    // This is a fundamental concept of the Spring Framework, promoting loose coupling.
    @Autowired
    public MyController(MyService myService) {
        this.myService = myService;
    }

    // This endpoint demonstrates a simple web application.
    // Spring Boot auto-configures an embedded web server (like Tomcat by default) to run this.
    // In traditional Spring, you'd typically deploy your WAR file to an external application server.
    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot! " + myService.getGreeting();
    }

    @GetMapping("/spring-boot-magic")
    public String springBootMagic() {
        return "This application runs with minimal configuration thanks to Spring Boot's auto-configuration and starters. " +
               "No explicit XML or extensive Java config for web server, component scanning, etc. " +
               "This is the 'Boot' part making 'Spring' easier.";
    }
}