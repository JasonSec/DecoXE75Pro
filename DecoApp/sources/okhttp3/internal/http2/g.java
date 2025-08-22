package okhttp3.internal.http2;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.internal.http2.a;
import okhttp3.u;
import okio.e;
import okio.x;
import okio.y;
import okio.z;

public final class g {

    /* renamed from: m  reason: collision with root package name */
    static final /* synthetic */ boolean f93878m = false;

    /* renamed from: a  reason: collision with root package name */
    long f93879a = 0;

    /* renamed from: b  reason: collision with root package name */
    long f93880b;

    /* renamed from: c  reason: collision with root package name */
    final int f93881c;

    /* renamed from: d  reason: collision with root package name */
    final e f93882d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Deque<u> f93883e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public a.C0594a f93884f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f93885g;

    /* renamed from: h  reason: collision with root package name */
    private final b f93886h;

    /* renamed from: i  reason: collision with root package name */
    final a f93887i;

    /* renamed from: j  reason: collision with root package name */
    final c f93888j;

    /* renamed from: k  reason: collision with root package name */
    final c f93889k;

    /* renamed from: l  reason: collision with root package name */
    ErrorCode f93890l;

    final class a implements x {

        /* renamed from: e  reason: collision with root package name */
        private static final long f93891e = 16384;

        /* renamed from: f  reason: collision with root package name */
        static final /* synthetic */ boolean f93892f = false;

        /* renamed from: a  reason: collision with root package name */
        private final okio.c f93893a = new okio.c();

        /* renamed from: b  reason: collision with root package name */
        boolean f93894b;

        /* renamed from: c  reason: collision with root package name */
        boolean f93895c;

        a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
            r1.f93889k.x();
            r11.f93896d.e();
            r9 = java.lang.Math.min(r11.f93896d.f93880b, r11.f93893a.x1());
            r1 = r11.f93896d;
            r1.f93880b -= r9;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void a(boolean r12) throws java.io.IOException {
            /*
                r11 = this;
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this
                monitor-enter(r0)
                okhttp3.internal.http2.g r1 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x007e }
                okhttp3.internal.http2.g$c r1 = r1.f93889k     // Catch:{ all -> 0x007e }
                r1.n()     // Catch:{ all -> 0x007e }
            L_0x000a:
                okhttp3.internal.http2.g r1 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x0075 }
                long r2 = r1.f93880b     // Catch:{ all -> 0x0075 }
                r4 = 0
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 > 0) goto L_0x0024
                boolean r2 = r11.f93895c     // Catch:{ all -> 0x0075 }
                if (r2 != 0) goto L_0x0024
                boolean r2 = r11.f93894b     // Catch:{ all -> 0x0075 }
                if (r2 != 0) goto L_0x0024
                okhttp3.internal.http2.ErrorCode r2 = r1.f93890l     // Catch:{ all -> 0x0075 }
                if (r2 != 0) goto L_0x0024
                r1.w()     // Catch:{ all -> 0x0075 }
                goto L_0x000a
            L_0x0024:
                okhttp3.internal.http2.g$c r1 = r1.f93889k     // Catch:{ all -> 0x007e }
                r1.x()     // Catch:{ all -> 0x007e }
                okhttp3.internal.http2.g r1 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x007e }
                r1.e()     // Catch:{ all -> 0x007e }
                okhttp3.internal.http2.g r1 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x007e }
                long r1 = r1.f93880b     // Catch:{ all -> 0x007e }
                okio.c r3 = r11.f93893a     // Catch:{ all -> 0x007e }
                long r3 = r3.x1()     // Catch:{ all -> 0x007e }
                long r9 = java.lang.Math.min(r1, r3)     // Catch:{ all -> 0x007e }
                okhttp3.internal.http2.g r1 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x007e }
                long r2 = r1.f93880b     // Catch:{ all -> 0x007e }
                long r2 = r2 - r9
                r1.f93880b = r2     // Catch:{ all -> 0x007e }
                monitor-exit(r0)     // Catch:{ all -> 0x007e }
                okhttp3.internal.http2.g$c r0 = r1.f93889k
                r0.n()
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x006c }
                okhttp3.internal.http2.e r5 = r0.f93882d     // Catch:{ all -> 0x006c }
                int r6 = r0.f93881c     // Catch:{ all -> 0x006c }
                if (r12 == 0) goto L_0x005d
                okio.c r12 = r11.f93893a     // Catch:{ all -> 0x006c }
                long r0 = r12.x1()     // Catch:{ all -> 0x006c }
                int r12 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r12 != 0) goto L_0x005d
                r12 = 1
                goto L_0x005e
            L_0x005d:
                r12 = 0
            L_0x005e:
                r7 = r12
                okio.c r8 = r11.f93893a     // Catch:{ all -> 0x006c }
                r5.v1(r6, r7, r8, r9)     // Catch:{ all -> 0x006c }
                okhttp3.internal.http2.g r12 = okhttp3.internal.http2.g.this
                okhttp3.internal.http2.g$c r12 = r12.f93889k
                r12.x()
                return
            L_0x006c:
                r12 = move-exception
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this
                okhttp3.internal.http2.g$c r0 = r0.f93889k
                r0.x()
                throw r12
            L_0x0075:
                r12 = move-exception
                okhttp3.internal.http2.g r1 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x007e }
                okhttp3.internal.http2.g$c r1 = r1.f93889k     // Catch:{ all -> 0x007e }
                r1.x()     // Catch:{ all -> 0x007e }
                throw r12     // Catch:{ all -> 0x007e }
            L_0x007e:
                r12 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x007e }
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.g.a.a(boolean):void");
        }

        public void R0(okio.c cVar, long j10) throws IOException {
            this.f93893a.R0(cVar, j10);
            while (this.f93893a.x1() >= 16384) {
                a(false);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x001d, code lost:
            if (r8.f93893a.x1() <= 0) goto L_0x002d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0027, code lost:
            if (r8.f93893a.x1() <= 0) goto L_0x003a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0029, code lost:
            a(true);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x002d, code lost:
            r0 = r8.f93896d;
            r0.f93882d.v1(r0.f93881c, true, (okio.c) null, 0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x003a, code lost:
            r2 = r8.f93896d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x003c, code lost:
            monitor-enter(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            r8.f93894b = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x003f, code lost:
            monitor-exit(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0040, code lost:
            r8.f93896d.f93882d.flush();
            r8.f93896d.d();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x004c, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0011, code lost:
            if (r8.f93896d.f93887i.f93895c != false) goto L_0x003a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void close() throws java.io.IOException {
            /*
                r8 = this;
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this
                monitor-enter(r0)
                boolean r1 = r8.f93894b     // Catch:{ all -> 0x0050 }
                if (r1 == 0) goto L_0x0009
                monitor-exit(r0)     // Catch:{ all -> 0x0050 }
                return
            L_0x0009:
                monitor-exit(r0)     // Catch:{ all -> 0x0050 }
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this
                okhttp3.internal.http2.g$a r0 = r0.f93887i
                boolean r0 = r0.f93895c
                r1 = 1
                if (r0 != 0) goto L_0x003a
                okio.c r0 = r8.f93893a
                long r2 = r0.x1()
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L_0x002d
            L_0x001f:
                okio.c r0 = r8.f93893a
                long r2 = r0.x1()
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L_0x003a
                r8.a(r1)
                goto L_0x001f
            L_0x002d:
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this
                okhttp3.internal.http2.e r2 = r0.f93882d
                int r3 = r0.f93881c
                r4 = 1
                r5 = 0
                r6 = 0
                r2.v1(r3, r4, r5, r6)
            L_0x003a:
                okhttp3.internal.http2.g r2 = okhttp3.internal.http2.g.this
                monitor-enter(r2)
                r8.f93894b = r1     // Catch:{ all -> 0x004d }
                monitor-exit(r2)     // Catch:{ all -> 0x004d }
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this
                okhttp3.internal.http2.e r0 = r0.f93882d
                r0.flush()
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this
                r0.d()
                return
            L_0x004d:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x004d }
                throw r0
            L_0x0050:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0050 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.g.a.close():void");
        }

        public void flush() throws IOException {
            synchronized (g.this) {
                g.this.e();
            }
            while (this.f93893a.x1() > 0) {
                a(false);
                g.this.f93882d.flush();
            }
        }

        public z timeout() {
            return g.this.f93889k;
        }
    }

    private final class b implements y {

        /* renamed from: g  reason: collision with root package name */
        static final /* synthetic */ boolean f93897g = false;

        /* renamed from: a  reason: collision with root package name */
        private final okio.c f93898a = new okio.c();

        /* renamed from: b  reason: collision with root package name */
        private final okio.c f93899b = new okio.c();

        /* renamed from: c  reason: collision with root package name */
        private final long f93900c;

        /* renamed from: d  reason: collision with root package name */
        boolean f93901d;

        /* renamed from: e  reason: collision with root package name */
        boolean f93902e;

        b(long j10) {
            this.f93900c = j10;
        }

        private void c(long j10) {
            g.this.f93882d.l1(j10);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v33, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: okhttp3.u} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long J3(okio.c r17, long r18) throws java.io.IOException {
            /*
                r16 = this;
                r1 = r16
                r2 = r18
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 < 0) goto L_0x00e0
            L_0x000a:
                okhttp3.internal.http2.g r6 = okhttp3.internal.http2.g.this
                monitor-enter(r6)
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00dd }
                okhttp3.internal.http2.g$c r0 = r0.f93888j     // Catch:{ all -> 0x00dd }
                r0.n()     // Catch:{ all -> 0x00dd }
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00d4 }
                okhttp3.internal.http2.ErrorCode r7 = r0.f93890l     // Catch:{ all -> 0x00d4 }
                if (r7 == 0) goto L_0x001b
                goto L_0x001c
            L_0x001b:
                r7 = 0
            L_0x001c:
                boolean r9 = r1.f93901d     // Catch:{ all -> 0x00d4 }
                if (r9 != 0) goto L_0x00cc
                java.util.Deque r0 = r0.f93883e     // Catch:{ all -> 0x00d4 }
                boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x00d4 }
                if (r0 != 0) goto L_0x0049
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00d4 }
                okhttp3.internal.http2.a$a r0 = r0.f93884f     // Catch:{ all -> 0x00d4 }
                if (r0 == 0) goto L_0x0049
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00d4 }
                java.util.Deque r0 = r0.f93883e     // Catch:{ all -> 0x00d4 }
                java.lang.Object r0 = r0.removeFirst()     // Catch:{ all -> 0x00d4 }
                r8 = r0
                okhttp3.u r8 = (okhttp3.u) r8     // Catch:{ all -> 0x00d4 }
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00d4 }
                okhttp3.internal.http2.a$a r0 = r0.f93884f     // Catch:{ all -> 0x00d4 }
                r13 = r17
                r10 = r0
                goto L_0x00a6
            L_0x0049:
                okio.c r0 = r1.f93899b     // Catch:{ all -> 0x00d4 }
                long r11 = r0.x1()     // Catch:{ all -> 0x00d4 }
                int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
                if (r0 <= 0) goto L_0x008d
                okio.c r0 = r1.f93899b     // Catch:{ all -> 0x00d4 }
                long r11 = r0.x1()     // Catch:{ all -> 0x00d4 }
                long r11 = java.lang.Math.min(r2, r11)     // Catch:{ all -> 0x00d4 }
                r13 = r17
                long r11 = r0.J3(r13, r11)     // Catch:{ all -> 0x00d4 }
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00d4 }
                long r14 = r0.f93879a     // Catch:{ all -> 0x00d4 }
                long r14 = r14 + r11
                r0.f93879a = r14     // Catch:{ all -> 0x00d4 }
                if (r7 != 0) goto L_0x008a
                okhttp3.internal.http2.e r0 = r0.f93882d     // Catch:{ all -> 0x00d4 }
                okhttp3.internal.http2.k r0 = r0.f93817t     // Catch:{ all -> 0x00d4 }
                int r0 = r0.e()     // Catch:{ all -> 0x00d4 }
                int r0 = r0 / 2
                long r8 = (long) r0     // Catch:{ all -> 0x00d4 }
                int r0 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
                if (r0 < 0) goto L_0x008a
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00d4 }
                okhttp3.internal.http2.e r8 = r0.f93882d     // Catch:{ all -> 0x00d4 }
                int r9 = r0.f93881c     // Catch:{ all -> 0x00d4 }
                long r14 = r0.f93879a     // Catch:{ all -> 0x00d4 }
                r8.o2(r9, r14)     // Catch:{ all -> 0x00d4 }
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00d4 }
                r0.f93879a = r4     // Catch:{ all -> 0x00d4 }
            L_0x008a:
                r8 = 0
                r10 = 0
                goto L_0x00a8
            L_0x008d:
                r13 = r17
                boolean r0 = r1.f93902e     // Catch:{ all -> 0x00d4 }
                if (r0 != 0) goto L_0x00a4
                if (r7 != 0) goto L_0x00a4
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00d4 }
                r0.w()     // Catch:{ all -> 0x00d4 }
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00dd }
                okhttp3.internal.http2.g$c r0 = r0.f93888j     // Catch:{ all -> 0x00dd }
                r0.x()     // Catch:{ all -> 0x00dd }
                monitor-exit(r6)     // Catch:{ all -> 0x00dd }
                goto L_0x000a
            L_0x00a4:
                r8 = 0
                r10 = 0
            L_0x00a6:
                r11 = -1
            L_0x00a8:
                okhttp3.internal.http2.g r0 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00dd }
                okhttp3.internal.http2.g$c r0 = r0.f93888j     // Catch:{ all -> 0x00dd }
                r0.x()     // Catch:{ all -> 0x00dd }
                monitor-exit(r6)     // Catch:{ all -> 0x00dd }
                if (r8 == 0) goto L_0x00b9
                if (r10 == 0) goto L_0x00b9
                r10.a(r8)
                goto L_0x000a
            L_0x00b9:
                r2 = -1
                int r0 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
                if (r0 == 0) goto L_0x00c3
                r1.c(r11)
                return r11
            L_0x00c3:
                if (r7 != 0) goto L_0x00c6
                return r2
            L_0x00c6:
                okhttp3.internal.http2.StreamResetException r0 = new okhttp3.internal.http2.StreamResetException
                r0.<init>(r7)
                throw r0
            L_0x00cc:
                java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x00d4 }
                java.lang.String r2 = "stream closed"
                r0.<init>(r2)     // Catch:{ all -> 0x00d4 }
                throw r0     // Catch:{ all -> 0x00d4 }
            L_0x00d4:
                r0 = move-exception
                okhttp3.internal.http2.g r2 = okhttp3.internal.http2.g.this     // Catch:{ all -> 0x00dd }
                okhttp3.internal.http2.g$c r2 = r2.f93888j     // Catch:{ all -> 0x00dd }
                r2.x()     // Catch:{ all -> 0x00dd }
                throw r0     // Catch:{ all -> 0x00dd }
            L_0x00dd:
                r0 = move-exception
                monitor-exit(r6)     // Catch:{ all -> 0x00dd }
                throw r0
            L_0x00e0:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "byteCount < 0: "
                r4.append(r5)
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                r0.<init>(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.g.b.J3(okio.c, long):long");
        }

        /* access modifiers changed from: package-private */
        public void a(e eVar, long j10) throws IOException {
            boolean z10;
            boolean z11;
            boolean z12;
            long j11;
            while (j10 > 0) {
                synchronized (g.this) {
                    z10 = this.f93902e;
                    z11 = true;
                    z12 = this.f93899b.x1() + j10 > this.f93900c;
                }
                if (z12) {
                    eVar.skip(j10);
                    g.this.h(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                } else if (z10) {
                    eVar.skip(j10);
                    return;
                } else {
                    long J3 = eVar.J3(this.f93898a, j10);
                    if (J3 != -1) {
                        j10 -= J3;
                        synchronized (g.this) {
                            if (this.f93901d) {
                                j11 = this.f93898a.x1();
                                this.f93898a.a();
                            } else {
                                if (this.f93899b.x1() != 0) {
                                    z11 = false;
                                }
                                this.f93899b.U0(this.f93898a);
                                if (z11) {
                                    g.this.notifyAll();
                                }
                                j11 = 0;
                            }
                        }
                        if (j11 > 0) {
                            c(j11);
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            }
        }

        public void close() throws IOException {
            long x12;
            a.C0594a aVar;
            ArrayList<u> arrayList;
            synchronized (g.this) {
                this.f93901d = true;
                x12 = this.f93899b.x1();
                this.f93899b.a();
                if (g.this.f93883e.isEmpty() || g.this.f93884f == null) {
                    arrayList = null;
                    aVar = null;
                } else {
                    arrayList = new ArrayList<>(g.this.f93883e);
                    g.this.f93883e.clear();
                    aVar = g.this.f93884f;
                }
                g.this.notifyAll();
            }
            if (x12 > 0) {
                c(x12);
            }
            g.this.d();
            if (aVar != null) {
                for (u a10 : arrayList) {
                    aVar.a(a10);
                }
            }
        }

        public z timeout() {
            return g.this.f93888j;
        }
    }

    class c extends okio.a {
        c() {
        }

        /* access modifiers changed from: protected */
        public IOException r(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(RtspHeaders.Values.TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        /* access modifiers changed from: protected */
        public void w() {
            g.this.h(ErrorCode.CANCEL);
            g.this.f93882d.D0();
        }

        public void x() throws IOException {
            if (q()) {
                throw r((IOException) null);
            }
        }
    }

    g(int i10, e eVar, boolean z10, boolean z11, @Nullable u uVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f93883e = arrayDeque;
        this.f93888j = new c();
        this.f93889k = new c();
        this.f93890l = null;
        if (eVar != null) {
            this.f93881c = i10;
            this.f93882d = eVar;
            this.f93880b = (long) eVar.f93818u.e();
            b bVar = new b((long) eVar.f93817t.e());
            this.f93886h = bVar;
            a aVar = new a();
            this.f93887i = aVar;
            bVar.f93902e = z11;
            aVar.f93895c = z10;
            if (uVar != null) {
                arrayDeque.add(uVar);
            }
            if (n() && uVar != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            } else if (!n() && uVar == null) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            throw new NullPointerException("connection == null");
        }
    }

    private boolean g(ErrorCode errorCode) {
        synchronized (this) {
            if (this.f93890l != null) {
                return false;
            }
            if (this.f93886h.f93902e && this.f93887i.f93895c) {
                return false;
            }
            this.f93890l = errorCode;
            notifyAll();
            this.f93882d.x0(this.f93881c);
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public void c(long j10) {
        this.f93880b += j10;
        if (j10 > 0) {
            notifyAll();
        }
    }

    /* access modifiers changed from: package-private */
    public void d() throws IOException {
        boolean z10;
        boolean o10;
        synchronized (this) {
            b bVar = this.f93886h;
            if (!bVar.f93902e && bVar.f93901d) {
                a aVar = this.f93887i;
                if (aVar.f93895c || aVar.f93894b) {
                    z10 = true;
                    o10 = o();
                }
            }
            z10 = false;
            o10 = o();
        }
        if (z10) {
            f(ErrorCode.CANCEL);
        } else if (!o10) {
            this.f93882d.x0(this.f93881c);
        }
    }

    /* access modifiers changed from: package-private */
    public void e() throws IOException {
        a aVar = this.f93887i;
        if (aVar.f93894b) {
            throw new IOException("stream closed");
        } else if (aVar.f93895c) {
            throw new IOException("stream finished");
        } else if (this.f93890l != null) {
            throw new StreamResetException(this.f93890l);
        }
    }

    public void f(ErrorCode errorCode) throws IOException {
        if (g(errorCode)) {
            this.f93882d.X1(this.f93881c, errorCode);
        }
    }

    public void h(ErrorCode errorCode) {
        if (g(errorCode)) {
            this.f93882d.j2(this.f93881c, errorCode);
        }
    }

    public e i() {
        return this.f93882d;
    }

    public synchronized ErrorCode j() {
        return this.f93890l;
    }

    public int k() {
        return this.f93881c;
    }

    public x l() {
        synchronized (this) {
            if (!this.f93885g) {
                if (!n()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            }
        }
        return this.f93887i;
    }

    public y m() {
        return this.f93886h;
    }

    public boolean n() {
        return this.f93882d.f93798a == ((this.f93881c & 1) == 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0023, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean o() {
        /*
            r3 = this;
            monitor-enter(r3)
            okhttp3.internal.http2.ErrorCode r0 = r3.f93890l     // Catch:{ all -> 0x0025 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r3)
            return r1
        L_0x0008:
            okhttp3.internal.http2.g$b r0 = r3.f93886h     // Catch:{ all -> 0x0025 }
            boolean r2 = r0.f93902e     // Catch:{ all -> 0x0025 }
            if (r2 != 0) goto L_0x0012
            boolean r0 = r0.f93901d     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0022
        L_0x0012:
            okhttp3.internal.http2.g$a r0 = r3.f93887i     // Catch:{ all -> 0x0025 }
            boolean r2 = r0.f93895c     // Catch:{ all -> 0x0025 }
            if (r2 != 0) goto L_0x001c
            boolean r0 = r0.f93894b     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0022
        L_0x001c:
            boolean r0 = r3.f93885g     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0022
            monitor-exit(r3)
            return r1
        L_0x0022:
            monitor-exit(r3)
            r0 = 1
            return r0
        L_0x0025:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.g.o():boolean");
    }

    public z p() {
        return this.f93888j;
    }

    /* access modifiers changed from: package-private */
    public void q(e eVar, int i10) throws IOException {
        this.f93886h.a(eVar, (long) i10);
    }

    /* access modifiers changed from: package-private */
    public void r() {
        boolean o10;
        synchronized (this) {
            this.f93886h.f93902e = true;
            o10 = o();
            notifyAll();
        }
        if (!o10) {
            this.f93882d.x0(this.f93881c);
        }
    }

    /* access modifiers changed from: package-private */
    public void s(List<a> list) {
        boolean o10;
        synchronized (this) {
            this.f93885g = true;
            this.f93883e.add(okhttp3.internal.c.I(list));
            o10 = o();
            notifyAll();
        }
        if (!o10) {
            this.f93882d.x0(this.f93881c);
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized void t(ErrorCode errorCode) {
        if (this.f93890l == null) {
            this.f93890l = errorCode;
            notifyAll();
        }
    }

    public synchronized void u(a.C0594a aVar) {
        this.f93884f = aVar;
        if (!this.f93883e.isEmpty() && aVar != null) {
            notifyAll();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0035, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0036, code lost:
        r2.f93888j.x();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003b, code lost:
        throw r0;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized okhttp3.u v() throws java.io.IOException {
        /*
            r2 = this;
            monitor-enter(r2)
            okhttp3.internal.http2.g$c r0 = r2.f93888j     // Catch:{ all -> 0x003c }
            r0.n()     // Catch:{ all -> 0x003c }
        L_0x0006:
            java.util.Deque<okhttp3.u> r0 = r2.f93883e     // Catch:{ all -> 0x0035 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0016
            okhttp3.internal.http2.ErrorCode r0 = r2.f93890l     // Catch:{ all -> 0x0035 }
            if (r0 != 0) goto L_0x0016
            r2.w()     // Catch:{ all -> 0x0035 }
            goto L_0x0006
        L_0x0016:
            okhttp3.internal.http2.g$c r0 = r2.f93888j     // Catch:{ all -> 0x003c }
            r0.x()     // Catch:{ all -> 0x003c }
            java.util.Deque<okhttp3.u> r0 = r2.f93883e     // Catch:{ all -> 0x003c }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x003c }
            if (r0 != 0) goto L_0x002d
            java.util.Deque<okhttp3.u> r0 = r2.f93883e     // Catch:{ all -> 0x003c }
            java.lang.Object r0 = r0.removeFirst()     // Catch:{ all -> 0x003c }
            okhttp3.u r0 = (okhttp3.u) r0     // Catch:{ all -> 0x003c }
            monitor-exit(r2)
            return r0
        L_0x002d:
            okhttp3.internal.http2.StreamResetException r0 = new okhttp3.internal.http2.StreamResetException     // Catch:{ all -> 0x003c }
            okhttp3.internal.http2.ErrorCode r1 = r2.f93890l     // Catch:{ all -> 0x003c }
            r0.<init>(r1)     // Catch:{ all -> 0x003c }
            throw r0     // Catch:{ all -> 0x003c }
        L_0x0035:
            r0 = move-exception
            okhttp3.internal.http2.g$c r1 = r2.f93888j     // Catch:{ all -> 0x003c }
            r1.x()     // Catch:{ all -> 0x003c }
            throw r0     // Catch:{ all -> 0x003c }
        L_0x003c:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.g.v():okhttp3.u");
    }

    /* access modifiers changed from: package-private */
    public void w() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public void x(List<a> list, boolean z10) throws IOException {
        boolean z11;
        boolean z12;
        boolean z13;
        if (list != null) {
            synchronized (this) {
                z11 = true;
                this.f93885g = true;
                if (!z10) {
                    this.f93887i.f93895c = true;
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12;
            }
            if (!z12) {
                synchronized (this.f93882d) {
                    if (this.f93882d.f93816s != 0) {
                        z11 = false;
                    }
                }
                z12 = z11;
            }
            this.f93882d.W1(this.f93881c, z13, list);
            if (z12) {
                this.f93882d.flush();
                return;
            }
            return;
        }
        throw new NullPointerException("headers == null");
    }

    public z y() {
        return this.f93889k;
    }
}
