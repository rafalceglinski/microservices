package bettercode.edu.pl.emailprocessingservice.mapper;

import bettercode.edu.pl.emailprocessingservice.model.EmailSummary;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.MessagePartHeader;

public class EmailMapper {

    public static EmailSummary map(Message message) {
        return new EmailSummary(
                message.getId(),
                getHeaderValue(message, "Subject"),
                getHeaderValue(message, "From"),
                getHeaderValue(message, "Date"),
                message.getSnippet()
        );
    }

    private static String getHeaderValue(Message message, String name) {
        return message.getPayload()
                .getHeaders()
                .stream()
                .filter(header -> header.getName().equalsIgnoreCase(name))
                .map(MessagePartHeader::getValue)
                .findFirst()
                .orElse("");
    }

}
