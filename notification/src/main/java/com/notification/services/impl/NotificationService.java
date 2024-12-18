package com.notification.services.impl;

import com.notification.dto.NotificationDTO;
import com.notification.services.INotificationService;

import java.util.UUID;

public class NotificationService implements INotificationService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String REDIS_KEY = "notifications";

    @Override
    public void saveNotification(String message) {
        String id = UUID.randomUUID().toString();
        NotificationDTO notification = new NotificationDTO(id, message, String.valueOf(System.currentTimeMillis()));
        redisTemplate.opsForHash().put(REDIS_KEY, id, notification);
    }

    @Override
    public Object getAllNotifications() {
        return redisTemplate.opsForHash().values(REDIS_KEY);
    }

    @Override
    public void deleteNotification(String id) {
        redisTemplate.opsForHash().delete(REDIS_KEY, id);
    }
}
