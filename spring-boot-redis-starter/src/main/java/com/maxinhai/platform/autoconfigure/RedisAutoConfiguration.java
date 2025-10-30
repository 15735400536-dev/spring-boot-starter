package com.maxinhai.platform.autoconfigure;

import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisPassword;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettucePoolingClientConfiguration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

@Configuration
//@ConditionalOnClass(RedisTemplate.class)
@EnableConfigurationProperties(RedisProperties.class)
// 核心：当spring.redis.enable为true时，才启用当前配置类（默认true）
@ConditionalOnProperty(
        prefix = "spring.redis",  // 属性前缀
        name = "enable",          // 属性名
        havingValue = "true",     // 当值为true时生效
        matchIfMissing = true     // 若未配置该属性，默认生效（即默认enable=true）
)
public class RedisAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public RedisConnectionFactory redisConnectionFactory(RedisProperties properties) {
        // 1. 配置Redis服务器连接信息（单机模式）
        RedisStandaloneConfiguration standaloneConfig = new RedisStandaloneConfiguration();
        standaloneConfig.setHostName(properties.getHost()); // 主机地址
        standaloneConfig.setPort(properties.getPort());     // 端口
        standaloneConfig.setDatabase(properties.getDatabase()); // 数据库索引
        // 密码需要转换为RedisPassword类型（避免String直接传入的类型问题）
        standaloneConfig.setPassword(RedisPassword.of(properties.getPassword()));

        // 2. 配置连接池（Lettuce客户端）
        LettucePoolingClientConfiguration.LettucePoolingClientConfigurationBuilder clientConfigBuilder =
                LettucePoolingClientConfiguration.builder()
                        // 命令超时时间（毫秒）
                        .commandTimeout(Duration.ofMillis(properties.getTimeout()));

        // 设置连接池参数（基于RedisProperties中的属性）
        clientConfigBuilder.poolConfig(new GenericObjectPoolConfig<>() {{
            setMaxTotal(properties.getMaxActive()); // 最大连接数
            setMaxIdle(properties.getMaxIdle());     // 最大空闲连接数
            setMinIdle(properties.getMinIdle());     // 最小空闲连接数
            setMaxWaitMillis(properties.getMaxWait()); // 获取连接的最大等待时间（毫秒）
        }});

        // 3. 构建连接工厂（整合服务器配置和连接池配置）
        return new LettuceConnectionFactory(standaloneConfig, clientConfigBuilder.build());
    }

    /**
     * 自定义RedisTemplate，支持String、对象等类型的JSON序列化
     */
    @Bean
    @ConditionalOnMissingBean(name = "redisTemplate")
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);

        // 字符串序列化器（key和hashKey使用）
        StringRedisSerializer stringSerializer = new StringRedisSerializer();
        // JSON序列化器（value和hashValue使用，支持对象自动序列化）
        GenericJackson2JsonRedisSerializer jsonSerializer = new GenericJackson2JsonRedisSerializer();

        // 设置key序列化方式
        template.setKeySerializer(stringSerializer);
        // 设置value序列化方式
        template.setValueSerializer(jsonSerializer);
        // 设置hashKey序列化方式
        template.setHashKeySerializer(stringSerializer);
        // 设置hashValue序列化方式
        template.setHashValueSerializer(jsonSerializer);

        template.afterPropertiesSet();
        return template;
    }

    @Bean
    @ConditionalOnMissingBean
    public StringRedisTemplate stringRedisTemplate(RedisConnectionFactory redisConnectionFactory) {
        StringRedisTemplate template = new StringRedisTemplate();
        template.setConnectionFactory(redisConnectionFactory);
        return template;
    }

}
