package com.example.redis.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RedisListService {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisListService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // 1. 최근 검색어 추가 (최신 데이터가 맨 앞으로 오도록 leftPush)
    public void addRecentSearch(Long userId, String keyword) {
        String key = "user:" + userId + ":searches";
        
        // 왼쪽에 추가 (Stack처럼 사용)
        redisTemplate.opsForList().leftPush(key, keyword);
        
        // 최근 검색어 개수를 최대 5개로 유지 (0~4번 인덱스만 남기고 자르기)
        redisTemplate.opsForList().trim(key, 0, 4);
    }

    // 2. 최근 검색어 목록 전체 조회
    public List<Object> getRecentSearches(Long userId) {
        String key = "user:" + userId + ":searches";
        // 0부터 끝(-1)까지 목록 가져오기
        return redisTemplate.opsForList().range(key, 0, -1);
    }
}