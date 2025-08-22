package com.tplink.cloud.https;

import android.net.Uri;
import android.util.Pair;
import com.alibaba.android.arouter.utils.b;
import com.tplink.cloud.core.https.a;
import com.tplink.cloud.core.https.c;
import com.tplink.cloud.https.h;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import okhttp3.g;
import okhttp3.internal.tls.e;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.z;
import retrofit2.t;

public class u implements c.a {

    /* renamed from: d  reason: collision with root package name */
    private static final int f45972d = 30;

    /* renamed from: e  reason: collision with root package name */
    private static final int f45973e = 30;

    /* renamed from: f  reason: collision with root package name */
    private static final int f45974f = 30;

    /* renamed from: g  reason: collision with root package name */
    private static final String f45975g = "-----BEGIN CERTIFICATE-----\nMIIDBzCCAe+gAwIBAgIQT5x0ma7QnINHCQvhnmzR9zANBgkqhkiG9w0BAQsFADAV\nMRMwEQYDVQQDEwp0cC1saW5rLUNBMCAXDTE4MDExOTA4Mjc1MloYDzIwNjgwMTE5\nMDgzNzUyWjAVMRMwEQYDVQQDEwp0cC1saW5rLUNBMIIBIjANBgkqhkiG9w0BAQEF\nAAOCAQ8AMIIBCgKCAQEAuGG8n5zEUN1j5wuvUz4pAIMurhKHbpfUUu+b2acFHKS6\niU9hNJWvDyhXcihY5Wz6aq9m4D5SZcgW3k31YoNNtrztDjdg2qw7AaX85S99/G0B\nVbIXktrhs34OW19WA/haDwut3dFhLem+gCRRKUXcmuqchZc84dY7JFVfhPcJci4m\nsRjLCFNO0ho9OX+MZwfO4BLaeAqKVoAor6rf4BXVtO0xjYHDKO0fb3AWLLJ4EjGe\nq6YieqPiYlPFEqRm5PrvBXTm0IuQogygyVpK4LHr/K207ZLyV33DxLLbsUgSEJVn\npZUv/WUujXjlIDgxIvyZZCYiXO3dle2/MEvpmZk6JQIDAQABo1EwTzALBgNVHQ8E\nBAMCAYYwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUxu2iBRTsef5iNnsADVhM\nJDQWi6kwEAYJKwYBBAGCNxUBBAMCAQAwDQYJKoZIhvcNAQELBQADggEBAB52Majd\n+wo3cb5BsTo63z2Psbbyl4ACMUaw68NxUMy61Oihx3mcLzLJqiIZcKePiHskLqLJ\nF7QfT9TqjvizMjFJVgsLuVubUBXKBzqyN+3KKlQci0PO3mH+ObhyaE7BzV+qrS3P\ndVTgsCWFv8DkgLTRudSWxL7VwVoedc7lRz5EroGgJ33nRGCR0ngcW919tLTARDQO\npULmzulcdWeZgG+0PLX0xjJQIjFEvbOxR1Z+gxMupBz0rWFokmWYrcga8eWiWzjQ\nIa3/ASBVJ69srV77trWlfLumkChbXk9i64NXBKnce0Jmll0Y9OC1nMPqrbQKnzcn\ndSAA4fejD/qMQn0=\n-----END CERTIFICATE-----";

    /* renamed from: a  reason: collision with root package name */
    private final a f45976a;

    /* renamed from: b  reason: collision with root package name */
    private h.c f45977b;

    /* renamed from: c  reason: collision with root package name */
    private h.b f45978c;

    public interface a {
        String b();

        String c();

        String d();

        String e();

        String f();

        String g();

        String getLocale();

        String getModel();

        String getToken();

        Map<String, List<Pair<String, String>>> h();

        List<String> i();

        n j();

        String k();

        String l();

        String m();

        String n();

        HttpLoggingInterceptor.a o();
    }

    public u(a aVar) {
        this.f45976a = aVar;
    }

    /* access modifiers changed from: private */
    public boolean c(String str, SSLSession sSLSession) {
        String host = Uri.parse(this.f45976a.b()).getHost();
        if (host != null) {
            int lastIndexOf = host.lastIndexOf(b.f17338h);
            int lastIndexOf2 = lastIndexOf > 0 ? host.substring(0, lastIndexOf).lastIndexOf(b.f17338h) : -1;
            if (str.equals(sSLSession.getPeerHost()) && str.endsWith(host.substring(lastIndexOf2 + 1))) {
                return true;
            }
        }
        if (HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession)) {
            return true;
        }
        return e.f93982a.verify(str, sSLSession);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r0.a(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ java.util.List d(java.lang.String r2) throws java.net.UnknownHostException {
        /*
            r1 = this;
            com.tplink.cloud.https.u$a r0 = r1.f45976a
            com.tplink.cloud.https.n r0 = r0.j()
            if (r0 == 0) goto L_0x000f
            java.util.List r0 = r0.a(r2)
            if (r0 == 0) goto L_0x000f
            return r0
        L_0x000f:
            okhttp3.q r0 = okhttp3.q.f94135a
            java.util.List r2 = r0.a(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.cloud.https.u.d(java.lang.String):java.util.List");
    }

    public t create() {
        HttpLoggingInterceptor httpLoggingInterceptor;
        List<Pair> list;
        z.b bVar = new z.b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        z.b J = bVar.i(30, timeUnit).C(30, timeUnit).J(30, timeUnit);
        a.c e10 = com.tplink.cloud.core.https.a.e(this.f45976a.i() != null ? this.f45976a.i() : Collections.singletonList("-----BEGIN CERTIFICATE-----\nMIIDBzCCAe+gAwIBAgIQT5x0ma7QnINHCQvhnmzR9zANBgkqhkiG9w0BAQsFADAV\nMRMwEQYDVQQDEwp0cC1saW5rLUNBMCAXDTE4MDExOTA4Mjc1MloYDzIwNjgwMTE5\nMDgzNzUyWjAVMRMwEQYDVQQDEwp0cC1saW5rLUNBMIIBIjANBgkqhkiG9w0BAQEF\nAAOCAQ8AMIIBCgKCAQEAuGG8n5zEUN1j5wuvUz4pAIMurhKHbpfUUu+b2acFHKS6\niU9hNJWvDyhXcihY5Wz6aq9m4D5SZcgW3k31YoNNtrztDjdg2qw7AaX85S99/G0B\nVbIXktrhs34OW19WA/haDwut3dFhLem+gCRRKUXcmuqchZc84dY7JFVfhPcJci4m\nsRjLCFNO0ho9OX+MZwfO4BLaeAqKVoAor6rf4BXVtO0xjYHDKO0fb3AWLLJ4EjGe\nq6YieqPiYlPFEqRm5PrvBXTm0IuQogygyVpK4LHr/K207ZLyV33DxLLbsUgSEJVn\npZUv/WUujXjlIDgxIvyZZCYiXO3dle2/MEvpmZk6JQIDAQABo1EwTzALBgNVHQ8E\nBAMCAYYwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUxu2iBRTsef5iNnsADVhM\nJDQWi6kwEAYJKwYBBAGCNxUBBAMCAQAwDQYJKoZIhvcNAQELBQADggEBAB52Majd\n+wo3cb5BsTo63z2Psbbyl4ACMUaw68NxUMy61Oihx3mcLzLJqiIZcKePiHskLqLJ\nF7QfT9TqjvizMjFJVgsLuVubUBXKBzqyN+3KKlQci0PO3mH+ObhyaE7BzV+qrS3P\ndVTgsCWFv8DkgLTRudSWxL7VwVoedc7lRz5EroGgJ33nRGCR0ngcW919tLTARDQO\npULmzulcdWeZgG+0PLX0xjJQIjFEvbOxR1Z+gxMupBz0rWFokmWYrcga8eWiWzjQ\nIa3/ASBVJ69srV77trWlfLumkChbXk9i64NXBKnce0Jmll0Y9OC1nMPqrbQKnzcn\ndSAA4fejD/qMQn0=\n-----END CERTIFICATE-----"));
        J.I(e10.c(), e10.d());
        J.t(new s(this));
        g.a aVar = new g.a();
        aVar.a("*.tplinkcloud.com", "sha256/hAHh3ODubSpeYae2zl9Pr1Q7dfzqgrk9H++q9r3Qg20=", "sha256/FWN0bUK+G5UtW1TnZEs2o7RvMbuwcVO5Dv69SGU/xwQ=", "sha256/esp3Rf3jZTN/NshwLAi/Yv76ZLtGJYHByPCPpCDc2Kg=");
        Map<String, List<Pair<String, String>>> h10 = this.f45976a.h();
        if (h10 != null && h10.size() > 0 && (list = h10.get(ob.a.f49503d)) != null && list.size() > 0) {
            for (Pair pair : list) {
                aVar.a((String) pair.first, (String) pair.second);
            }
        }
        J.h(aVar.b());
        J.o(new t(this));
        J.a(new m(this.f45976a));
        J.a(new q(this.f45976a));
        if (!(this.f45976a.e() == null || this.f45976a.f() == null)) {
            J.a(new r(this.f45976a.e(), this.f45976a.f()));
        }
        J.a(new o());
        if (this.f45976a.o() != null) {
            httpLoggingInterceptor = new HttpLoggingInterceptor(this.f45976a.o());
            httpLoggingInterceptor.f(HttpLoggingInterceptor.Level.BODY);
        } else {
            httpLoggingInterceptor = mb.c.n();
        }
        if (httpLoggingInterceptor != null) {
            J.b(httpLoggingInterceptor);
        }
        if (mb.c.t() != null) {
            J.b(mb.c.t());
        }
        return new t.b().c(this.f45976a.b()).j(J.d()).b(retrofit2.converter.gson.a.f()).a(new h(this.f45978c, this.f45977b)).f();
    }

    public void e(h.b bVar) {
        this.f45978c = bVar;
    }

    public void f(h.c cVar) {
        this.f45977b = cVar;
    }
}
