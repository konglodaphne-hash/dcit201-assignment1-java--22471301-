package q4;
import java.util.Locale;

public abstract class Notification {
    private  final String recipient;
    private final String messages;


    public Notification(String recipient, String messages){
        this.recipient = recipient;
        this.messages = messages;

    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessages() {
        return messages;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send(){
        if (!isValidRecipient()) {
            return String.format(
                    Locale.US,
                    "[FAILED] %s to %s: Invalid recipient.",
                    getChannel(),
                    recipient
            );
        }
        String preview = messages.length() > 30
                ? messages.substring(0, 30) + "..."
                : messages;

        return String.format(
                Locale.US,
                "[SENT] %s -> %s | \"%s\" | Cost: GHS %.2f",
                getChannel(),
                recipient,
                preview,
                getCost()
        );
    }
}
