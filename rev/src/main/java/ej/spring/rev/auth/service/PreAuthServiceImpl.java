package ej.spring.rev.auth.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import ej.spring.rev.auth.model.PreAuthData;
import ej.spring.rev.redis.RedisService;

@Service
public class PreAuthServiceImpl implements PreAuthService {

    private final RedisService redisService;
    public PreAuthServiceImpl(RedisService redisService) {
        this.redisService = redisService;
    }

    private String key(String preAuthToken) {
        return "preauth:" + preAuthToken;
    }

	@Override
	public String createPreAuth(Long customerId) {
		PreAuthData data = new PreAuthData();
        data.setCustomerId(customerId);
        data.setAttempts(0);
        data.setCreatedAt(LocalDateTime.now());
        String preAuthToken = UUID.randomUUID().toString();
        String key = key(preAuthToken);
        redisService.set(key, data, 300); // 5 minutes TTL
    
        return preAuthToken;
	}

	@Override
	public PreAuthData getPreAuthData(String preAuthToken) {
        if(preAuthToken == null || preAuthToken.isEmpty()) {
            return null;
        }
		return (PreAuthData) redisService.get(key(preAuthToken));
	}

	@Override
	public void deletePreAuth(String preAuthToken) {
		redisService.delete(key(preAuthToken));
	}

	@Override
	public void incrementAttempts(String preAuthToken) {
		PreAuthData data = getPreAuthData(preAuthToken);
        if (data != null) {
            data.setAttempts(data.getAttempts() + 1);
            redisService.set(key(preAuthToken), data, 300); // reset TTL on update
        }
	}

}
