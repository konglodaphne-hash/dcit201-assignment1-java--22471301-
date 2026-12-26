package q4;

public class SmsNotification extends Notification implements Schedulable{
    public static final double COST_PER_BLOCK  = 0.05;
    public static  final int BLOCK_SIZE = 160;

    public SmsNotification(String recipient, String messages){
        super(recipient, messages);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }
    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        if (getMessages().isEmpty()) {
            return 0.0;
        }
        int blocks = (int) Math.ceil(getMessages().length() / (double) BLOCK_SIZE);
        return blocks * COST_PER_BLOCK;
    }

    @Override
    public String schedule(String dateTime){
        return String.format("Scheduled Email to %s for %s. ", getRecipient(), dateTime);
    }
}
