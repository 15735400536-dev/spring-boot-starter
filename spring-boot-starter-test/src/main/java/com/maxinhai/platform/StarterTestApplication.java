package com.maxinhai.platform;

import com.maxinhai.platform.handler.RedisHashHandler;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Objects;

@SpringBootApplication
public class StarterTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(StarterTestApplication.class, args);
    }

    @Resource
    private ApplicationContext applicationContext;

    @PostConstruct
    public void getBean() {
//        RedisHashHandler bean = applicationContext.getBean(RedisHashHandler.class);
        Object bean = applicationContext.getBean("RedisHashHandler");
        if(Objects.nonNull(bean)) {
            RedisHashHandler hashHandler = (RedisHashHandler) bean;
            hashHandler.put("person", "name", "张三");
            hashHandler.put("person", "sex", "男");
            hashHandler.put("person", "age", 28);
        } else {
            System.out.println("IOC容器不存在Bean: RedisHashHandler");
        }
    }

}
