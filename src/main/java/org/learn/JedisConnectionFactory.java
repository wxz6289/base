package org.learn;

import redis.clients.jedis.ConnectionPoolConfig;
import redis.clients.jedis.DefaultJedisClientConfig;
import redis.clients.jedis.RedisClient;

import java.time.Duration;

/**
 * Jedis 连接工厂 - Jedis 7.x 推荐用法：RedisClient + ConnectionPoolConfig
 */
public class JedisConnectionFactory {
    private static final RedisClient REDIS_CLIENT = createClient();

    private static RedisClient createClient() {
        ConnectionPoolConfig poolConfig = new ConnectionPoolConfig();
        poolConfig.setMaxTotal(10);
        poolConfig.setMaxIdle(6);
        poolConfig.setMinIdle(2);
        poolConfig.setMaxWait(Duration.ofSeconds(2));
        poolConfig.setBlockWhenExhausted(true);
        // ConnectionPoolConfig 已默认开启 testWhileIdle、空闲驱逐等 Redis 友好配置

        DefaultJedisClientConfig clientConfig = DefaultJedisClientConfig.builder()
                .password("redis")
                .database(0)
                .connectionTimeoutMillis(1000)
                .socketTimeoutMillis(2000)
                .build();

        return RedisClient.builder()
                .hostAndPort("localhost", 6380)
                .clientConfig(clientConfig)
                .poolConfig(poolConfig)
                .build();
    }

    public static RedisClient getJedis() {
        return REDIS_CLIENT;
    }
}
