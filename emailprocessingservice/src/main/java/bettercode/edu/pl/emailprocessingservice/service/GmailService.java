package bettercode.edu.pl.emailprocessingservice.service;

import bettercode.edu.pl.emailprocessingservice.client.GmailClient;
import bettercode.edu.pl.emailprocessingservice.mapper.EmailMapper;
import bettercode.edu.pl.emailprocessingservice.model.EmailSummary;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.ListMessagesResponse;
import com.google.api.services.gmail.model.Message;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

@Service
public class GmailService {


    public List<EmailSummary> fetchRecentEmails(String bearerToken) throws GeneralSecurityException, IOException {
        String accessToken = bearerToken.replace("Bearer ", "");

        Gmail gmail = GmailClient.createGmailClient(accessToken);

        ListMessagesResponse response = fetchEmailsMetadata(gmail);

       return response.getMessages()
                .stream()
                .map(msg -> fetchEmailDetails(gmail, msg.getId()))
                .toList();
    }

    private EmailSummary fetchEmailDetails(Gmail gmail, String id) {
        try {
          Message message = gmail.users().messages()
                    .get("me", id)
                    .setFormat("metadata")
                    .setMetadataHeaders(List.of("Subject", "From", "Date"))
                    .execute();

          return EmailMapper.map(message);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static ListMessagesResponse fetchEmailsMetadata(Gmail gmail) throws IOException {
       return gmail.users().messages()
                .list("me")
                .setMaxResults(10L)
                .setQ("is:unread")
                .execute();
    }
}
