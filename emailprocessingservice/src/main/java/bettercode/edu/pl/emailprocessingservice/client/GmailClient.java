package bettercode.edu.pl.emailprocessingservice.client;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.gmail.Gmail;
import com.google.auth.Credentials;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.OAuth2Credentials;

import java.io.IOException;
import java.security.GeneralSecurityException;

public class GmailClient {

    public static Gmail createGmailClient(String accessToken) throws GeneralSecurityException, IOException {
        return new Gmail.Builder(GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(create(accessToken)))
                .setApplicationName("Email Processing Service")
                .build();
    }

    public static Credentials create(String accessToken) {
        return OAuth2Credentials.create(new AccessToken(accessToken, null));
    }
}
