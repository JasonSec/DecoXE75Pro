package io.netty.util.internal;

import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ok.a;

public final class SystemPropertyUtil {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) SystemPropertyUtil.class);

    private SystemPropertyUtil() {
    }

    public static boolean contains(String str) {
        return get(str) != null;
    }

    public static String get(String str) {
        return get(str, (String) null);
    }

    public static String get(final String str, String str2) {
        String str3;
        ObjectUtil.checkNonEmpty(str, "key");
        try {
            str3 = System.getSecurityManager() == null ? System.getProperty(str) : (String) AccessController.doPrivileged(new PrivilegedAction<String>() {
                public String run() {
                    return System.getProperty(str);
                }
            });
        } catch (SecurityException e10) {
            logger.warn("Unable to retrieve a system property '{}'; default values will be used.", str, e10);
            str3 = null;
        }
        return str3 == null ? str2 : str3;
    }

    public static boolean getBoolean(String str, boolean z10) {
        String str2 = get(str);
        if (str2 == null) {
            return z10;
        }
        String lowerCase = str2.trim().toLowerCase();
        if (lowerCase.isEmpty()) {
            return z10;
        }
        if (a.f87262g.equals(lowerCase) || "yes".equals(lowerCase) || TerminalMeta.ANDROID.equals(lowerCase)) {
            return true;
        }
        if (a.f87261f.equals(lowerCase) || SVGParser.f20126t.equals(lowerCase) || "0".equals(lowerCase)) {
            return false;
        }
        logger.warn("Unable to parse the boolean system property '{}':{} - using the default value: {}", str, lowerCase, Boolean.valueOf(z10));
        return z10;
    }

    public static int getInt(String str, int i10) {
        String str2 = get(str);
        if (str2 == null) {
            return i10;
        }
        String trim = str2.trim();
        try {
            return Integer.parseInt(trim);
        } catch (Exception unused) {
            logger.warn("Unable to parse the integer system property '{}':{} - using the default value: {}", str, trim, Integer.valueOf(i10));
            return i10;
        }
    }

    public static long getLong(String str, long j10) {
        String str2 = get(str);
        if (str2 == null) {
            return j10;
        }
        String trim = str2.trim();
        try {
            return Long.parseLong(trim);
        } catch (Exception unused) {
            logger.warn("Unable to parse the long integer system property '{}':{} - using the default value: {}", str, trim, Long.valueOf(j10));
            return j10;
        }
    }
}
