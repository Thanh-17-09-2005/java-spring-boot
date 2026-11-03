package com.javaweb.utils;

import java.util.Map;

public class MapUtil {
    public static <T> T getObject(Map<String, Object> params, String key, Class<T> tClass) {
        Object obj = params.getOrDefault(key, null);

        if (obj == null || obj.toString().isEmpty()) {
            return null;
        }

        if (tClass == Long.class) {
            return tClass.cast(Long.parseLong(obj.toString()));
        } else if (tClass == Integer.class) {
            return tClass.cast(Integer.parseInt(obj.toString()));
        } else if (tClass == String.class) {
            return tClass.cast(obj.toString());
        }

        return tClass.cast(obj);
    } 
}
