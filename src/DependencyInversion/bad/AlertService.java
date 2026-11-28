package DependencyInversion.bad;

public class AlertService {

    EmailNotificationService emailNotificationService=new EmailNotificationService();

    public void notifyTechnician(String message){
        emailNotificationService.sendEmail(message);
    }
}
