package DependencyInversion.good;

public class AlertService {
    NotificationChannel notificationChannel;

    AlertService(NotificationChannel  notificationChannel){
        this.notificationChannel = notificationChannel;

    }

    public void notifyTechnician(String message){
        notificationChannel.send(message);
    }
}
