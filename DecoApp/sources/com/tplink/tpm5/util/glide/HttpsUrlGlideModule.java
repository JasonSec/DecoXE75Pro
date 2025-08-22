package com.tplink.tpm5.util.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.c;
import java.io.InputStream;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import okhttp3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpm5/util/glide/HttpsUrlGlideModule;", "Lcom/bumptech/glide/module/a;", "Lokhttp3/z;", "e", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/c;", "glide", "Lcom/bumptech/glide/Registry;", "registry", "Lkotlin/d1;", "b", "", "c", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@GlideModule
public final class HttpsUrlGlideModule extends com.bumptech.glide.module.a {

    @SuppressLint({"CustomX509TrustManager"})
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\u000b\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u00020\u00072\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ+\u0010\n\u001a\u00020\u00072\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/tplink/tpm5/util/glide/HttpsUrlGlideModule$a", "Ljavax/net/ssl/X509TrustManager;", "", "Ljava/security/cert/X509Certificate;", "chain", "", "authType", "Lkotlin/d1;", "checkClientTrusted", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V", "checkServerTrusted", "getAcceptedIssuers", "()[Ljava/security/cert/X509Certificate;", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements X509TrustManager {
        a() {
        }

        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(@Nullable X509Certificate[] x509CertificateArr, @Nullable String str) {
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0011 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x005c  */
        @android.annotation.SuppressLint({"TrustAllX509TrustManager"})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void checkServerTrusted(@org.jetbrains.annotations.Nullable java.security.cert.X509Certificate[] r3, @org.jetbrains.annotations.Nullable java.lang.String r4) {
            /*
                r2 = this;
                r0 = 0
                r1 = 1
                if (r3 == 0) goto L_0x000e
                int r3 = r3.length
                if (r3 != 0) goto L_0x0009
                r3 = r1
                goto L_0x000a
            L_0x0009:
                r3 = r0
            L_0x000a:
                if (r3 != 0) goto L_0x000e
                r3 = r1
                goto L_0x000f
            L_0x000e:
                r3 = r0
            L_0x000f:
                if (r3 == 0) goto L_0x005c
                if (r4 == 0) goto L_0x0019
                int r3 = r4.length()
                if (r3 != 0) goto L_0x001a
            L_0x0019:
                r0 = r1
            L_0x001a:
                r3 = r0 ^ 1
                if (r3 == 0) goto L_0x0050
                java.lang.String r3 = "ECDHE_RSA"
                boolean r3 = kotlin.text.u.K1(r4, r3, r1)
                if (r3 != 0) goto L_0x004f
                java.lang.String r3 = "ECDHE_ECDSA"
                boolean r3 = kotlin.text.u.K1(r4, r3, r1)
                if (r3 != 0) goto L_0x004f
                java.lang.String r3 = "RSA"
                boolean r3 = kotlin.text.u.K1(r4, r3, r1)
                if (r3 != 0) goto L_0x004f
                java.lang.String r3 = "ECDSA"
                boolean r3 = kotlin.text.u.K1(r4, r3, r1)
                if (r3 != 0) goto L_0x004f
                java.lang.String r3 = "GENERIC"
                boolean r3 = kotlin.text.u.K1(r4, r3, r1)
                if (r3 == 0) goto L_0x0047
                goto L_0x004f
            L_0x0047:
                java.security.cert.CertificateException r3 = new java.security.cert.CertificateException
                java.lang.String r4 = "Certificate is not trust"
                r3.<init>(r4)
                throw r3
            L_0x004f:
                return
            L_0x0050:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "Authtype is null or empty"
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
            L_0x005c:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "Certificate is null or empty"
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.glide.HttpsUrlGlideModule.a.checkServerTrusted(java.security.cert.X509Certificate[], java.lang.String):void");
        }

        @NotNull
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    private final z e() {
        try {
            TrustManager[] trustManagerArr = {new a()};
            SSLContext instance = SSLContext.getInstance("SSL");
            instance.init((KeyManager[]) null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = instance.getSocketFactory();
            z.b bVar = new z.b();
            TrustManager trustManager = trustManagerArr[0];
            f0.n(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            bVar.I(socketFactory, (X509TrustManager) trustManager);
            bVar.t(new e());
            TimeUnit timeUnit = TimeUnit.SECONDS;
            bVar.i(10, timeUnit);
            bVar.C(20, timeUnit);
            return bVar.d();
        } catch (Exception e10) {
            td.a.g("OkHttpsClient.getOkHttpsClient", e10.getMessage());
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static final boolean f(String str, SSLSession sSLSession) {
        return true;
    }

    public void b(@NotNull Context context, @NotNull c cVar, @NotNull Registry registry) {
        f0.p(context, "context");
        f0.p(cVar, "glide");
        f0.p(registry, "registry");
        z e10 = e();
        if (e10 != null) {
            registry.d(f.class, InputStream.class, new g(e10));
        }
    }

    public boolean c() {
        return false;
    }
}
