package com.zxys.common.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * 工具类
 *
 * @author fu qiang
 * @date 2025/4/8 0008
 */
public class Utils {
    /**
     * 字符相加并中间加入间隔符
     *
     * @param space   间隔符号
     * @param strings 多个字符串
     * @return 返回
     */
    public static String addStringBySpace(String space, CharSequence... strings) {
        if (strings == null) {
            return null;
        }
        if (space == null) {
            space = "";
        }
        return String.join(space, strings);
    }

    public static String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof UserDetails userDetails) {
                return userDetails.getUsername();
            } else if (principal instanceof String username) {
                // 可能是匿名或已认证的用户名
                return username;
            }
        }
        return null;
    }
}
