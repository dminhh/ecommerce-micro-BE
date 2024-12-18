package com.notification.services;
import org.springframework.stereotype.Service;

@Service
public interface INotificationService {
    public void saveNotification(String message);

    public Object getAllNotifications();

    public void deleteNotification(String id);
}
