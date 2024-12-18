package com.notification.controllers;

import com.notification.services.impl.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // Tạo thông báo cho một người dùng cụ thể
    @PostMapping("/{userId}")
    public String createNotification(@PathVariable String userId, @RequestBody String message) {
        notificationService.saveNotification(userId, message);
        return "Notification created successfully for user: " + userId;
    }

    // Lấy tất cả thông báo của một người dùng cụ thể
    @GetMapping("/{userId}")
    public List<Object> getNotifications(@PathVariable String userId) {
        return notificationService.getAllNotifications(userId);
    }

    // Xóa một thông báo cụ thể của người dùng
    @DeleteMapping("/{userId}/{id}")
    public String deleteNotification(@PathVariable String userId, @PathVariable String id) {
        notificationService.deleteNotification(userId, id);
        return "Notification with ID: " + id + " deleted successfully for user: " + userId;
    }

    // Xóa tất cả thông báo của một người dùng
    @DeleteMapping("/{userId}")
    public String deleteAllNotifications(@PathVariable String userId) {
        notificationService.deleteAllNotifications(userId);
        return "All notifications deleted successfully for user: " + userId;
    }
}
