package com.example.redis;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisTestService {
    private final RedisTemplate<String, Object> redisTemplate;

    public RedisTestService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }


    public void save(String key, String value) {
        redisTemplate.opsForValue().set(key, value);
    }


    public String get(String key) {
        return (String) redisTemplate.opsForValue().get(key);
    }

    // ttl 설정하며 저장 ( 5분 후 자동삭제 )
    public void saveWithTtl(String key, String value) {
        redisTemplate.opsForValue().set(key, value, 5, TimeUnit.MINUTES);
    }



}
