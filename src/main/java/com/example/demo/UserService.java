package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // 缓存中存放的 key 前缀
    private static final String CACHE_KEY_PREFIX = "user:";

    public User getUserById(Integer id) {
        // 1. 先从 Redis 中查
        String key = CACHE_KEY_PREFIX + id;
        User user = (User) redisTemplate.opsForValue().get(key);
        if (user != null) {
            System.out.println("从缓存中查到了用户：" + user.getName());
            return user;
        }

        // 2. 缓存中没有，查数据库
        System.out.println("缓存中没有，从数据库查用户：" + id);
        user = userMapper.findById(id);

        // 3. 如果数据库查到了，存入 Redis（缓存有效期可以设置，这里先不设）
        if (user != null) {
            redisTemplate.opsForValue().set(key, user);
        }

        return user;
    }
}