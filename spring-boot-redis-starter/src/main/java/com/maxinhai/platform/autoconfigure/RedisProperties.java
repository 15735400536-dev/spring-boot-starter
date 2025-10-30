package com.maxinhai.platform.autoconfigure;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.redis")
public class RedisProperties {

    /**
     * 开关：控制是否创建Redis相关Bean，默认启用
     */
    private boolean enable = true;

    /**
     * 主机地址
     */
    private String host = "localhost";
    /**
     * 端口
     */
    private int port = 6379;
    /**
     * 密码
     */
    private String password = "123456";
    /**
     * 数据库索引
     */
    private int database = 0;
    /**
     * 命令超时时间（毫秒）
     */
    private int timeout = 2000;
    /**
     * 最大连接数
     */
    private int maxActive = 8;
    /**
     * 最大空闲连接数
     */
    private int maxIdle = 8;
    /**
     * 最小空闲连接数
     */
    private int minIdle = 0;
    /**
     * 获取连接的最大等待时间（毫秒）
     */
    private int maxWait = -1;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getDatabase() {
        return database;
    }

    public void setDatabase(int database) {
        this.database = database;
    }

    public int getTimeout() {
        return timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    public int getMaxActive() {
        return maxActive;
    }

    public void setMaxActive(int maxActive) {
        this.maxActive = maxActive;
    }

    public int getMaxIdle() {
        return maxIdle;
    }

    public void setMaxIdle(int maxIdle) {
        this.maxIdle = maxIdle;
    }

    public int getMinIdle() {
        return minIdle;
    }

    public void setMinIdle(int minIdle) {
        this.minIdle = minIdle;
    }

    public int getMaxWait() {
        return maxWait;
    }

    public void setMaxWait(int maxWait) {
        this.maxWait = maxWait;
    }
}
