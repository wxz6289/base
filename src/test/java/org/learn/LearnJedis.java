package org.learn;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import redis.clients.jedis.Jedis;

public class LearnJedis {
    Jedis jedis;
    @BeforeEach
    void setUp() {
        jedis = new Jedis("127.0.0.1", 6380);
        jedis.auth("admin","king@king123");
        jedis.select(0);
    }

    @Test
    void testString(){
        String result = jedis.set("user:001", "King");
        System.out.println(result);
        System.out.println(jedis.get("user:001"));
    }

    @Test
    void testList(){
        jedis.lpush("user:001:skill", "java");
        jedis.lpush("user:001:skill", "python");
        jedis.lpush("user:001:skill", "c++");
        System.out.println(jedis.lrange("user:001:skill", 0, -1));
    }

    @Test
    void testSet(){
        jedis.sadd("user:004:skill", "java");
        jedis.sadd("user:004:skill", "python");
        jedis.sadd("user:004:skill", "c++");
        System.out.println(jedis.smembers("user:004:skill"));
        System.out.println(jedis.sismember("user:004:skill", "java"));
    }

    @Test
    void testZSet(){
        jedis.zadd("user:003:skill", 90, "java");
        jedis.zadd("user:003:skill", 80, "python");
        jedis.zadd("user:003:skill", 70, "c++");
        System.out.println(jedis.zrange("user:003:skill", 0, -1));
    }

    @Test
    void testHash(){
        jedis.hset("user:002", "name", "King");
        jedis.hset("user:002", "age", "18");
        jedis.hset("user:002", "sex", "male");
        System.out.println(jedis.hgetAll("user:002"));
    }

    @AfterEach
    void tearDown() {
        if(jedis != null) {
            jedis.close();
        }
    }
}
