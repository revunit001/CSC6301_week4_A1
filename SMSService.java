/**
 * Represents an SMS-based notification service.
 *
 * @author Michael Smith
 * @version 1.0
 */
public class SMSService implements NotificationMedium
{
    /**
     * Sends a message using SMS.
     *
     * @param message the message to send
     */
    @Override
    public void send(String message)
    {
        System.out.println("SMS notification sent: " + message);
    }
}