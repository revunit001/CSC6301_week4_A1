import java.util.ArrayList;

/**
 * Manages user alerts by delegating notification behavior
 * to a selected NotificationMedium.
 *
 * This class demonstrates composition by storing a
 * NotificationMedium object as a field instead of using inheritance.
 *
 * @author Michael W. Smith
 * @version 1.0
 */
public class AlertSystem
{
    private NotificationMedium medium;
    private ArrayList<String> messageLog;

    /**
     * Creates an AlertSystem with the specified notification medium.
     *
     * @param medium the notification service to use
     */
    public AlertSystem(NotificationMedium medium)
    {
        this.medium = medium;
        this.messageLog = new ArrayList<>();
    }

    /**
     * Changes the notification medium used by the alert system.
     *
     * @param medium the new notification service to use
     */
    public void setMedium(NotificationMedium medium)
    {
        this.medium = medium;
    }

    /**
     * Sends a notification message and stores it in the message log.
     *
     * @param message the message to send and record
     */
    public void notifyUser(String message)
    {
        medium.send(message);
        messageLog.add(message);
    }

    /**
     * Displays all messages sent during the current program session.
     */
    public void displayLog()
    {
        System.out.println();
        System.out.println("Message Log:");

        for (String message : messageLog)
        {
            System.out.println("- " + message);
        }
    }
}