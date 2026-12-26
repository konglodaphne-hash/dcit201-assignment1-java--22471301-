package q4;

public class EmailNotification extends Notification implements Schedulable{
    public EmailNotification(String recipient, String messages) {
        super(recipient, messages);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String addr = getRecipient();
        int atIndex = addr.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        int dotIndex = addr.indexOf('.', atIndex + 1);
        return dotIndex > atIndex + 1 && dotIndex < addr.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("Scheduled Email to %s for %s.", getRecipient(), dateTime);
    }

}
