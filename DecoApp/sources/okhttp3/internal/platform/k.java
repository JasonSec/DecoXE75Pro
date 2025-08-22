package okhttp3.internal.platform;

import io.netty.handler.ssl.SslProtocols;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import okhttp3.internal.tls.a;
import okhttp3.internal.tls.b;
import okhttp3.internal.tls.f;
import okhttp3.z;
import okio.c;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private static final k f93958a = l();

    /* renamed from: b  reason: collision with root package name */
    public static final int f93959b = 4;

    /* renamed from: c  reason: collision with root package name */
    public static final int f93960c = 5;

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f93961d = Logger.getLogger(z.class.getName());

    public static List<String> b(List<Protocol> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Protocol protocol = list.get(i10);
            if (protocol != Protocol.HTTP_1_0) {
                arrayList.add(protocol.toString());
            }
        }
        return arrayList;
    }

    static byte[] f(List<Protocol> list) {
        c cVar = new c();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Protocol protocol = list.get(i10);
            if (protocol != Protocol.HTTP_1_0) {
                cVar.writeByte(protocol.toString().length());
                cVar.M0(protocol.toString());
            }
        }
        return cVar.p2();
    }

    private static k j() {
        k A = e.A();
        if (A != null) {
            return A;
        }
        k A2 = f.A();
        if (A2 != null) {
            return A2;
        }
        throw new NullPointerException("No platform found on Android");
    }

    private static k k() {
        g y10;
        if (t() && (y10 = g.y()) != null) {
            return y10;
        }
        h y11 = h.y();
        if (y11 != null) {
            return y11;
        }
        k y12 = i.y();
        return y12 != null ? y12 : new k();
    }

    private static k l() {
        return r() ? j() : k();
    }

    public static k m() {
        return f93958a;
    }

    public static boolean r() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean t() {
        if ("conscrypt".equals(System.getProperty("okhttp.platform"))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    @Nullable
    static <T> T w(Object obj, Class<T> cls, String str) {
        Object w10;
        Class cls2 = obj.getClass();
        while (true) {
            Class<Object> cls3 = Object.class;
            if (cls2 != cls3) {
                try {
                    Field declaredField = cls2.getDeclaredField(str);
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if (obj2 != null) {
                        if (cls.isInstance(obj2)) {
                            return cls.cast(obj2);
                        }
                    }
                    return null;
                } catch (NoSuchFieldException unused) {
                    cls2 = cls2.getSuperclass();
                } catch (IllegalAccessException unused2) {
                    throw new AssertionError();
                }
            } else if (str.equals("delegate") || (w10 = w(obj, cls3, "delegate")) == null) {
                return null;
            } else {
                return w(w10, cls, str);
            }
        }
    }

    public void a(SSLSocket sSLSocket) {
    }

    public okhttp3.internal.tls.c c(SSLSocketFactory sSLSocketFactory) {
        X509TrustManager x10 = x(sSLSocketFactory);
        if (x10 != null) {
            return d(x10);
        }
        throw new IllegalStateException("Unable to extract the trust manager on " + m() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
    }

    public okhttp3.internal.tls.c d(X509TrustManager x509TrustManager) {
        return new a(e(x509TrustManager));
    }

    public f e(X509TrustManager x509TrustManager) {
        return new b(x509TrustManager.getAcceptedIssuers());
    }

    public void g(SSLSocketFactory sSLSocketFactory) {
    }

    public void h(SSLSocket sSLSocket, @Nullable String str, List<Protocol> list) throws IOException {
    }

    public void i(Socket socket, InetSocketAddress inetSocketAddress, int i10) throws IOException {
        socket.connect(inetSocketAddress, i10);
    }

    public String n() {
        return "OkHttp";
    }

    public SSLContext o() {
        if ("1.7".equals(System.getProperty("java.specification.version"))) {
            try {
                return SSLContext.getInstance(SslProtocols.TLS_v1_2);
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalStateException("No TLS provider", e10);
        }
    }

    @Nullable
    public String p(SSLSocket sSLSocket) {
        return null;
    }

    public Object q(String str) {
        if (f93961d.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean s(String str) {
        return true;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public void u(int i10, String str, @Nullable Throwable th2) {
        f93961d.log(i10 == 5 ? Level.WARNING : Level.INFO, str, th2);
    }

    public void v(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        u(5, str, (Throwable) obj);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public X509TrustManager x(SSLSocketFactory sSLSocketFactory) {
        try {
            Object w10 = w(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), "context");
            if (w10 == null) {
                return null;
            }
            return (X509TrustManager) w(w10, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
