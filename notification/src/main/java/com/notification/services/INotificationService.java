package com.notification.services;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface INotificationService {
    public void saveNotification(String userId, String message);

    public List<Object> getAllNotifications(String userId);

    public void deleteNotification(String userId, String notificationId);
    public void deleteAllNotifications(String userId);
}
