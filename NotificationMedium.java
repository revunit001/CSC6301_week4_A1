/**
 * Defines the behavior required for all notification services.
 *
 * @author Michael W. Smith
 * @version 1.0
 */
public interface NotificationMedium
{
    /**
     * Sends a notification message.
     *
     * @param message the message to send
     */
    void send(String message);
}