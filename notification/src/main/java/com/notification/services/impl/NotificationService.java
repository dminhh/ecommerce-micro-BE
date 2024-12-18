package com.notification.services.impl;

import com.common.services.IRedisService;
import com.notification.dto.NotificationDTO;
import com.notification.services.INotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class NotificationService implements INotificationService {

    private static final String REDIS_KEY_PREFIX = "notifications:"; // Prefix cho từng user

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // Lưu thông báo cho người dùng
    @Override
    public void saveNotification(String userId, String message) {
        String id = UUID.randomUUID().toString(); // Tạo ID thông báo
        NotificationDTO notification = new NotificationDTO(id, message, String.valueOf(System.currentTimeMillis()));

        // Key Redis của người dùng
        String userKey = REDIS_KEY_PREFIX + userId;

        // Thêm thông báo vào danh sách của người dùng
        redisTemplate.opsForList().rightPush(userKey, notification);
    }

    // Lấy tất cả thông báo của người dùng
    @Override
    public List<Object> getAllNotifications(String userId) {
        String userKey = REDIS_KEY_PREFIX + userId;

        // Lấy toàn bộ danh sách thông báo
        return redisTemplate.opsForList().range(userKey, 0, -1);
    }

    // Xóa một thông báo cụ thể của người dùng
    @Override
    public void deleteNotification(String userId, String notificationId) {
        String userKey = REDIS_KEY_PREFIX + userId;

        // Lấy tất cả thông báo
        List<Object> notifications = redisTemplate.opsForList().range(userKey, 0, -1);

        // Tìm thông báo cần xóa
        if (notifications != null) {
            for (Object obj : notifications) {
                if (obj instanceof NotificationDTO) {
                    NotificationDTO notification = (NotificationDTO) obj;

                    if (notification.getId().equals(notificationId)) {
                        // Xóa thông báo cụ thể
                        redisTemplate.opsForList().remove(userKey, 1, notification);
                        break;
                    }
                }
            }
        }
    }

    // Xóa toàn bộ thông báo của người dùng
    @Override
    public void deleteAllNotifications(String userId) {
        String userKey = REDIS_KEY_PREFIX + userId;

        // Xóa danh sách thông báo của người dùng
        redisTemplate.delete(userKey);
    }
}
