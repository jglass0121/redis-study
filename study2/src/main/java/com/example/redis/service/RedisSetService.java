package com.example.redis.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class RedisSetService {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisSetService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // 1. 좋아요 처리 (중복 클릭 시 자동 무시됨)
    public void addLike(Long postId, Long userId) {
        String key = "post:" + postId + ":likes";
        redisTemplate.opsForSet().add(key, String.valueOf(userId));
    }

    // 2. 두 유저의 공통 친구/팔로워(교집합) 찾기
    public Set<Object> getCommonFollowers(Long userAId, Long userBId) {
        String keyA = "user:" + userAId + ":followers";
        String keyB = "user:" + userBId + ":followers";
        
        // SINTER 명령어: 두 Set의 교집합 반환
        return redisTemplate.opsForSet().intersect(keyA, keyB);
    }
}