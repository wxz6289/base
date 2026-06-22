package org.dianping.utils;

import java.util.regex.Pattern;

public final class RegexUtils {
    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^1([38][0-9]|4[579]|5[0-3,5-9]|6[6]|7[0135678]|9[89])\\d{8}$"
    );

    private RegexUtils() {
    }

    public static boolean isPhoneInvalid(String phone) {
        return phone == null || phone.isBlank() || !PHONE_PATTERN.matcher(phone).matches();
    }
}
