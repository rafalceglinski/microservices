package bettercode.edu.pl.emailprocessingservice;

import bettercode.edu.pl.emailprocessingservice.model.EmailSummary;
import bettercode.edu.pl.emailprocessingservice.service.GmailService;
import com.netflix.discovery.EurekaClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

@RestController
@RefreshScope
public class EmailController {


    @Value("${name}")
    private String name;

    private final EurekaClient eurekaClient;
    private final GmailService gmailService;

    public EmailController(EurekaClient eurekaClient, GmailService gmailService) {
        this.eurekaClient = eurekaClient;
        this.gmailService = gmailService;
    }

    @GetMapping("/api/v1/email")
    public ResponseEntity<List<EmailSummary>> getEmail(@RequestHeader("Authorization") String bearerToken) throws GeneralSecurityException, IOException {
        System.out.println("Hello Email Processing and " + name + " info " + eurekaClient.getApplicationInfoManager().getInfo());

        System.out.println("Authorization: " + bearerToken);

        return ResponseEntity.ok(gmailService.fetchRecentEmails(bearerToken));
    }
}
