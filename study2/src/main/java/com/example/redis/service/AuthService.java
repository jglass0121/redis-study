package com.example.redis.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class AuthService {

    private final RedisTemplate<String, Object> redisTemplate;

    public AuthService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // ==========================================
    // 1. 로그인 (Refresh Token 저장)
    // ==========================================
    public void saveRefreshToken(String userId, String refreshToken) {
        // Key 예시: "session:user123"
        String key = "session:" + userId;
        
        // RefreshToken을 14일 동안 저장
        redisTemplate.opsForValue().set(key, refreshToken, 14, TimeUnit.DAYS);
    }

    // ==========================================
    // 2. 로그아웃 (Access Token을 블랙리스트에 등록)
    // ==========================================
    public void logout(String accessToken, long remainingTimeMillis) {
        // Key 예시: "blacklist:eyJhbGciOiJIUzI1..."
        String key = "blacklist:" + accessToken;

        // AccessToken의 남은 유효시간만큼만 블랙리스트에 보관 (시간 지나면 자동 삭제)
        redisTemplate.opsForValue().set(key, "logout", remainingTimeMillis, TimeUnit.MILLISECONDS);
    }

    // ==========================================
    // 3. 요청 검증 (API 요청이 올 때마다 필터에서 확인)
    // ==========================================
    public boolean isBlacklisted(String accessToken) {
        String key = "blacklist:" + accessToken;
        
        // 블랙리스트 키가 존재하면(true) 사용 불가능한 토큰!
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }
}