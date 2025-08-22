package okhttp3.internal.platform;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;

class f extends k {

    /* renamed from: k  reason: collision with root package name */
    private static final int f93931k = 4000;

    /* renamed from: e  reason: collision with root package name */
    private final Class<?> f93932e;

    /* renamed from: f  reason: collision with root package name */
    private final j<Socket> f93933f;

    /* renamed from: g  reason: collision with root package name */
    private final j<Socket> f93934g;

    /* renamed from: h  reason: collision with root package name */
    private final j<Socket> f93935h;

    /* renamed from: i  reason: collision with root package name */
    private final j<Socket> f93936i;

    /* renamed from: j  reason: collision with root package name */
    private final c f93937j = c.b();

    static final class a extends okhttp3.internal.tls.c {

        /* renamed from: a  reason: collision with root package name */
        private final Object f93938a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f93939b;

        a(Object obj, Method method) {
            this.f93938a = obj;
            this.f93939b = method;
        }

        public List<Certificate> a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f93939b.invoke(this.f93938a, new Object[]{(X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str});
            } catch (InvocationTargetException e10) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e10.getMessage());
                sSLPeerUnverifiedException.initCause(e10);
                throw sSLPeerUnverifiedException;
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof a;
        }

        public int hashCode() {
            return 0;
        }
    }

    static final class b implements okhttp3.internal.tls.f {

        /* renamed from: a  reason: collision with root package name */
        private final X509TrustManager f93940a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f93941b;

        b(X509TrustManager x509TrustManager, Method method) {
            this.f93941b = method;
            this.f93940a = x509TrustManager;
        }

        public X509Certificate a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f93941b.invoke(this.f93940a, new Object[]{x509Certificate});
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e10) {
                throw okhttp3.internal.c.b("unable to get issues and signature", e10);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f93940a.equals(bVar.f93940a) && this.f93941b.equals(bVar.f93941b);
        }

        public int hashCode() {
            return this.f93940a.hashCode() + (this.f93941b.hashCode() * 31);
        }
    }

    static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final Method f93942a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f93943b;

        /* renamed from: c  reason: collision with root package name */
        private final Method f93944c;

        c(Method method, Method method2, Method method3) {
            this.f93942a = method;
            this.f93943b = method2;
            this.f93944c = method3;
        }

        static c b() {
            Method method;
            Method method2;
            Method method3;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method2 = cls.getMethod("get", new Class[0]);
                method = cls.getMethod("open", new Class[]{String.class});
                method3 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method2 = null;
                method3 = null;
                method = null;
            }
            return new c(method2, method, method3);
        }

        /* access modifiers changed from: package-private */
        public Object a(String str) {
            Method method = this.f93942a;
            if (method != null) {
                try {
                    Object invoke = method.invoke((Object) null, new Object[0]);
                    this.f93943b.invoke(invoke, new Object[]{str});
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        /* access modifiers changed from: package-private */
        public boolean c(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f93944c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    f(Class<?> cls, j<Socket> jVar, j<Socket> jVar2, j<Socket> jVar3, j<Socket> jVar4) {
        this.f93932e = cls;
        this.f93933f = jVar;
        this.f93934g = jVar2;
        this.f93935h = jVar3;
        this.f93936i = jVar4;
    }

    public static k A() {
        Class<?> cls;
        j jVar;
        j jVar2;
        Class<byte[]> cls2 = byte[].class;
        if (!k.r()) {
            return null;
        }
        try {
            cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
        } catch (ClassNotFoundException unused) {
            try {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        }
        Class<?> cls3 = cls;
        j jVar3 = new j((Class<?>) null, "setUseSessionTickets", Boolean.TYPE);
        j jVar4 = new j((Class<?>) null, "setHostname", String.class);
        if (C()) {
            j jVar5 = new j(cls2, "getAlpnSelectedProtocol", new Class[0]);
            jVar = new j((Class<?>) null, "setAlpnProtocols", cls2);
            jVar2 = jVar5;
        } else {
            jVar2 = null;
            jVar = null;
        }
        return new f(cls3, jVar3, jVar4, jVar2, jVar);
    }

    static int B() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (NoClassDefFoundError unused) {
            return 0;
        }
    }

    private static boolean C() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private boolean y(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.s(str);
        }
    }

    private boolean z(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[]{String.class}).invoke(obj, new Object[]{str})).booleanValue();
        } catch (NoSuchMethodException unused) {
            return y(str, cls, obj);
        }
    }

    public okhttp3.internal.tls.c d(X509TrustManager x509TrustManager) {
        Class<String> cls = String.class;
        try {
            Class<?> cls2 = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new a(cls2.getConstructor(new Class[]{X509TrustManager.class}).newInstance(new Object[]{x509TrustManager}), cls2.getMethod("checkServerTrusted", new Class[]{X509Certificate[].class, cls, cls}));
        } catch (Exception unused) {
            return super.d(x509TrustManager);
        }
    }

    public okhttp3.internal.tls.f e(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", new Class[]{X509Certificate.class});
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.e(x509TrustManager);
        }
    }

    public void h(SSLSocket sSLSocket, String str, List<Protocol> list) throws IOException {
        if (str != null) {
            this.f93933f.e(sSLSocket, Boolean.TRUE);
            this.f93934g.e(sSLSocket, str);
        }
        j<Socket> jVar = this.f93936i;
        if (jVar != null && jVar.g(sSLSocket)) {
            this.f93936i.f(sSLSocket, k.f(list));
        }
    }

    public void i(Socket socket, InetSocketAddress inetSocketAddress, int i10) throws IOException {
        try {
            socket.connect(inetSocketAddress, i10);
        } catch (AssertionError e10) {
            if (okhttp3.internal.c.B(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        } catch (SecurityException e11) {
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e11);
            throw iOException;
        } catch (ClassCastException e12) {
            if (Build.VERSION.SDK_INT == 26) {
                IOException iOException2 = new IOException("Exception in connect");
                iOException2.initCause(e12);
                throw iOException2;
            }
            throw e12;
        }
    }

    public SSLContext o() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalStateException("No TLS provider", e10);
        }
    }

    @Nullable
    public String p(SSLSocket sSLSocket) {
        byte[] bArr;
        j<Socket> jVar = this.f93935h;
        if (jVar == null || !jVar.g(sSLSocket) || (bArr = (byte[]) this.f93935h.f(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, okhttp3.internal.c.f93491j);
    }

    public Object q(String str) {
        return this.f93937j.a(str);
    }

    public boolean s(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return z(str, cls, cls.getMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.s(str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
            throw okhttp3.internal.c.b("unable to determine cleartext support", e10);
        }
    }

    public void u(int i10, String str, @Nullable Throwable th2) {
        int min;
        int i11 = 5;
        if (i10 != 5) {
            i11 = 3;
        }
        if (th2 != null) {
            str = str + 10 + Log.getStackTraceString(th2);
        }
        int length = str.length();
        int i12 = 0;
        while (i12 < length) {
            int indexOf = str.indexOf(10, i12);
            if (indexOf == -1) {
                indexOf = length;
            }
            while (true) {
                min = Math.min(indexOf, i12 + 4000);
                Log.println(i11, "OkHttp", str.substring(i12, min));
                if (min >= indexOf) {
                    break;
                }
                i12 = min;
            }
            i12 = min + 1;
        }
    }

    public void v(String str, Object obj) {
        if (!this.f93937j.c(obj)) {
            u(5, str, (Throwable) null);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public X509TrustManager x(SSLSocketFactory sSLSocketFactory) {
        Object w10 = k.w(sSLSocketFactory, this.f93932e, "sslParameters");
        if (w10 == null) {
            try {
                w10 = k.w(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.x(sSLSocketFactory);
            }
        }
        Class cls = X509TrustManager.class;
        X509TrustManager x509TrustManager = (X509TrustManager) k.w(w10, cls, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) k.w(w10, cls, "trustManager");
    }
}
