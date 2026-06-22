package org.learn;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import redis.clients.jedis.RedisClient;
import java.util.HashMap;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class TestJedisConnectionFactory {
    RedisClient jedis;
    @BeforeEach
    void setUp() {
        jedis = JedisConnectionFactory.getJedis();
    }

    @AfterEach
    void tearDown() {
        if(jedis != null) {
            jedis.close();
        }
    }

    @Test
    void testConnection() {
        assertEquals("PONG", jedis.ping());
        var result = jedis.get("user:001");
        System.out.println(result);
        HashMap<String, String> map = new HashMap<>();
        map.put("name", "King");
        map.put("age", "18");
        map.put("address", "China");
        result = jedis.hmset("user:100", map);
        System.out.println(result);
        var result2 = jedis.hgetAll("user:100");
        System.out.println(result2);
    }
}
