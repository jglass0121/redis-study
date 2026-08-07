package com.example.redis.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RedisHashService {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisHashService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // 1. 객체/프로필 정보 필드별 저장
    public void saveUserProfile(Long userId, String name, String email, int age) {
        String key = "user:" + userId + ":profile";

        redisTemplate.opsForHash().put(key, "name", name);
        redisTemplate.opsForHash().put(key, "email", email);
        redisTemplate.opsForHash().put(key, "age", String.valueOf(age));
    }

    // 2. 특정 필드 단건 조회 및 전체 객체(Map) 조회
    public Map<Object, Object> getUserProfile(Long userId) {
        String key = "user:" + userId + ":profile";

        // 특정 필드만 가져오기
        String email = (String) redisTemplate.opsForHash().get(key, "email");

        // 전체 필드를 Map 형태로 가져오기
        return redisTemplate.opsForHash().entries(key);
    }
}