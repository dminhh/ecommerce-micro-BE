package com.common.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IRedisService {
    String get(String key);
    void save(String key, String value);
    void saveWithTimeLine(String key, String value, long time);
    boolean isKeyALive(String key);
    void delete(String key);
    void saveNotification(String userKey, Object notification) throws JsonProcessingException;
    List<Object>  getAllNotifications(String userKey);
    void deleteNotification(String userKey, Object notification) throws JsonProcessingException;
    void deleteAllNotifications(String userId);
}
