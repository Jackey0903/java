package com.campus.foodexchange.utils;

import com.campus.foodexchange.entity.FoodPost;
import com.campus.foodexchange.entity.SysNotice;

public class AssetUrlUtils {

    private AssetUrlUtils() {
    }

    public static void normalizeNotice(SysNotice notice) {
        if (notice == null) {
            return;
        }
        notice.setImage(normalizeUrl(notice.getImage()));
    }

    public static void normalizePost(FoodPost post) {
        if (post == null) {
            return;
        }
        post.setImages(normalizeUrlList(post.getImages()));
    }

    private static String normalizeUrlList(String value) {
        if (value == null || value.isBlank()) {
            return value;
        }
        String[] parts = value.split(",");
        for (int i = 0; i < parts.length; i++) {
            parts[i] = normalizeUrl(parts[i].trim());
        }
        return String.join(",", parts);
    }

    private static String normalizeUrl(String value) {
        if (value == null || value.isBlank()) {
            return value;
        }
        if (value.startsWith("http://127.0.0.1:5173/demo/") || value.startsWith("http://localhost:5173/demo/")) {
            return value.substring(value.indexOf("/demo/"));
        }
        return value;
    }
}
