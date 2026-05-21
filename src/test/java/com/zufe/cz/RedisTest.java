package com.zufe.cz;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.concurrent.TimeUnit;

@SpringBootTest     //告诉SpringBootTest注解这是一个SpringBoot的测试类，运行时会加载SpringBoot的上下文环境
public class RedisTest {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;   //StringRedisTemplate是SpringDataRedis提供的一个工具类，用于操作Redis中的字符串数据

    @Test
    public void testSet(){
        //往redis中存储一个键值对
        ValueOperations<String, String> operations = stringRedisTemplate.opsForValue();

        operations.set("username", "zhangsan");
        operations.set("id","1",15, TimeUnit.SECONDS);
    }

    @Test
    public void testGet(){
        ValueOperations<String, String> operations = stringRedisTemplate.opsForValue();

        System.out.println(operations.get("username"));
    }
}
