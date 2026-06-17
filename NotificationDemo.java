/**
 * Demonstrates the functionality of the Flexible Notification System.
 *
 * This class serves as the program entry point and provides
 * sample usage of the AlertSystem with different notification
 * mediums.
 *
 * @author Michael Smith
 * @version 1.0
 */

public class NotificationDemo
{
    public static void main(String[] args)
    {
        AlertSystem alertSystem =
                new AlertSystem(new EmailService());

        alertSystem.notifyUser(
                "System maintenance begins at 10:00 PM.");

        alertSystem.setMedium(new SMSService());

        alertSystem.notifyUser(
                "Security alert detected at main entrance.");

        alertSystem.displayLog();
    }
}