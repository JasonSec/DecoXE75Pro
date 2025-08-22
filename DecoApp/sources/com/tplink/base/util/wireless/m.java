package com.tplink.base.util.wireless;

import android.content.Context;
import android.os.AsyncTask;
import com.tplink.base.constant.PingUrl;
import com.tplink.base.entity.wireless.wirelessdata.SafeData;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.f;

public class m {

    /* renamed from: f  reason: collision with root package name */
    private static final long f45746f = 5;

    /* renamed from: a  reason: collision with root package name */
    private b f45747a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public c f45748b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f45749c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public WeakReference<Context> f45750d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f45751e = PingUrl.PING_URL.PING_GOOGLE;

    private class b extends AsyncTask<String, Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        private j f45752a;

        class a implements f {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ SafeData f45754a;

            a(SafeData safeData) {
                this.f45754a = safeData;
            }

            public void c(e eVar, IOException iOException) {
                if (!eVar.v1()) {
                    String message = iOException.getMessage();
                    if (message.contains("java.security.cert.CertPathValidatorException") || message.contains("java.security.cert.CertificateException") || message.contains("not verified") || message.contains("javax.net.ssl.SSLPeerUnverifiedException")) {
                        this.f45754a.setDNSHijack(true);
                    }
                    boolean unused = m.this.f45749c = true;
                }
            }

            public void d(e eVar, d0 d0Var) throws IOException {
                boolean unused = m.this.f45749c = true;
            }
        }

        private b() {
            this.f45752a = null;
        }

        /* access modifiers changed from: private */
        public void c() {
            j jVar = this.f45752a;
            if (jVar != null) {
                jVar.h();
                this.f45752a = null;
            }
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x014f A[LOOP:0: B:25:0x014f->B:30:0x0166, LOOP_START] */
        /* renamed from: b */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Boolean doInBackground(java.lang.String... r9) {
            /*
                r8 = this;
                int r0 = r9.length
                r1 = 0
                if (r0 <= 0) goto L_0x000b
                com.tplink.base.util.wireless.m r0 = com.tplink.base.util.wireless.m.this
                r2 = r9[r1]
                java.lang.String unused = r0.f45751e = r2
            L_0x000b:
                com.tplink.base.entity.wireless.wirelessdata.SafeData r0 = new com.tplink.base.entity.wireless.wirelessdata.SafeData
                r0.<init>()
                com.tplink.base.util.wireless.m r2 = com.tplink.base.util.wireless.m.this
                boolean unused = r2.f45749c = r1
                com.tplink.base.util.wireless.m r2 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r2 = r2.f45750d
                java.lang.Object r2 = r2.get()
                android.content.Context r2 = (android.content.Context) r2
                com.tplink.base.util.wireless.m r3 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r3 = r3.f45750d
                java.lang.Object r3 = r3.get()
                android.content.Context r3 = (android.content.Context) r3
                java.lang.String r3 = com.tplink.base.util.WifiUtil.G(r3)
                com.tplink.base.util.wireless.m r4 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r4 = r4.f45750d
                java.lang.Object r4 = r4.get()
                android.content.Context r4 = (android.content.Context) r4
                java.lang.String r4 = com.tplink.base.util.WifiUtil.o(r4)
                int r2 = com.tplink.base.util.WifiUtil.D(r2, r3, r4)
                r3 = 1
                if (r2 != 0) goto L_0x0063
                com.tplink.base.util.wireless.m r2 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r2 = r2.f45750d
                java.lang.Object r2 = r2.get()
                android.content.Context r2 = (android.content.Context) r2
                java.lang.String r2 = com.tplink.base.util.WifiUtil.E(r2)
                java.lang.String r4 = "NONE"
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L_0x0061
                goto L_0x0063
            L_0x0061:
                r2 = r1
                goto L_0x0064
            L_0x0063:
                r2 = r3
            L_0x0064:
                com.tplink.base.util.wireless.m r4 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r4 = r4.f45750d
                java.lang.Object r4 = r4.get()
                android.content.Context r4 = (android.content.Context) r4
                com.tplink.base.util.wireless.m r5 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r5 = r5.f45750d
                java.lang.Object r5 = r5.get()
                android.content.Context r5 = (android.content.Context) r5
                java.lang.String r5 = com.tplink.base.util.WifiUtil.G(r5)
                com.tplink.base.util.wireless.m r6 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r6 = r6.f45750d
                java.lang.Object r6 = r6.get()
                android.content.Context r6 = (android.content.Context) r6
                java.lang.String r6 = com.tplink.base.util.WifiUtil.o(r6)
                android.net.wifi.WifiConfiguration r4 = com.tplink.base.util.WifiUtil.r(r4, r5, r6)
                if (r4 != 0) goto L_0x0098
                r4 = r3
                goto L_0x0099
            L_0x0098:
                r4 = r1
            L_0x0099:
                r0.setConfigurationEmpty(r4)
                r0.setEncrypted(r2)
                if (r2 != 0) goto L_0x00d5
                com.tplink.base.util.wireless.m r2 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r2 = r2.f45750d
                java.lang.Object r2 = r2.get()
                android.content.Context r2 = (android.content.Context) r2
                com.tplink.base.util.wireless.m r4 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r4 = r4.f45750d
                java.lang.Object r4 = r4.get()
                android.content.Context r4 = (android.content.Context) r4
                java.lang.String r4 = com.tplink.base.util.WifiUtil.G(r4)
                com.tplink.base.util.wireless.m r5 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r5 = r5.f45750d
                java.lang.Object r5 = r5.get()
                android.content.Context r5 = (android.content.Context) r5
                java.lang.String r5 = com.tplink.base.util.WifiUtil.o(r5)
                boolean r2 = com.tplink.base.util.WifiUtil.U(r2, r4, r5)
                if (r2 == 0) goto L_0x00d5
                r2 = r3
                goto L_0x00d6
            L_0x00d5:
                r2 = r1
            L_0x00d6:
                r0.setFishing(r2)
                r0.setDNSHijack(r1)
                boolean r2 = r8.isCancelled()
                if (r2 != 0) goto L_0x0173
                okhttp3.z r2 = new okhttp3.z
                r2.<init>()
                okhttp3.z$b r2 = r2.v()
                okhttp3.z$b r2 = r2.E(r1)
                java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS
                r5 = 5
                okhttp3.z$b r2 = r2.J(r5, r4)
                okhttp3.z$b r2 = r2.i(r5, r4)
                okhttp3.z$b r2 = r2.C(r5, r4)
                okhttp3.z r2 = r2.d()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "https://"
                r4.append(r5)
                java.lang.String r6 = "www.google.com"
                r4.append(r6)
                java.lang.String r6 = "/"
                r4.append(r6)
                java.lang.String r4 = r4.toString()
                int r7 = r9.length
                if (r7 <= 0) goto L_0x0132
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r5)
                r9 = r9[r1]
                r4.append(r9)
                r4.append(r6)
                java.lang.String r4 = r4.toString()
            L_0x0132:
                okhttp3.b0$a r9 = new okhttp3.b0$a
                r9.<init>()
                okhttp3.b0$a r9 = r9.q(r4)
                okhttp3.b0 r9 = r9.b()
                okhttp3.e r9 = r2.a(r9)
                com.tplink.base.util.wireless.m$b$a r1 = new com.tplink.base.util.wireless.m$b$a
                r1.<init>(r0)
                r9.Q5(r1)
                long r1 = java.lang.System.currentTimeMillis()
            L_0x014f:
                long r4 = java.lang.System.currentTimeMillis()
                long r4 = r4 - r1
                r6 = 10000(0x2710, double:4.9407E-320)
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 >= 0) goto L_0x0168
                com.tplink.base.util.wireless.m r4 = com.tplink.base.util.wireless.m.this
                boolean r4 = r4.f45749c
                if (r4 != 0) goto L_0x0168
                boolean r4 = r8.isCancelled()
                if (r4 == 0) goto L_0x014f
            L_0x0168:
                com.tplink.base.util.wireless.m r1 = com.tplink.base.util.wireless.m.this
                boolean r1 = r1.f45749c
                if (r1 != 0) goto L_0x0173
                r9.cancel()
            L_0x0173:
                boolean r9 = r8.isCancelled()
                if (r9 != 0) goto L_0x0198
                com.tplink.base.util.wireless.j r9 = r8.f45752a
                com.tplink.base.util.wireless.m r1 = com.tplink.base.util.wireless.m.this
                java.lang.ref.WeakReference r1 = r1.f45750d
                java.lang.Object r1 = r1.get()
                android.content.Context r1 = (android.content.Context) r1
                r2 = 0
                java.util.List r9 = r9.j(r1, r2)
                java.util.HashMap r9 = com.tplink.base.util.wireless.b.b(r9)
                boolean r9 = r9.isEmpty()
                r9 = r9 ^ r3
                r0.setArpAttack(r9)
            L_0x0198:
                boolean r9 = r8.isCancelled()
                if (r9 != 0) goto L_0x01b2
                com.tplink.base.util.wireless.m r9 = com.tplink.base.util.wireless.m.this
                com.tplink.base.util.wireless.m$c r9 = r9.f45748b
                if (r9 == 0) goto L_0x01af
                com.tplink.base.util.wireless.m r9 = com.tplink.base.util.wireless.m.this
                com.tplink.base.util.wireless.m$c r9 = r9.f45748b
                r9.a(r0)
            L_0x01af:
                r8.c()
            L_0x01b2:
                java.lang.Boolean r9 = java.lang.Boolean.TRUE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.m.b.doInBackground(java.lang.String[]):java.lang.Boolean");
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            super.onCancelled();
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            this.f45752a = new j();
        }
    }

    public interface c {
        void a(SafeData safeData);
    }

    public m(Context context) {
        this.f45750d = new WeakReference<>(context);
    }

    public void f(c cVar) {
        this.f45748b = cVar;
    }

    public void g(String str) {
        if (this.f45747a == null) {
            this.f45747a = new b();
        }
        this.f45747a.executeOnExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 1, TimeUnit.SECONDS, new SynchronousQueue()), new String[]{str});
    }

    public void h() {
        b bVar = this.f45747a;
        if (bVar != null) {
            bVar.c();
            this.f45747a.cancel(true);
            this.f45747a = null;
        }
    }
}
