package com.amazon.identity.auth.device.endpoint;

import android.text.TextUtils;
import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.endpoint.w;
import com.amazon.identity.auth.device.env.b;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;

public abstract class a<T extends w> {

    /* renamed from: d  reason: collision with root package name */
    public static final int f17781d = 30000;

    /* renamed from: e  reason: collision with root package name */
    public static final int f17782e = 1;

    /* renamed from: f  reason: collision with root package name */
    protected static final String f17783f = "UTF-8";

    /* renamed from: g  reason: collision with root package name */
    private static final String f17784g = "com.amazon.identity.auth.device.endpoint.a";

    /* renamed from: h  reason: collision with root package name */
    private static final int f17785h;

    /* renamed from: i  reason: collision with root package name */
    private static final int f17786i;

    /* renamed from: a  reason: collision with root package name */
    private final j f17787a = new j(f17785h, f17786i);

    /* renamed from: b  reason: collision with root package name */
    protected boolean f17788b;

    /* renamed from: c  reason: collision with root package name */
    protected final List<Pair<String, String>> f17789c = new ArrayList();

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        f17785h = (int) timeUnit.convert(1, timeUnit2);
        f17786i = (int) timeUnit.convert(64, timeUnit2);
    }

    private void h(HttpsURLConnection httpsURLConnection) {
        String str = f17784g;
        com.amazon.identity.auth.map.device.utils.a.l(str, "Http request method", httpsURLConnection.getRequestMethod());
        Map<String, List<String>> requestProperties = httpsURLConnection.getRequestProperties();
        if (requestProperties != null) {
            com.amazon.identity.auth.map.device.utils.a.g(str, "Number of Headers : " + requestProperties.size());
            for (Map.Entry next : requestProperties.entrySet()) {
                String str2 = (String) next.getKey();
                List list = (List) next.getValue();
                if (list != null && list.size() > 0) {
                    com.amazon.identity.auth.map.device.utils.a.l(f17784g, "Header used for request: name=" + str2, "val=" + TextUtils.join(", ", list));
                }
            }
        } else {
            com.amazon.identity.auth.map.device.utils.a.g(str, "No Headers");
        }
        g();
    }

    /* access modifiers changed from: protected */
    public abstract T a(k kVar);

    /* access modifiers changed from: package-private */
    public List<Pair<String, String>> b() {
        return this.f17789c;
    }

    /* access modifiers changed from: protected */
    public abstract String c() throws MalformedURLException;

    /* access modifiers changed from: protected */
    public abstract void d();

    /* access modifiers changed from: protected */
    public HttpsURLConnection e(String str) throws MalformedURLException, IOException, AuthError {
        URL url = new URL(str);
        j.j(url);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
        b.c(httpsURLConnection);
        j(httpsURLConnection);
        httpsURLConnection.setConnectTimeout(30000);
        n(httpsURLConnection);
        return httpsURLConnection;
    }

    /* access modifiers changed from: protected */
    public void f() throws AuthError {
    }

    /* access modifiers changed from: protected */
    public abstract void g();

    /* access modifiers changed from: protected */
    public T i(HttpsURLConnection httpsURLConnection) throws AuthError, IOException {
        k kVar = null;
        while (this.f17787a.i() < 1) {
            kVar = k.f(httpsURLConnection);
            String str = f17784g;
            com.amazon.identity.auth.map.device.utils.a.l(str, "Get response.", "Response code: " + kVar.c());
            if (this.f17788b || !j.g(kVar.c())) {
                break;
            }
            com.amazon.identity.auth.map.device.utils.a.q(str, "Connection failed on request attempt " + (this.f17787a.i() + 1) + " of " + 1);
            httpsURLConnection = l(c());
        }
        return a(kVar);
    }

    /* access modifiers changed from: protected */
    public abstract void j(HttpsURLConnection httpsURLConnection) throws ProtocolException;

    public final T k() throws AuthError {
        try {
            d();
            f();
            String c10 = c();
            this.f17788b = j.f(new URL(c10));
            HttpsURLConnection e10 = e(c10);
            h(e10);
            m(e10);
            String str = f17784g;
            com.amazon.identity.auth.map.device.utils.a.g(str, "Request url: " + e10.getURL());
            return i(e10);
        } catch (MalformedURLException e11) {
            com.amazon.identity.auth.map.device.utils.a.d(f17784g, "Invalid URL", e11);
            throw new AuthError("MalformedURLException", e11, AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
        } catch (IOException e12) {
            String str2 = f17784g;
            com.amazon.identity.auth.map.device.utils.a.d(str2, "Received IO error when executing token request:" + e12.toString(), e12);
            throw new AuthError("Received communication error when executing token request", e12, AuthError.ERROR_TYPE.ERROR_IO);
        } catch (IllegalStateException e13) {
            String str3 = f17784g;
            com.amazon.identity.auth.map.device.utils.a.d(str3, "Received IllegalStateException error when executing token request:" + e13.toString(), e13);
            throw new AuthError("Received communication error when executing token request", e13, AuthError.ERROR_TYPE.ERROR_COM);
        }
    }

    /* access modifiers changed from: protected */
    public HttpsURLConnection l(String str) throws AuthError, IOException {
        try {
            Thread.sleep((long) this.f17787a.h());
        } catch (InterruptedException e10) {
            com.amazon.identity.auth.map.device.utils.a.r(f17784g, "Backoff wait interrupted", e10);
        }
        HttpsURLConnection e11 = e(str);
        m(e11);
        return e11;
    }

    /* access modifiers changed from: protected */
    public void m(HttpsURLConnection httpsURLConnection) throws IOException, AuthError {
    }

    /* access modifiers changed from: protected */
    public void n(HttpsURLConnection httpsURLConnection) {
        for (Pair next : this.f17789c) {
            httpsURLConnection.setRequestProperty((String) next.first, (String) next.second);
        }
    }
}
