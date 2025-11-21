package bettercode.edu.pl.emailprocessingservice;

import com.netflix.discovery.EurekaClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class EmailController {


    @Value("${name}")
    private String name;

    private final EurekaClient eurekaClient;

    public EmailController(EurekaClient eurekaClient) {
        this.eurekaClient = eurekaClient;
    }

    @GetMapping("/api/v1/email")
    public String getEmail() {
        return "Hello Email Processing and " + name + " info " +
                eurekaClient.getApplicationInfoManager().getInfo();
    }
}
