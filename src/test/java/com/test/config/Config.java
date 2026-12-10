package com.test.config;

import java.io.InputStream;
import java.util.Properties;

/**
 * 读取 src/test/resources/config.properties。
 * 用法：Config.get("base.url") / Config.getInt("timeout")
 */
public class Config {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = Config.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("找不到 config.properties");
            }
            PROPS.load(in);
        } catch (Exception e) {
            throw new RuntimeException("读取配置失败", e);
        }
    }

    public static String get(String key) {
        String value = PROPS.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("配置项缺失: " + key);
        }
        return value.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    /** 取配置，缺失时返回默认值（CI 环境没有本机路径时用） */
    public static String getOrDefault(String key, String defaultValue) {
        String value = PROPS.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        return value.trim();
    }

    public static int getIntOrDefault(String key, int defaultValue) {
        return Integer.parseInt(getOrDefault(key, String.valueOf(defaultValue)));
    }
}
