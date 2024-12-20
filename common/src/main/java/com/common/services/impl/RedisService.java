package com.common.services.impl;

import com.common.services.IRedisService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@Primary
public class RedisService implements IRedisService {
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    @Override
    public String get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    @Override
    public void save(String key, String value) {
        redisTemplate.opsForValue().set(key, value);
    }

    @Override
    public void saveWithTimeLine(String key, String value, long time) {
        redisTemplate.opsForValue().set(key, value, time, TimeUnit.SECONDS);
    }

    @Override
    public boolean isKeyALive(String key) {
        return get(key) != null;
    }

    @Override
    public void delete(String key) {
        redisTemplate.delete(key);
    }


//    nguyen code
    @Override
    public void saveNotification(String userKey, Object notification) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        redisTemplate.opsForList().rightPush(userKey, objectMapper.writeValueAsString(notification));
    }

    @Override
    public List<Object> getAllNotifications(String userKey) {
        return Collections.singletonList(redisTemplate.opsForList().range(userKey, 0, -1));
    }

    @Override
    public void deleteNotification(String userKey, Object notification) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        // Chuyển đổi notification thành chuỗi JSON
        String notificationString = objectMapper.writeValueAsString(notification);

        // Xóa phần tử từ danh sách
        redisTemplate.opsForList().remove(userKey, 1, notificationString);
//        redisTemplate.opsForList().remove(userKey, 1, notification);
    }

    @Override
    public void deleteAllNotifications(String userKey) {
        redisTemplate.delete(userKey);
    }

}
