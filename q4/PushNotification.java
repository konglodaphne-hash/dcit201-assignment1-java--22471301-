package q4;

public class PushNotification extends Notification{
    public PushNotification(String recipient, String messages){
        super(recipient, messages);
    }

    @Override
    public String getChannel(){
        return "Push";
    }

    @Override
    public boolean isValidRecipient(){
        String token = getRecipient();
        return token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public double getCost(){
        return 0.0;
    }
}
