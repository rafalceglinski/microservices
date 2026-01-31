package bettercode.edu.pl.emailprocessingservice.model;

public record EmailSummary(
        String msgId,
        String subject,
        String from,
        String date,
        String snippet
) {}
