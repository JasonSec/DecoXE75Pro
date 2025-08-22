package okhttp3.internal.platform;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import okhttp3.internal.c;

final class h extends k {

    /* renamed from: e  reason: collision with root package name */
    final Method f93945e;

    /* renamed from: f  reason: collision with root package name */
    final Method f93946f;

    h(Method method, Method method2) {
        this.f93945e = method;
        this.f93946f = method2;
    }

    public static h y() {
        try {
            return new h(SSLParameters.class.getMethod("setApplicationProtocols", new Class[]{String[].class}), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public void h(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> b10 = k.b(list);
            this.f93945e.invoke(sSLParameters, new Object[]{b10.toArray(new String[b10.size()])});
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw c.b("unable to set ssl parameters", e10);
        }
    }

    @Nullable
    public String p(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f93946f.invoke(sSLSocket, new Object[0]);
            if (str == null || str.equals("")) {
                return null;
            }
            return str;
        } catch (InvocationTargetException e10) {
            if (e10.getCause() instanceof UnsupportedOperationException) {
                return null;
            }
            throw c.b("failed to get ALPN selected protocol", e10);
        } catch (IllegalAccessException e11) {
            throw c.b("failed to get ALPN selected protocol", e11);
        }
    }

    public X509TrustManager x(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }
}
