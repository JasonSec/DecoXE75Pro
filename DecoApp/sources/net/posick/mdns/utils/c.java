package net.posick.mdns.utils;

import java.io.Closeable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f93234a = Logger.getLogger("global");

    public static final void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static Logger b(Class<?> cls, boolean z10) {
        return c(cls.getName(), z10);
    }

    public static Logger c(String str, boolean z10) {
        Logger logger = Logger.getLogger(str);
        logger.setParent(f93234a);
        if (z10) {
            logger.setLevel(Level.FINEST);
        }
        return logger;
    }

    public static Level d(Level level) {
        Logger logger = f93234a;
        Level level2 = logger.getLevel();
        logger.setLevel(Level.FINE);
        return level2;
    }

    public static String e(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return th2.getMessage() + "\nStack Trace:\n" + stringWriter.toString();
    }

    public static String f(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            char charAt = str.charAt(length);
            if (charAt != '.' && !Character.isWhitespace(charAt)) {
                return str.substring(0, length + 1);
            }
        }
        return str;
    }

    public static StringBuilder g(StringBuilder sb2) {
        int length = sb2.length() - 1;
        while (true) {
            if (length >= 0) {
                char charAt = sb2.charAt(length);
                if (charAt != '.' && !Character.isWhitespace(charAt)) {
                    sb2.setLength(length);
                    break;
                }
                length--;
            } else {
                break;
            }
        }
        return sb2;
    }

    public static String h(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        int i10 = 0;
        int i11 = 0;
        for (char c10 : str.toCharArray()) {
            if (c10 == '\\') {
                z10 = true;
                i10 = 2;
                i11 = 0;
            } else {
                if (z10 && i10 < 0) {
                    sb2.append((char) i11);
                    z10 = false;
                }
                if (!z10) {
                    sb2.append(c10);
                } else if (Character.isDigit(c10)) {
                    i11 = (int) (((double) i11) + (((double) (c10 - '0')) * Math.pow(10.0d, (double) i10)));
                }
                i10--;
            }
        }
        return sb2.toString();
    }
}
