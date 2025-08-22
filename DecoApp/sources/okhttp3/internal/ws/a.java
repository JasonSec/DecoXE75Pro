package okhttp3.internal.ws;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.g0;
import okhttp3.h0;
import okhttp3.internal.ws.c;
import okhttp3.r;
import okhttp3.z;
import okio.ByteString;

public final class a implements g0, c.a {
    static final /* synthetic */ boolean A = false;

    /* renamed from: x  reason: collision with root package name */
    private static final List<Protocol> f93985x = Collections.singletonList(Protocol.HTTP_1_1);

    /* renamed from: y  reason: collision with root package name */
    private static final long f93986y = 16777216;

    /* renamed from: z  reason: collision with root package name */
    private static final long f93987z = 60000;

    /* renamed from: a  reason: collision with root package name */
    private final b0 f93988a;

    /* renamed from: b  reason: collision with root package name */
    final h0 f93989b;

    /* renamed from: c  reason: collision with root package name */
    private final Random f93990c;

    /* renamed from: d  reason: collision with root package name */
    private final long f93991d;

    /* renamed from: e  reason: collision with root package name */
    private final String f93992e;

    /* renamed from: f  reason: collision with root package name */
    private okhttp3.e f93993f;

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f93994g;

    /* renamed from: h  reason: collision with root package name */
    private c f93995h;

    /* renamed from: i  reason: collision with root package name */
    private d f93996i;

    /* renamed from: j  reason: collision with root package name */
    private ScheduledExecutorService f93997j;

    /* renamed from: k  reason: collision with root package name */
    private g f93998k;

    /* renamed from: l  reason: collision with root package name */
    private final ArrayDeque<ByteString> f93999l = new ArrayDeque<>();

    /* renamed from: m  reason: collision with root package name */
    private final ArrayDeque<Object> f94000m = new ArrayDeque<>();

    /* renamed from: n  reason: collision with root package name */
    private long f94001n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f94002o;

    /* renamed from: p  reason: collision with root package name */
    private ScheduledFuture<?> f94003p;

    /* renamed from: q  reason: collision with root package name */
    private int f94004q = -1;

    /* renamed from: r  reason: collision with root package name */
    private String f94005r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f94006s;

    /* renamed from: t  reason: collision with root package name */
    private int f94007t;

    /* renamed from: u  reason: collision with root package name */
    private int f94008u;

    /* renamed from: v  reason: collision with root package name */
    private int f94009v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f94010w;

    /* renamed from: okhttp3.internal.ws.a$a  reason: collision with other inner class name */
    class C0598a implements Runnable {
        C0598a() {
        }

        public void run() {
            do {
                try {
                } catch (IOException e10) {
                    a.this.o(e10, (d0) null);
                    return;
                }
            } while (a.this.z());
        }
    }

    class b implements okhttp3.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b0 f94012a;

        b(b0 b0Var) {
            this.f94012a = b0Var;
        }

        public void c(okhttp3.e eVar, IOException iOException) {
            a.this.o(iOException, (d0) null);
        }

        public void d(okhttp3.e eVar, d0 d0Var) {
            try {
                a.this.k(d0Var);
                okhttp3.internal.connection.f o10 = okhttp3.internal.a.f93480a.o(eVar);
                o10.j();
                g r10 = o10.d().r(o10);
                try {
                    a aVar = a.this;
                    aVar.f93989b.f(aVar, d0Var);
                    a.this.p("OkHttp WebSocket " + this.f94012a.k().N(), r10);
                    o10.d().c().setSoTimeout(0);
                    a.this.q();
                } catch (Exception e10) {
                    a.this.o(e10, (d0) null);
                }
            } catch (ProtocolException e11) {
                a.this.o(e11, d0Var);
                okhttp3.internal.c.g(d0Var);
            }
        }
    }

    final class c implements Runnable {
        c() {
        }

        public void run() {
            a.this.cancel();
        }
    }

    static final class d {

        /* renamed from: a  reason: collision with root package name */
        final int f94015a;

        /* renamed from: b  reason: collision with root package name */
        final ByteString f94016b;

        /* renamed from: c  reason: collision with root package name */
        final long f94017c;

        d(int i10, ByteString byteString, long j10) {
            this.f94015a = i10;
            this.f94016b = byteString;
            this.f94017c = j10;
        }
    }

    static final class e {

        /* renamed from: a  reason: collision with root package name */
        final int f94018a;

        /* renamed from: b  reason: collision with root package name */
        final ByteString f94019b;

        e(int i10, ByteString byteString) {
            this.f94018a = i10;
            this.f94019b = byteString;
        }
    }

    private final class f implements Runnable {
        f() {
        }

        public void run() {
            a.this.A();
        }
    }

    public static abstract class g implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f94021a;

        /* renamed from: b  reason: collision with root package name */
        public final okio.e f94022b;

        /* renamed from: c  reason: collision with root package name */
        public final okio.d f94023c;

        public g(boolean z10, okio.e eVar, okio.d dVar) {
            this.f94021a = z10;
            this.f94022b = eVar;
            this.f94023c = dVar;
        }
    }

    public a(b0 b0Var, h0 h0Var, Random random, long j10) {
        if ("GET".equals(b0Var.g())) {
            this.f93988a = b0Var;
            this.f93989b = h0Var;
            this.f93990c = random;
            this.f93991d = j10;
            byte[] bArr = new byte[16];
            random.nextBytes(bArr);
            this.f93992e = ByteString.of(bArr).base64();
            this.f93994g = new C0598a();
            return;
        }
        throw new IllegalArgumentException("Request must be GET: " + b0Var.g());
    }

    private void v() {
        ScheduledExecutorService scheduledExecutorService = this.f93997j;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.f93994g);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003d, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized boolean w(okio.ByteString r7, int r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.f94006s     // Catch:{ all -> 0x003e }
            r1 = 0
            if (r0 != 0) goto L_0x003c
            boolean r0 = r6.f94002o     // Catch:{ all -> 0x003e }
            if (r0 == 0) goto L_0x000b
            goto L_0x003c
        L_0x000b:
            long r2 = r6.f94001n     // Catch:{ all -> 0x003e }
            int r0 = r7.size()     // Catch:{ all -> 0x003e }
            long r4 = (long) r0     // Catch:{ all -> 0x003e }
            long r2 = r2 + r4
            r4 = 16777216(0x1000000, double:8.289046E-317)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0022
            r7 = 1001(0x3e9, float:1.403E-42)
            r8 = 0
            r6.h(r7, r8)     // Catch:{ all -> 0x003e }
            monitor-exit(r6)
            return r1
        L_0x0022:
            long r0 = r6.f94001n     // Catch:{ all -> 0x003e }
            int r2 = r7.size()     // Catch:{ all -> 0x003e }
            long r2 = (long) r2     // Catch:{ all -> 0x003e }
            long r0 = r0 + r2
            r6.f94001n = r0     // Catch:{ all -> 0x003e }
            java.util.ArrayDeque<java.lang.Object> r0 = r6.f94000m     // Catch:{ all -> 0x003e }
            okhttp3.internal.ws.a$e r1 = new okhttp3.internal.ws.a$e     // Catch:{ all -> 0x003e }
            r1.<init>(r8, r7)     // Catch:{ all -> 0x003e }
            r0.add(r1)     // Catch:{ all -> 0x003e }
            r6.v()     // Catch:{ all -> 0x003e }
            monitor-exit(r6)
            r7 = 1
            return r7
        L_0x003c:
            monitor-exit(r6)
            return r1
        L_0x003e:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.a.w(okio.ByteString, int):boolean");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        if (r1 == -1) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001e, code lost:
        o(new java.net.SocketTimeoutException("sent ping but didn't receive pong within " + r7.f93991d + "ms (after " + (r1 - 1) + " successful ping/pongs)"), (okhttp3.d0) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0047, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r0.e(okio.ByteString.EMPTY);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004f, code lost:
        o(r0, (okhttp3.d0) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void A() {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.f94006s     // Catch:{ all -> 0x0053 }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r7)     // Catch:{ all -> 0x0053 }
            return
        L_0x0007:
            okhttp3.internal.ws.d r0 = r7.f93996i     // Catch:{ all -> 0x0053 }
            boolean r1 = r7.f94010w     // Catch:{ all -> 0x0053 }
            r2 = -1
            if (r1 == 0) goto L_0x0011
            int r1 = r7.f94007t     // Catch:{ all -> 0x0053 }
            goto L_0x0012
        L_0x0011:
            r1 = r2
        L_0x0012:
            int r3 = r7.f94007t     // Catch:{ all -> 0x0053 }
            r4 = 1
            int r3 = r3 + r4
            r7.f94007t = r3     // Catch:{ all -> 0x0053 }
            r7.f94010w = r4     // Catch:{ all -> 0x0053 }
            monitor-exit(r7)     // Catch:{ all -> 0x0053 }
            r3 = 0
            if (r1 == r2) goto L_0x0048
            java.net.SocketTimeoutException r0 = new java.net.SocketTimeoutException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "sent ping but didn't receive pong within "
            r2.append(r5)
            long r5 = r7.f93991d
            r2.append(r5)
            java.lang.String r5 = "ms (after "
            r2.append(r5)
            int r1 = r1 - r4
            r2.append(r1)
            java.lang.String r1 = " successful ping/pongs)"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            r7.o(r0, r3)
            return
        L_0x0048:
            okio.ByteString r1 = okio.ByteString.EMPTY     // Catch:{ IOException -> 0x004e }
            r0.e(r1)     // Catch:{ IOException -> 0x004e }
            goto L_0x0052
        L_0x004e:
            r0 = move-exception
            r7.o(r0, r3)
        L_0x0052:
            return
        L_0x0053:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0053 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.a.A():void");
    }

    public boolean a(ByteString byteString) {
        if (byteString != null) {
            return w(byteString, 2);
        }
        throw new NullPointerException("bytes == null");
    }

    public boolean b(String str) {
        if (str != null) {
            return w(ByteString.encodeUtf8(str), 1);
        }
        throw new NullPointerException("text == null");
    }

    public void c(ByteString byteString) throws IOException {
        this.f93989b.e(this, byteString);
    }

    public void cancel() {
        this.f93993f.cancel();
    }

    public void d(String str) throws IOException {
        this.f93989b.d(this, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0023, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void e(okio.ByteString r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f94006s     // Catch:{ all -> 0x0024 }
            if (r0 != 0) goto L_0x0022
            boolean r0 = r1.f94002o     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0012
            java.util.ArrayDeque<java.lang.Object> r0 = r1.f94000m     // Catch:{ all -> 0x0024 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0012
            goto L_0x0022
        L_0x0012:
            java.util.ArrayDeque<okio.ByteString> r0 = r1.f93999l     // Catch:{ all -> 0x0024 }
            r0.add(r2)     // Catch:{ all -> 0x0024 }
            r1.v()     // Catch:{ all -> 0x0024 }
            int r2 = r1.f94008u     // Catch:{ all -> 0x0024 }
            int r2 = r2 + 1
            r1.f94008u = r2     // Catch:{ all -> 0x0024 }
            monitor-exit(r1)
            return
        L_0x0022:
            monitor-exit(r1)
            return
        L_0x0024:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.a.e(okio.ByteString):void");
    }

    public synchronized long f() {
        return this.f94001n;
    }

    public synchronized void g(ByteString byteString) {
        this.f94009v++;
        this.f94010w = false;
    }

    public boolean h(int i10, String str) {
        return l(i10, str, f93987z);
    }

    public void i(int i10, String str) {
        g gVar;
        if (i10 != -1) {
            synchronized (this) {
                if (this.f94004q == -1) {
                    this.f94004q = i10;
                    this.f94005r = str;
                    gVar = null;
                    if (this.f94002o && this.f94000m.isEmpty()) {
                        g gVar2 = this.f93998k;
                        this.f93998k = gVar;
                        ScheduledFuture<?> scheduledFuture = this.f94003p;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.f93997j.shutdown();
                        gVar = gVar2;
                    }
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            try {
                this.f93989b.b(this, i10, str);
                if (gVar != null) {
                    this.f93989b.a(this, i10, str);
                }
            } finally {
                okhttp3.internal.c.g(gVar);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* access modifiers changed from: package-private */
    public void j(int i10, TimeUnit timeUnit) throws InterruptedException {
        this.f93997j.awaitTermination((long) i10, timeUnit);
    }

    /* access modifiers changed from: package-private */
    public void k(d0 d0Var) throws ProtocolException {
        if (d0Var.h() == 101) {
            String l10 = d0Var.l("Connection");
            if ("Upgrade".equalsIgnoreCase(l10)) {
                String l11 = d0Var.l("Upgrade");
                if ("websocket".equalsIgnoreCase(l11)) {
                    String l12 = d0Var.l("Sec-WebSocket-Accept");
                    String base64 = ByteString.encodeUtf8(this.f93992e + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
                    if (!base64.equals(l12)) {
                        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + base64 + "' but was '" + l12 + "'");
                    }
                    return;
                }
                throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + l11 + "'");
            }
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + l10 + "'");
        }
        throw new ProtocolException("Expected HTTP 101 response but was '" + d0Var.h() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + d0Var.z() + "'");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004a, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean l(int r6, java.lang.String r7, long r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            okhttp3.internal.ws.b.d(r6)     // Catch:{ all -> 0x004c }
            if (r7 == 0) goto L_0x002d
            okio.ByteString r0 = okio.ByteString.encodeUtf8(r7)     // Catch:{ all -> 0x004c }
            int r1 = r0.size()     // Catch:{ all -> 0x004c }
            long r1 = (long) r1     // Catch:{ all -> 0x004c }
            r3 = 123(0x7b, double:6.1E-322)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x0016
            goto L_0x002e
        L_0x0016:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x004c }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x004c }
            r8.<init>()     // Catch:{ all -> 0x004c }
            java.lang.String r9 = "reason.size() > 123: "
            r8.append(r9)     // Catch:{ all -> 0x004c }
            r8.append(r7)     // Catch:{ all -> 0x004c }
            java.lang.String r7 = r8.toString()     // Catch:{ all -> 0x004c }
            r6.<init>(r7)     // Catch:{ all -> 0x004c }
            throw r6     // Catch:{ all -> 0x004c }
        L_0x002d:
            r0 = 0
        L_0x002e:
            boolean r7 = r5.f94006s     // Catch:{ all -> 0x004c }
            if (r7 != 0) goto L_0x0049
            boolean r7 = r5.f94002o     // Catch:{ all -> 0x004c }
            if (r7 == 0) goto L_0x0037
            goto L_0x0049
        L_0x0037:
            r7 = 1
            r5.f94002o = r7     // Catch:{ all -> 0x004c }
            java.util.ArrayDeque<java.lang.Object> r1 = r5.f94000m     // Catch:{ all -> 0x004c }
            okhttp3.internal.ws.a$d r2 = new okhttp3.internal.ws.a$d     // Catch:{ all -> 0x004c }
            r2.<init>(r6, r0, r8)     // Catch:{ all -> 0x004c }
            r1.add(r2)     // Catch:{ all -> 0x004c }
            r5.v()     // Catch:{ all -> 0x004c }
            monitor-exit(r5)
            return r7
        L_0x0049:
            monitor-exit(r5)
            r6 = 0
            return r6
        L_0x004c:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.a.l(int, java.lang.String, long):boolean");
    }

    public b0 m() {
        return this.f93988a;
    }

    public void n(z zVar) {
        z d10 = zVar.v().p(r.f94136a).y(f93985x).d();
        b0 b10 = this.f93988a.h().h("Upgrade", "websocket").h("Connection", "Upgrade").h(HttpHeaders.Names.SEC_WEBSOCKET_KEY, this.f93992e).h(HttpHeaders.Names.SEC_WEBSOCKET_VERSION, "13").b();
        okhttp3.e k10 = okhttp3.internal.a.f93480a.k(d10, b10);
        this.f93993f = k10;
        k10.timeout().b();
        this.f93993f.Q5(new b(b10));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r3.f93989b.c(r3, r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0027, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0028, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0029, code lost:
        okhttp3.internal.c.g(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002c, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o(java.lang.Exception r4, @javax.annotation.Nullable okhttp3.d0 r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f94006s     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r3)     // Catch:{ all -> 0x002d }
            return
        L_0x0007:
            r0 = 1
            r3.f94006s = r0     // Catch:{ all -> 0x002d }
            okhttp3.internal.ws.a$g r0 = r3.f93998k     // Catch:{ all -> 0x002d }
            r1 = 0
            r3.f93998k = r1     // Catch:{ all -> 0x002d }
            java.util.concurrent.ScheduledFuture<?> r1 = r3.f94003p     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x0017
            r2 = 0
            r1.cancel(r2)     // Catch:{ all -> 0x002d }
        L_0x0017:
            java.util.concurrent.ScheduledExecutorService r1 = r3.f93997j     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x001e
            r1.shutdown()     // Catch:{ all -> 0x002d }
        L_0x001e:
            monitor-exit(r3)     // Catch:{ all -> 0x002d }
            okhttp3.h0 r1 = r3.f93989b     // Catch:{ all -> 0x0028 }
            r1.c(r3, r4, r5)     // Catch:{ all -> 0x0028 }
            okhttp3.internal.c.g(r0)
            return
        L_0x0028:
            r4 = move-exception
            okhttp3.internal.c.g(r0)
            throw r4
        L_0x002d:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x002d }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.a.o(java.lang.Exception, okhttp3.d0):void");
    }

    public void p(String str, g gVar) throws IOException {
        synchronized (this) {
            this.f93998k = gVar;
            this.f93996i = new d(gVar.f94021a, gVar.f94023c, this.f93990c);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, okhttp3.internal.c.H(str, false));
            this.f93997j = scheduledThreadPoolExecutor;
            if (this.f93991d != 0) {
                f fVar = new f();
                long j10 = this.f93991d;
                scheduledThreadPoolExecutor.scheduleAtFixedRate(fVar, j10, j10, TimeUnit.MILLISECONDS);
            }
            if (!this.f94000m.isEmpty()) {
                v();
            }
        }
        this.f93995h = new c(gVar.f94021a, gVar.f94022b, this);
    }

    public void q() throws IOException {
        while (this.f94004q == -1) {
            this.f93995h.a();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean r(okio.ByteString r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f94006s     // Catch:{ all -> 0x0020 }
            if (r0 != 0) goto L_0x001d
            boolean r0 = r1.f94002o     // Catch:{ all -> 0x0020 }
            if (r0 == 0) goto L_0x0012
            java.util.ArrayDeque<java.lang.Object> r0 = r1.f94000m     // Catch:{ all -> 0x0020 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0020 }
            if (r0 == 0) goto L_0x0012
            goto L_0x001d
        L_0x0012:
            java.util.ArrayDeque<okio.ByteString> r0 = r1.f93999l     // Catch:{ all -> 0x0020 }
            r0.add(r2)     // Catch:{ all -> 0x0020 }
            r1.v()     // Catch:{ all -> 0x0020 }
            monitor-exit(r1)
            r2 = 1
            return r2
        L_0x001d:
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x0020:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.a.r(okio.ByteString):boolean");
    }

    /* access modifiers changed from: package-private */
    public boolean s() throws IOException {
        try {
            this.f93995h.a();
            return this.f94004q == -1;
        } catch (Exception e10) {
            o(e10, (d0) null);
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized int t() {
        return this.f94008u;
    }

    /* access modifiers changed from: package-private */
    public synchronized int u() {
        return this.f94009v;
    }

    /* access modifiers changed from: package-private */
    public synchronized int x() {
        return this.f94007t;
    }

    /* access modifiers changed from: package-private */
    public void y() throws InterruptedException {
        ScheduledFuture<?> scheduledFuture = this.f94003p;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f93997j.shutdown();
        this.f93997j.awaitTermination(10, TimeUnit.SECONDS);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: okhttp3.internal.ws.a$d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: okhttp3.internal.ws.a$e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: okhttp3.internal.ws.a$e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: okhttp3.internal.ws.a$d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: okhttp3.internal.ws.a$d} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0053, code lost:
        if (r2 == null) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r0.f(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005b, code lost:
        if ((r3 instanceof okhttp3.internal.ws.a.e) == false) goto L_0x0089;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005d, code lost:
        r1 = r3.f94019b;
        r0 = okio.o.c(r0.a(r3.f94018a, (long) r1.size()));
        r0.D3(r1);
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0079, code lost:
        monitor-enter(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r11.f94001n -= (long) r1.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0084, code lost:
        monitor-exit(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008b, code lost:
        if ((r3 instanceof okhttp3.internal.ws.a.d) == false) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x008d, code lost:
        r3 = (okhttp3.internal.ws.a.d) r3;
        r0.b(r3.f94015a, r3.f94016b);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0096, code lost:
        if (r4 == null) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0098, code lost:
        r11.f93989b.a(r11, r1, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x009d, code lost:
        okhttp3.internal.c.g(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a1, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00a7, code lost:
        throw new java.lang.AssertionError();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a8, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00a9, code lost:
        okhttp3.internal.c.g(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ac, code lost:
        throw r0;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean z() throws java.io.IOException {
        /*
            r11 = this;
            monitor-enter(r11)
            boolean r0 = r11.f94006s     // Catch:{ all -> 0x00ad }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r11)     // Catch:{ all -> 0x00ad }
            return r1
        L_0x0008:
            okhttp3.internal.ws.d r0 = r11.f93996i     // Catch:{ all -> 0x00ad }
            java.util.ArrayDeque<okio.ByteString> r2 = r11.f93999l     // Catch:{ all -> 0x00ad }
            java.lang.Object r2 = r2.poll()     // Catch:{ all -> 0x00ad }
            okio.ByteString r2 = (okio.ByteString) r2     // Catch:{ all -> 0x00ad }
            r3 = 0
            r4 = -1
            if (r2 != 0) goto L_0x004f
            java.util.ArrayDeque<java.lang.Object> r5 = r11.f94000m     // Catch:{ all -> 0x00ad }
            java.lang.Object r5 = r5.poll()     // Catch:{ all -> 0x00ad }
            boolean r6 = r5 instanceof okhttp3.internal.ws.a.d     // Catch:{ all -> 0x00ad }
            if (r6 == 0) goto L_0x0046
            int r1 = r11.f94004q     // Catch:{ all -> 0x00ad }
            java.lang.String r6 = r11.f94005r     // Catch:{ all -> 0x00ad }
            if (r1 == r4) goto L_0x0030
            okhttp3.internal.ws.a$g r4 = r11.f93998k     // Catch:{ all -> 0x00ad }
            r11.f93998k = r3     // Catch:{ all -> 0x00ad }
            java.util.concurrent.ScheduledExecutorService r3 = r11.f93997j     // Catch:{ all -> 0x00ad }
            r3.shutdown()     // Catch:{ all -> 0x00ad }
            goto L_0x004d
        L_0x0030:
            java.util.concurrent.ScheduledExecutorService r4 = r11.f93997j     // Catch:{ all -> 0x00ad }
            okhttp3.internal.ws.a$c r7 = new okhttp3.internal.ws.a$c     // Catch:{ all -> 0x00ad }
            r7.<init>()     // Catch:{ all -> 0x00ad }
            r8 = r5
            okhttp3.internal.ws.a$d r8 = (okhttp3.internal.ws.a.d) r8     // Catch:{ all -> 0x00ad }
            long r8 = r8.f94017c     // Catch:{ all -> 0x00ad }
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x00ad }
            java.util.concurrent.ScheduledFuture r4 = r4.schedule(r7, r8, r10)     // Catch:{ all -> 0x00ad }
            r11.f94003p = r4     // Catch:{ all -> 0x00ad }
            r4 = r3
            goto L_0x004d
        L_0x0046:
            if (r5 != 0) goto L_0x004a
            monitor-exit(r11)     // Catch:{ all -> 0x00ad }
            return r1
        L_0x004a:
            r6 = r3
            r1 = r4
            r4 = r6
        L_0x004d:
            r3 = r5
            goto L_0x0052
        L_0x004f:
            r6 = r3
            r1 = r4
            r4 = r6
        L_0x0052:
            monitor-exit(r11)     // Catch:{ all -> 0x00ad }
            if (r2 == 0) goto L_0x0059
            r0.f(r2)     // Catch:{ all -> 0x00a8 }
            goto L_0x009d
        L_0x0059:
            boolean r2 = r3 instanceof okhttp3.internal.ws.a.e     // Catch:{ all -> 0x00a8 }
            if (r2 == 0) goto L_0x0089
            r1 = r3
            okhttp3.internal.ws.a$e r1 = (okhttp3.internal.ws.a.e) r1     // Catch:{ all -> 0x00a8 }
            okio.ByteString r1 = r1.f94019b     // Catch:{ all -> 0x00a8 }
            okhttp3.internal.ws.a$e r3 = (okhttp3.internal.ws.a.e) r3     // Catch:{ all -> 0x00a8 }
            int r2 = r3.f94018a     // Catch:{ all -> 0x00a8 }
            int r3 = r1.size()     // Catch:{ all -> 0x00a8 }
            long r5 = (long) r3     // Catch:{ all -> 0x00a8 }
            okio.x r0 = r0.a(r2, r5)     // Catch:{ all -> 0x00a8 }
            okio.d r0 = okio.o.c(r0)     // Catch:{ all -> 0x00a8 }
            r0.D3(r1)     // Catch:{ all -> 0x00a8 }
            r0.close()     // Catch:{ all -> 0x00a8 }
            monitor-enter(r11)     // Catch:{ all -> 0x00a8 }
            long r2 = r11.f94001n     // Catch:{ all -> 0x0086 }
            int r0 = r1.size()     // Catch:{ all -> 0x0086 }
            long r0 = (long) r0     // Catch:{ all -> 0x0086 }
            long r2 = r2 - r0
            r11.f94001n = r2     // Catch:{ all -> 0x0086 }
            monitor-exit(r11)     // Catch:{ all -> 0x0086 }
            goto L_0x009d
        L_0x0086:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x0086 }
            throw r0     // Catch:{ all -> 0x00a8 }
        L_0x0089:
            boolean r2 = r3 instanceof okhttp3.internal.ws.a.d     // Catch:{ all -> 0x00a8 }
            if (r2 == 0) goto L_0x00a2
            okhttp3.internal.ws.a$d r3 = (okhttp3.internal.ws.a.d) r3     // Catch:{ all -> 0x00a8 }
            int r2 = r3.f94015a     // Catch:{ all -> 0x00a8 }
            okio.ByteString r3 = r3.f94016b     // Catch:{ all -> 0x00a8 }
            r0.b(r2, r3)     // Catch:{ all -> 0x00a8 }
            if (r4 == 0) goto L_0x009d
            okhttp3.h0 r0 = r11.f93989b     // Catch:{ all -> 0x00a8 }
            r0.a(r11, r1, r6)     // Catch:{ all -> 0x00a8 }
        L_0x009d:
            okhttp3.internal.c.g(r4)
            r0 = 1
            return r0
        L_0x00a2:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch:{ all -> 0x00a8 }
            r0.<init>()     // Catch:{ all -> 0x00a8 }
            throw r0     // Catch:{ all -> 0x00a8 }
        L_0x00a8:
            r0 = move-exception
            okhttp3.internal.c.g(r4)
            throw r0
        L_0x00ad:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x00ad }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.a.z():boolean");
    }
}
