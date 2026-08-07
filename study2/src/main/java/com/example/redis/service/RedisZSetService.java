package com.example.redis.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

//Sorted Set
@Service
public class RedisZSetService {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisZSetService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // 1. 게임 점수 등록/갱신
    public void addScore(String username, double score) {
        String key = "game:leaderboard";
        redisTemplate.opsForZSet().add(key, username, score);

        //redisTemplate.opsForZSet().incrementScore(key, username, score);
    }

    // 2. 실시간 검색어 순위 (검색될 때마다 점수 +1 증가)
    public void incrementSearchKeyword(String keyword) {
        String key = "search:ranking";
        // ZINCRBY: 해당 키워드의 점수를 1 증가
        redisTemplate.opsForZSet().incrementScore(key, keyword, 1);
    }

    // 3. Top 10 인기 검색어 조회 (점수 높은 순 / 내림차순)
    public Set<Object> getTop10Keywords() {
        String key = "search:ranking";
        // 0위부터 9위까지 가져오기
        return redisTemplate.opsForZSet().reverseRange(key, 0, 9);
    }
}