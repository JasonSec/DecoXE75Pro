package okio;

import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.IOException;
import javax.annotation.Nullable;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    final long f94333a;

    /* renamed from: b  reason: collision with root package name */
    final c f94334b = new c();

    /* renamed from: c  reason: collision with root package name */
    boolean f94335c;

    /* renamed from: d  reason: collision with root package name */
    boolean f94336d;

    /* renamed from: e  reason: collision with root package name */
    private final x f94337e = new a();

    /* renamed from: f  reason: collision with root package name */
    private final y f94338f = new b();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public x f94339g;

    final class a implements x {

        /* renamed from: a  reason: collision with root package name */
        final s f94340a = new s();

        a() {
        }

        public void R0(c cVar, long j10) throws IOException {
            x xVar;
            synchronized (r.this.f94334b) {
                if (!r.this.f94335c) {
                    while (true) {
                        if (j10 <= 0) {
                            xVar = null;
                            break;
                        } else if (r.this.f94339g != null) {
                            xVar = r.this.f94339g;
                            break;
                        } else {
                            r rVar = r.this;
                            if (!rVar.f94336d) {
                                long x12 = rVar.f94333a - rVar.f94334b.x1();
                                if (x12 == 0) {
                                    this.f94340a.k(r.this.f94334b);
                                } else {
                                    long min = Math.min(x12, j10);
                                    r.this.f94334b.R0(cVar, min);
                                    j10 -= min;
                                    r.this.f94334b.notifyAll();
                                }
                            } else {
                                throw new IOException("source is closed");
                            }
                        }
                    }
                } else {
                    throw new IllegalStateException(l.f58357d);
                }
            }
            if (xVar != null) {
                this.f94340a.m(xVar.timeout());
                try {
                    xVar.R0(cVar, j10);
                } finally {
                    this.f94340a.l();
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0041, code lost:
            if (r1 == null) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0043, code lost:
            r5.f94340a.m(r1.timeout());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
            r1.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0055, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0056, code lost:
            r5.f94340a.l();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x005b, code lost:
            throw r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void close() throws java.io.IOException {
            /*
                r5 = this;
                okio.r r0 = okio.r.this
                okio.c r0 = r0.f94334b
                monitor-enter(r0)
                okio.r r1 = okio.r.this     // Catch:{ all -> 0x005d }
                boolean r2 = r1.f94335c     // Catch:{ all -> 0x005d }
                if (r2 == 0) goto L_0x000d
                monitor-exit(r0)     // Catch:{ all -> 0x005d }
                return
            L_0x000d:
                okio.x r1 = r1.f94339g     // Catch:{ all -> 0x005d }
                if (r1 == 0) goto L_0x001a
                okio.r r1 = okio.r.this     // Catch:{ all -> 0x005d }
                okio.x r1 = r1.f94339g     // Catch:{ all -> 0x005d }
                goto L_0x0040
            L_0x001a:
                okio.r r1 = okio.r.this     // Catch:{ all -> 0x005d }
                boolean r2 = r1.f94336d     // Catch:{ all -> 0x005d }
                if (r2 == 0) goto L_0x0035
                okio.c r1 = r1.f94334b     // Catch:{ all -> 0x005d }
                long r1 = r1.x1()     // Catch:{ all -> 0x005d }
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 > 0) goto L_0x002d
                goto L_0x0035
            L_0x002d:
                java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x005d }
                java.lang.String r2 = "source is closed"
                r1.<init>(r2)     // Catch:{ all -> 0x005d }
                throw r1     // Catch:{ all -> 0x005d }
            L_0x0035:
                okio.r r1 = okio.r.this     // Catch:{ all -> 0x005d }
                r2 = 1
                r1.f94335c = r2     // Catch:{ all -> 0x005d }
                okio.c r1 = r1.f94334b     // Catch:{ all -> 0x005d }
                r1.notifyAll()     // Catch:{ all -> 0x005d }
                r1 = 0
            L_0x0040:
                monitor-exit(r0)     // Catch:{ all -> 0x005d }
                if (r1 == 0) goto L_0x005c
                okio.s r0 = r5.f94340a
                okio.z r2 = r1.timeout()
                r0.m(r2)
                r1.close()     // Catch:{ all -> 0x0055 }
                okio.s r0 = r5.f94340a
                r0.l()
                goto L_0x005c
            L_0x0055:
                r0 = move-exception
                okio.s r1 = r5.f94340a
                r1.l()
                throw r0
            L_0x005c:
                return
            L_0x005d:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x005d }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.r.a.close():void");
        }

        public void flush() throws IOException {
            x xVar;
            synchronized (r.this.f94334b) {
                r rVar = r.this;
                if (rVar.f94335c) {
                    throw new IllegalStateException(l.f58357d);
                } else if (rVar.f94339g != null) {
                    xVar = r.this.f94339g;
                } else {
                    r rVar2 = r.this;
                    if (rVar2.f94336d) {
                        if (rVar2.f94334b.x1() > 0) {
                            throw new IOException("source is closed");
                        }
                    }
                    xVar = null;
                }
            }
            if (xVar != null) {
                this.f94340a.m(xVar.timeout());
                try {
                    xVar.flush();
                } finally {
                    this.f94340a.l();
                }
            }
        }

        public z timeout() {
            return this.f94340a;
        }
    }

    final class b implements y {

        /* renamed from: a  reason: collision with root package name */
        final z f94342a = new z();

        b() {
        }

        public long J3(c cVar, long j10) throws IOException {
            synchronized (r.this.f94334b) {
                if (!r.this.f94336d) {
                    while (r.this.f94334b.x1() == 0) {
                        r rVar = r.this;
                        if (rVar.f94335c) {
                            return -1;
                        }
                        this.f94342a.k(rVar.f94334b);
                    }
                    long J3 = r.this.f94334b.J3(cVar, j10);
                    r.this.f94334b.notifyAll();
                    return J3;
                }
                throw new IllegalStateException(l.f58357d);
            }
        }

        public void close() throws IOException {
            synchronized (r.this.f94334b) {
                r rVar = r.this;
                rVar.f94336d = true;
                rVar.f94334b.notifyAll();
            }
        }

        public z timeout() {
            return this.f94342a;
        }
    }

    public r(long j10) {
        if (j10 >= 1) {
            this.f94333a = j10;
            return;
        }
        throw new IllegalArgumentException("maxBufferSize < 1: " + j10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r8.R0(r3, r3.f94277b);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002f, code lost:
        if (r1 == false) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0031, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0035, code lost:
        r8.flush();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0039, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003c, code lost:
        monitor-enter(r7.f94334b);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r7.f94336d = true;
        r7.f94334b.notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(okio.x r8) throws java.io.IOException {
        /*
            r7 = this;
        L_0x0000:
            okio.c r0 = r7.f94334b
            monitor-enter(r0)
            okio.x r1 = r7.f94339g     // Catch:{ all -> 0x0051 }
            if (r1 != 0) goto L_0x0049
            okio.c r1 = r7.f94334b     // Catch:{ all -> 0x0051 }
            boolean r1 = r1.v2()     // Catch:{ all -> 0x0051 }
            r2 = 1
            if (r1 == 0) goto L_0x0016
            r7.f94336d = r2     // Catch:{ all -> 0x0051 }
            r7.f94339g = r8     // Catch:{ all -> 0x0051 }
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
            return
        L_0x0016:
            boolean r1 = r7.f94335c     // Catch:{ all -> 0x0051 }
            okio.c r3 = new okio.c     // Catch:{ all -> 0x0051 }
            r3.<init>()     // Catch:{ all -> 0x0051 }
            okio.c r4 = r7.f94334b     // Catch:{ all -> 0x0051 }
            long r5 = r4.f94277b     // Catch:{ all -> 0x0051 }
            r3.R0(r4, r5)     // Catch:{ all -> 0x0051 }
            okio.c r4 = r7.f94334b     // Catch:{ all -> 0x0051 }
            r4.notifyAll()     // Catch:{ all -> 0x0051 }
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
            long r4 = r3.f94277b     // Catch:{ all -> 0x0039 }
            r8.R0(r3, r4)     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x0035
            r8.close()     // Catch:{ all -> 0x0039 }
            goto L_0x0000
        L_0x0035:
            r8.flush()     // Catch:{ all -> 0x0039 }
            goto L_0x0000
        L_0x0039:
            r8 = move-exception
            okio.c r1 = r7.f94334b
            monitor-enter(r1)
            r7.f94336d = r2     // Catch:{ all -> 0x0046 }
            okio.c r0 = r7.f94334b     // Catch:{ all -> 0x0046 }
            r0.notifyAll()     // Catch:{ all -> 0x0046 }
            monitor-exit(r1)     // Catch:{ all -> 0x0046 }
            throw r8
        L_0x0046:
            r8 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0046 }
            throw r8
        L_0x0049:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0051 }
            java.lang.String r1 = "sink already folded"
            r8.<init>(r1)     // Catch:{ all -> 0x0051 }
            throw r8     // Catch:{ all -> 0x0051 }
        L_0x0051:
            r8 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.r.b(okio.x):void");
    }

    public final x c() {
        return this.f94337e;
    }

    public final y d() {
        return this.f94338f;
    }
}
