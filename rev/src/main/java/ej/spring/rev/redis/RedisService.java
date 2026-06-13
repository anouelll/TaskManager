package ej.spring.rev.redis;

public interface RedisService {

    void set(String key, Object value, long ttlSeconds);
    Object get(String key); 
    void delete(String key);
    

}
