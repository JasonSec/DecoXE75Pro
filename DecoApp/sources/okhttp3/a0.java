package okhttp3;

import androidx.core.app.NotificationCompat;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.internal.connection.f;
import okhttp3.internal.http.c;
import okhttp3.internal.http.g;
import okhttp3.internal.http.j;
import okhttp3.internal.platform.k;
import okio.z;

final class a0 implements e {

    /* renamed from: a  reason: collision with root package name */
    final z f93267a;

    /* renamed from: b  reason: collision with root package name */
    final j f93268b;

    /* renamed from: c  reason: collision with root package name */
    final okio.a f93269c;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public r f93270d;

    /* renamed from: e  reason: collision with root package name */
    final b0 f93271e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f93272f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f93273g;

    class a extends okio.a {
        a() {
        }

        /* access modifiers changed from: protected */
        public void w() {
            a0.this.cancel();
        }
    }

    final class b extends okhttp3.internal.b {

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ boolean f93275d = false;

        /* renamed from: b  reason: collision with root package name */
        private final f f93276b;

        b(f fVar) {
            super("OkHttp %s", a0.this.g());
            this.f93276b = fVar;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0032 A[Catch:{ IOException -> 0x0050, all -> 0x0027, all -> 0x0090 }] */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x005c A[Catch:{ IOException -> 0x0050, all -> 0x0027, all -> 0x0090 }] */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x007c A[Catch:{ IOException -> 0x0050, all -> 0x0027, all -> 0x0090 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void l() {
            /*
                r5 = this;
                okhttp3.a0 r0 = okhttp3.a0.this
                okio.a r0 = r0.f93269c
                r0.n()
                r0 = 0
                okhttp3.a0 r1 = okhttp3.a0.this     // Catch:{ IOException -> 0x0050, all -> 0x0027 }
                okhttp3.d0 r0 = r1.e()     // Catch:{ IOException -> 0x0050, all -> 0x0027 }
                r1 = 1
                okhttp3.f r2 = r5.f93276b     // Catch:{ IOException -> 0x0025, all -> 0x0023 }
                okhttp3.a0 r3 = okhttp3.a0.this     // Catch:{ IOException -> 0x0025, all -> 0x0023 }
                r2.d(r3, r0)     // Catch:{ IOException -> 0x0025, all -> 0x0023 }
            L_0x0016:
                okhttp3.a0 r0 = okhttp3.a0.this
                okhttp3.z r0 = r0.f93267a
                okhttp3.p r0 = r0.l()
                r0.f(r5)
                goto L_0x008f
            L_0x0023:
                r0 = move-exception
                goto L_0x002b
            L_0x0025:
                r0 = move-exception
                goto L_0x0054
            L_0x0027:
                r1 = move-exception
                r4 = r1
                r1 = r0
                r0 = r4
            L_0x002b:
                okhttp3.a0 r2 = okhttp3.a0.this     // Catch:{ all -> 0x0090 }
                r2.cancel()     // Catch:{ all -> 0x0090 }
                if (r1 != 0) goto L_0x004f
                java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x0090 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0090 }
                r2.<init>()     // Catch:{ all -> 0x0090 }
                java.lang.String r3 = "canceled due to "
                r2.append(r3)     // Catch:{ all -> 0x0090 }
                r2.append(r0)     // Catch:{ all -> 0x0090 }
                java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0090 }
                r1.<init>(r2)     // Catch:{ all -> 0x0090 }
                okhttp3.f r2 = r5.f93276b     // Catch:{ all -> 0x0090 }
                okhttp3.a0 r3 = okhttp3.a0.this     // Catch:{ all -> 0x0090 }
                r2.c(r3, r1)     // Catch:{ all -> 0x0090 }
            L_0x004f:
                throw r0     // Catch:{ all -> 0x0090 }
            L_0x0050:
                r1 = move-exception
                r4 = r1
                r1 = r0
                r0 = r4
            L_0x0054:
                okhttp3.a0 r2 = okhttp3.a0.this     // Catch:{ all -> 0x0090 }
                java.io.IOException r0 = r2.i(r0)     // Catch:{ all -> 0x0090 }
                if (r1 == 0) goto L_0x007c
                okhttp3.internal.platform.k r1 = okhttp3.internal.platform.k.m()     // Catch:{ all -> 0x0090 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0090 }
                r2.<init>()     // Catch:{ all -> 0x0090 }
                java.lang.String r3 = "Callback failure for "
                r2.append(r3)     // Catch:{ all -> 0x0090 }
                okhttp3.a0 r3 = okhttp3.a0.this     // Catch:{ all -> 0x0090 }
                java.lang.String r3 = r3.j()     // Catch:{ all -> 0x0090 }
                r2.append(r3)     // Catch:{ all -> 0x0090 }
                java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0090 }
                r3 = 4
                r1.u(r3, r2, r0)     // Catch:{ all -> 0x0090 }
                goto L_0x0016
            L_0x007c:
                okhttp3.a0 r1 = okhttp3.a0.this     // Catch:{ all -> 0x0090 }
                okhttp3.r r1 = r1.f93270d     // Catch:{ all -> 0x0090 }
                okhttp3.a0 r2 = okhttp3.a0.this     // Catch:{ all -> 0x0090 }
                r1.b(r2, r0)     // Catch:{ all -> 0x0090 }
                okhttp3.f r1 = r5.f93276b     // Catch:{ all -> 0x0090 }
                okhttp3.a0 r2 = okhttp3.a0.this     // Catch:{ all -> 0x0090 }
                r1.c(r2, r0)     // Catch:{ all -> 0x0090 }
                goto L_0x0016
            L_0x008f:
                return
            L_0x0090:
                r0 = move-exception
                okhttp3.a0 r1 = okhttp3.a0.this
                okhttp3.z r1 = r1.f93267a
                okhttp3.p r1 = r1.l()
                r1.f(r5)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.a0.b.l():void");
        }

        /* access modifiers changed from: package-private */
        public void m(ExecutorService executorService) {
            try {
                executorService.execute(this);
            } catch (RejectedExecutionException e10) {
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(e10);
                a0.this.f93270d.b(a0.this, interruptedIOException);
                this.f93276b.c(a0.this, interruptedIOException);
                a0.this.f93267a.l().f(this);
            } catch (Throwable th2) {
                a0.this.f93267a.l().f(this);
                throw th2;
            }
        }

        /* access modifiers changed from: package-private */
        public a0 n() {
            return a0.this;
        }

        /* access modifiers changed from: package-private */
        public String o() {
            return a0.this.f93271e.k().p();
        }

        /* access modifiers changed from: package-private */
        public b0 p() {
            return a0.this.f93271e;
        }
    }

    private a0(z zVar, b0 b0Var, boolean z10) {
        this.f93267a = zVar;
        this.f93271e = b0Var;
        this.f93272f = z10;
        this.f93268b = new j(zVar, z10);
        a aVar = new a();
        this.f93269c = aVar;
        aVar.i((long) zVar.f(), TimeUnit.MILLISECONDS);
    }

    private void b() {
        this.f93268b.j(k.m().q("response.body().close()"));
    }

    static a0 f(z zVar, b0 b0Var, boolean z10) {
        a0 a0Var = new a0(zVar, b0Var, z10);
        a0Var.f93270d = zVar.o().a(a0Var);
        return a0Var;
    }

    public void Q5(f fVar) {
        synchronized (this) {
            if (!this.f93273g) {
                this.f93273g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        b();
        this.f93270d.c(this);
        this.f93267a.l().b(new b(fVar));
    }

    public synchronized boolean b0() {
        return this.f93273g;
    }

    public void cancel() {
        this.f93268b.a();
    }

    /* renamed from: d */
    public a0 clone() {
        return f(this.f93267a, this.f93271e, this.f93272f);
    }

    /* access modifiers changed from: package-private */
    public d0 e() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f93267a.s());
        arrayList.add(this.f93268b);
        arrayList.add(new okhttp3.internal.http.a(this.f93267a.k()));
        arrayList.add(new okhttp3.internal.cache.a(this.f93267a.t()));
        arrayList.add(new okhttp3.internal.connection.a(this.f93267a));
        if (!this.f93272f) {
            arrayList.addAll(this.f93267a.u());
        }
        arrayList.add(new okhttp3.internal.http.b(this.f93272f));
        d0 c10 = new g(arrayList, (f) null, (c) null, (okhttp3.internal.connection.c) null, 0, this.f93271e, this, this.f93270d, this.f93267a.h(), this.f93267a.C(), this.f93267a.G()).c(this.f93271e);
        if (!this.f93268b.d()) {
            return c10;
        }
        okhttp3.internal.c.g(c10);
        throw new IOException("Canceled");
    }

    public d0 execute() throws IOException {
        synchronized (this) {
            if (!this.f93273g) {
                this.f93273g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        b();
        this.f93269c.n();
        this.f93270d.c(this);
        try {
            this.f93267a.l().c(this);
            d0 e10 = e();
            if (e10 != null) {
                this.f93267a.l().g(this);
                return e10;
            }
            throw new IOException("Canceled");
        } catch (IOException e11) {
            IOException i10 = i(e11);
            this.f93270d.b(this, i10);
            throw i10;
        } catch (Throwable th2) {
            this.f93267a.l().g(this);
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public String g() {
        return this.f93271e.k().N();
    }

    /* access modifiers changed from: package-private */
    public f h() {
        return this.f93268b.k();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public IOException i(@Nullable IOException iOException) {
        if (!this.f93269c.q()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException(RtspHeaders.Values.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* access modifiers changed from: package-private */
    public String j() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(v1() ? "canceled " : "");
        sb2.append(this.f93272f ? "web socket" : NotificationCompat.f8184q0);
        sb2.append(" to ");
        sb2.append(g());
        return sb2.toString();
    }

    public b0 m() {
        return this.f93271e;
    }

    public z timeout() {
        return this.f93269c;
    }

    public boolean v1() {
        return this.f93268b.d();
    }
}
