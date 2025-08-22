package okhttp3.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.c0;
import okhttp3.e0;
import okhttp3.u;
import okhttp3.v;
import okhttp3.x;
import okio.ByteString;
import okio.e;
import okio.y;
import okio.z;
import org.xbill.DNS.TTL;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f93482a;

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f93483b = new String[0];

    /* renamed from: c  reason: collision with root package name */
    public static final e0 f93484c;

    /* renamed from: d  reason: collision with root package name */
    public static final c0 f93485d;

    /* renamed from: e  reason: collision with root package name */
    private static final ByteString f93486e = ByteString.decodeHex("efbbbf");

    /* renamed from: f  reason: collision with root package name */
    private static final ByteString f93487f = ByteString.decodeHex("feff");

    /* renamed from: g  reason: collision with root package name */
    private static final ByteString f93488g = ByteString.decodeHex("fffe");

    /* renamed from: h  reason: collision with root package name */
    private static final ByteString f93489h = ByteString.decodeHex("0000ffff");

    /* renamed from: i  reason: collision with root package name */
    private static final ByteString f93490i = ByteString.decodeHex("ffff0000");

    /* renamed from: j  reason: collision with root package name */
    public static final Charset f93491j = Charset.forName("UTF-8");

    /* renamed from: k  reason: collision with root package name */
    public static final Charset f93492k = Charset.forName("ISO-8859-1");

    /* renamed from: l  reason: collision with root package name */
    private static final Charset f93493l = Charset.forName(um.c.f98362d);

    /* renamed from: m  reason: collision with root package name */
    private static final Charset f93494m = Charset.forName(um.c.f98363e);

    /* renamed from: n  reason: collision with root package name */
    private static final Charset f93495n = Charset.forName("UTF-32BE");

    /* renamed from: o  reason: collision with root package name */
    private static final Charset f93496o = Charset.forName("UTF-32LE");

    /* renamed from: p  reason: collision with root package name */
    public static final TimeZone f93497p = TimeZone.getTimeZone("GMT");

    /* renamed from: q  reason: collision with root package name */
    public static final Comparator<String> f93498q = new a();

    /* renamed from: r  reason: collision with root package name */
    private static final Method f93499r;

    /* renamed from: s  reason: collision with root package name */
    private static final Pattern f93500s = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    class a implements Comparator<String> {
        a() {
        }

        /* renamed from: a */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    }

    class b implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f93501a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f93502b;

        b(String str, boolean z10) {
            this.f93501a = str;
            this.f93502b = z10;
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f93501a);
            thread.setDaemon(this.f93502b);
            return thread;
        }
    }

    static {
        Class<Throwable> cls = Throwable.class;
        byte[] bArr = new byte[0];
        f93482a = bArr;
        Method method = null;
        f93484c = e0.r((x) null, bArr);
        f93485d = c0.f((x) null, bArr);
        try {
            method = cls.getDeclaredMethod("addSuppressed", new Class[]{cls});
        } catch (Exception unused) {
        }
        f93499r = method;
    }

    private c() {
    }

    public static String[] A(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                } else if (comparator.compare(str, strArr2[i10]) == 0) {
                    arrayList.add(str);
                    break;
                } else {
                    i10++;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean B(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static boolean C(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (!(strArr == null || strArr2 == null || strArr.length == 0 || strArr2.length == 0)) {
            for (String str : strArr) {
                for (String compare : strArr2) {
                    if (comparator.compare(str, compare) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static X509TrustManager D() {
        try {
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance.init((KeyStore) null);
            TrustManager[] trustManagers = instance.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException e10) {
            throw b("No System TLS", e10);
        }
    }

    public static boolean E(y yVar, int i10, TimeUnit timeUnit) throws IOException {
        long nanoTime = System.nanoTime();
        long d10 = yVar.timeout().f() ? yVar.timeout().d() - nanoTime : Long.MAX_VALUE;
        yVar.timeout().e(Math.min(d10, timeUnit.toNanos((long) i10)) + nanoTime);
        try {
            okio.c cVar = new okio.c();
            while (yVar.J3(cVar, 8192) != -1) {
                cVar.a();
            }
            int i11 = (d10 > Long.MAX_VALUE ? 1 : (d10 == Long.MAX_VALUE ? 0 : -1));
            z timeout = yVar.timeout();
            if (i11 == 0) {
                timeout.a();
                return true;
            }
            timeout.e(nanoTime + d10);
            return true;
        } catch (InterruptedIOException unused) {
            int i12 = (d10 > Long.MAX_VALUE ? 1 : (d10 == Long.MAX_VALUE ? 0 : -1));
            z timeout2 = yVar.timeout();
            if (i12 == 0) {
                timeout2.a();
                return false;
            }
            timeout2.e(nanoTime + d10);
            return false;
        } catch (Throwable th2) {
            int i13 = (d10 > Long.MAX_VALUE ? 1 : (d10 == Long.MAX_VALUE ? 0 : -1));
            z timeout3 = yVar.timeout();
            if (i13 == 0) {
                timeout3.a();
            } else {
                timeout3.e(nanoTime + d10);
            }
            throw th2;
        }
    }

    public static int F(String str, int i10, int i11) {
        while (i10 < i11) {
            char charAt = str.charAt(i10);
            if (charAt != 9 && charAt != 10 && charAt != 12 && charAt != 13 && charAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static int G(String str, int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            char charAt = str.charAt(i12);
            if (charAt != 9 && charAt != 10 && charAt != 12 && charAt != 13 && charAt != ' ') {
                return i12 + 1;
            }
        }
        return i10;
    }

    public static ThreadFactory H(String str, boolean z10) {
        return new b(str, z10);
    }

    public static u I(List<okhttp3.internal.http2.a> list) {
        u.a aVar = new u.a();
        for (okhttp3.internal.http2.a next : list) {
            a.f93480a.b(aVar, next.f93727a.utf8(), next.f93728b.utf8());
        }
        return aVar.h();
    }

    public static String J(String str, int i10, int i11) {
        int F = F(str, i10, i11);
        return str.substring(F, G(str, F, i11));
    }

    public static boolean K(String str) {
        return f93500s.matcher(str).matches();
    }

    public static void a(Throwable th2, Throwable th3) {
        Method method = f93499r;
        if (method != null) {
            try {
                method.invoke(th2, new Object[]{th3});
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    public static AssertionError b(String str, Exception exc) {
        AssertionError assertionError = new AssertionError(str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    public static Charset c(e eVar, Charset charset) throws IOException {
        ByteString byteString = f93486e;
        if (eVar.P0(0, byteString)) {
            eVar.skip((long) byteString.size());
            return f93491j;
        }
        ByteString byteString2 = f93487f;
        if (eVar.P0(0, byteString2)) {
            eVar.skip((long) byteString2.size());
            return f93493l;
        }
        ByteString byteString3 = f93488g;
        if (eVar.P0(0, byteString3)) {
            eVar.skip((long) byteString3.size());
            return f93494m;
        }
        ByteString byteString4 = f93489h;
        if (eVar.P0(0, byteString4)) {
            eVar.skip((long) byteString4.size());
            return f93495n;
        }
        ByteString byteString5 = f93490i;
        if (!eVar.P0(0, byteString5)) {
            return charset;
        }
        eVar.skip((long) byteString5.size());
        return f93496o;
    }

    public static String d(String str) {
        if (str.contains(":")) {
            InetAddress n10 = (!str.startsWith("[") || !str.endsWith("]")) ? n(str, 0, str.length()) : n(str, 1, str.length() - 1);
            if (n10 == null) {
                return null;
            }
            byte[] address = n10.getAddress();
            if (address.length == 16) {
                return z(address);
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + "'");
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (!lowerCase.isEmpty() && !k(lowerCase)) {
                return lowerCase;
            }
            return null;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static int e(String str, long j10, TimeUnit timeUnit) {
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 < 0) {
            throw new IllegalArgumentException(str + " < 0");
        } else if (timeUnit != null) {
            long millis = timeUnit.toMillis(j10);
            if (millis > TTL.MAX_VALUE) {
                throw new IllegalArgumentException(str + " too large.");
            } else if (millis != 0 || i10 <= 0) {
                return (int) millis;
            } else {
                throw new IllegalArgumentException(str + " too small.");
            }
        } else {
            throw new NullPointerException("unit == null");
        }
    }

    public static void f(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static void g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static void h(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static void i(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e10) {
                if (!B(e10)) {
                    throw e10;
                }
            } catch (RuntimeException e11) {
                if (!"bio == null".equals(e11.getMessage())) {
                    throw e11;
                }
            } catch (Exception unused) {
            }
        }
    }

    public static String[] j(String[] strArr, String str) {
        int length = strArr.length + 1;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length - 1] = str;
        return strArr2;
    }

    private static boolean k(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt <= 31 || charAt >= 127 || " #%/:?@[\\]".indexOf(charAt) != -1) {
                return true;
            }
        }
        return false;
    }

    public static int l(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        char c11 = 'a';
        if (c10 < 'a' || c10 > 'f') {
            c11 = 'A';
            if (c10 < 'A' || c10 > 'F') {
                return -1;
            }
        }
        return (c10 - c11) + 10;
    }

    private static boolean m(String str, int i10, int i11, byte[] bArr, int i12) {
        int i13 = i12;
        while (i10 < i11) {
            if (i13 == bArr.length) {
                return false;
            }
            if (i13 != i12) {
                if (str.charAt(i10) != '.') {
                    return false;
                }
                i10++;
            }
            int i14 = i10;
            int i15 = 0;
            while (i14 < i11) {
                char charAt = str.charAt(i14);
                if (charAt < '0' || charAt > '9') {
                    break;
                } else if ((i15 == 0 && i10 != i14) || (i15 = ((i15 * 10) + charAt) - 48) > 255) {
                    return false;
                } else {
                    i14++;
                }
            }
            if (i14 - i10 == 0) {
                return false;
            }
            bArr[i13] = (byte) i15;
            i13++;
            i10 = i14;
        }
        return i13 == i12 + 4;
    }

    @Nullable
    private static InetAddress n(String str, int i10, int i11) {
        byte[] bArr = new byte[16];
        int i12 = 0;
        int i13 = -1;
        int i14 = -1;
        while (true) {
            if (i10 >= i11) {
                break;
            } else if (i12 == 16) {
                return null;
            } else {
                int i15 = i10 + 2;
                if (i15 > i11 || !str.regionMatches(i10, "::", 0, 2)) {
                    if (i12 != 0) {
                        if (str.regionMatches(i10, ":", 0, 1)) {
                            i10++;
                        } else if (!str.regionMatches(i10, com.alibaba.android.arouter.utils.b.f17338h, 0, 1) || !m(str, i14, i11, bArr, i12 - 2)) {
                            return null;
                        } else {
                            i12 += 2;
                        }
                    }
                    i14 = i10;
                } else if (i13 != -1) {
                    return null;
                } else {
                    i12 += 2;
                    i13 = i12;
                    if (i15 == i11) {
                        break;
                    }
                    i14 = i15;
                }
                int i16 = 0;
                i10 = i14;
                while (i10 < i11) {
                    int l10 = l(str.charAt(i10));
                    if (l10 == -1) {
                        break;
                    }
                    i16 = (i16 << 4) + l10;
                    i10++;
                }
                int i17 = i10 - i14;
                if (i17 == 0 || i17 > 4) {
                    return null;
                }
                int i18 = i12 + 1;
                bArr[i12] = (byte) ((i16 >>> 8) & 255);
                i12 = i18 + 1;
                bArr[i18] = (byte) (i16 & 255);
            }
        }
        if (i12 != 16) {
            if (i13 == -1) {
                return null;
            }
            int i19 = i12 - i13;
            System.arraycopy(bArr, i13, bArr, 16 - i19, i19);
            Arrays.fill(bArr, i13, (16 - i12) + i13, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException unused) {
            throw new AssertionError();
        }
    }

    public static int o(String str, int i10, int i11, char c10) {
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static int p(String str, int i10, int i11, String str2) {
        while (i10 < i11) {
            if (str2.indexOf(str.charAt(i10)) != -1) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static boolean q(y yVar, int i10, TimeUnit timeUnit) {
        try {
            return E(yVar, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean r(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static String s(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static String t(v vVar, boolean z10) {
        String str;
        if (vVar.p().contains(":")) {
            str = "[" + vVar.p() + "]";
        } else {
            str = vVar.p();
        }
        if (!z10 && vVar.E() == v.e(vVar.P())) {
            return str;
        }
        return str + ":" + vVar.E();
    }

    public static <T> List<T> u(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <T> List<T> v(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static <K, V> Map<K, V> w(Map<K, V> map) {
        return map.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public static int x(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (comparator.compare(strArr[i10], str) == 0) {
                return i10;
            }
        }
        return -1;
    }

    public static int y(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt <= 31 || charAt >= 127) {
                return i10;
            }
        }
        return -1;
    }

    private static String z(byte[] bArr) {
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < bArr.length) {
            int i14 = i12;
            while (i14 < 16 && bArr[i14] == 0 && bArr[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        okio.c cVar = new okio.c();
        while (i11 < bArr.length) {
            if (i11 == i10) {
                cVar.writeByte(58);
                i11 += i13;
                if (i11 == 16) {
                    cVar.writeByte(58);
                }
            } else {
                if (i11 > 0) {
                    cVar.writeByte(58);
                }
                cVar.X2((long) (((bArr[i11] & 255) << 8) | (bArr[i11 + 1] & 255)));
                i11 += 2;
            }
        }
        return cVar.x3();
    }
}
