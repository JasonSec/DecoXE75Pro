package tl;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Properties;
import java.util.StringTokenizer;
import jcifs.context.e;
import ok.a;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f98275a = LoggerFactory.getLogger((Class<?>) f.class);

    public static boolean a(Properties properties, String str, boolean z10) {
        String property = properties.getProperty(str);
        return property != null ? property.toLowerCase().equals(a.f87262g) : z10;
    }

    public static InetAddress b(Properties properties, String str, InetAddress inetAddress) {
        String property = properties.getProperty(str);
        if (property == null) {
            return inetAddress;
        }
        try {
            return InetAddress.getByName(property);
        } catch (UnknownHostException e10) {
            Logger logger = f98275a;
            logger.error("Unknown host " + property, (Throwable) e10);
            return inetAddress;
        }
    }

    public static InetAddress[] c(Properties properties, String str, String str2, InetAddress[] inetAddressArr) {
        String property = properties.getProperty(str);
        if (property == null) {
            return inetAddressArr;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(property, str2);
        int countTokens = stringTokenizer.countTokens();
        InetAddress[] inetAddressArr2 = new InetAddress[countTokens];
        int i10 = 0;
        while (i10 < countTokens) {
            String nextToken = stringTokenizer.nextToken();
            try {
                inetAddressArr2[i10] = InetAddress.getByName(nextToken);
                i10++;
            } catch (UnknownHostException e10) {
                Logger logger = f98275a;
                logger.error("Unknown host " + nextToken, (Throwable) e10);
                return inetAddressArr;
            }
        }
        return inetAddressArr2;
    }

    public static int d(Properties properties, String str) {
        String property = properties.getProperty(str);
        if (property != null) {
            try {
                return Integer.parseInt(property);
            } catch (NumberFormatException e10) {
                f98275a.error("Not a number", (Throwable) e10);
            }
        }
        return -1;
    }

    public static int e(Properties properties, String str, int i10) {
        String property = properties.getProperty(str);
        if (property == null) {
            return i10;
        }
        try {
            return Integer.parseInt(property);
        } catch (NumberFormatException e10) {
            f98275a.error("Not a number", (Throwable) e10);
            return i10;
        }
    }

    public static InetAddress f(Properties properties) {
        String property = properties.getProperty("jcifs.smb.client.laddr");
        if (property == null) {
            return null;
        }
        try {
            return InetAddress.getByName(property);
        } catch (UnknownHostException e10) {
            Logger logger = f98275a;
            logger.error("Ignoring jcifs.smb.client.laddr address: " + property, (Throwable) e10);
            return null;
        }
    }

    public static long g(Properties properties, String str, long j10) {
        String property = properties.getProperty(str);
        if (property == null) {
            return j10;
        }
        try {
            return Long.parseLong(property);
        } catch (NumberFormatException e10) {
            f98275a.error("Not a number", (Throwable) e10);
            return j10;
        }
    }

    public static void h() {
        e.s();
    }
}
