package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

public class a extends z {

    /* renamed from: h  reason: collision with root package name */
    private static final int f94260h = 65536;

    /* renamed from: i  reason: collision with root package name */
    private static final long f94261i;

    /* renamed from: j  reason: collision with root package name */
    private static final long f94262j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    static a f94263k;

    /* renamed from: e  reason: collision with root package name */
    private boolean f94264e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private a f94265f;

    /* renamed from: g  reason: collision with root package name */
    private long f94266g;

    /* renamed from: okio.a$a  reason: collision with other inner class name */
    class C0601a implements x {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f94267a;

        C0601a(x xVar) {
            this.f94267a = xVar;
        }

        public void R0(c cVar, long j10) throws IOException {
            b0.b(cVar.f94277b, 0, j10);
            while (true) {
                long j11 = 0;
                if (j10 > 0) {
                    v vVar = cVar.f94276a;
                    while (true) {
                        if (j11 >= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                            break;
                        }
                        j11 += (long) (vVar.f94360c - vVar.f94359b);
                        if (j11 >= j10) {
                            j11 = j10;
                            break;
                        }
                        vVar = vVar.f94363f;
                    }
                    a.this.n();
                    try {
                        this.f94267a.R0(cVar, j11);
                        j10 -= j11;
                        a.this.p(true);
                    } catch (IOException e10) {
                        throw a.this.o(e10);
                    } catch (Throwable th2) {
                        a.this.p(false);
                        throw th2;
                    }
                } else {
                    return;
                }
            }
        }

        public void close() throws IOException {
            a.this.n();
            try {
                this.f94267a.close();
                a.this.p(true);
            } catch (IOException e10) {
                throw a.this.o(e10);
            } catch (Throwable th2) {
                a.this.p(false);
                throw th2;
            }
        }

        public void flush() throws IOException {
            a.this.n();
            try {
                this.f94267a.flush();
                a.this.p(true);
            } catch (IOException e10) {
                throw a.this.o(e10);
            } catch (Throwable th2) {
                a.this.p(false);
                throw th2;
            }
        }

        public z timeout() {
            return a.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f94267a + ")";
        }
    }

    class b implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y f94269a;

        b(y yVar) {
            this.f94269a = yVar;
        }

        public long J3(c cVar, long j10) throws IOException {
            a.this.n();
            try {
                long J3 = this.f94269a.J3(cVar, j10);
                a.this.p(true);
                return J3;
            } catch (IOException e10) {
                throw a.this.o(e10);
            } catch (Throwable th2) {
                a.this.p(false);
                throw th2;
            }
        }

        public void close() throws IOException {
            a.this.n();
            try {
                this.f94269a.close();
                a.this.p(true);
            } catch (IOException e10) {
                throw a.this.o(e10);
            } catch (Throwable th2) {
                a.this.p(false);
                throw th2;
            }
        }

        public z timeout() {
            return a.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f94269a + ")";
        }
    }

    private static final class c extends Thread {
        c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
            r1.w();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r3 = this;
            L_0x0000:
                java.lang.Class<okio.a> r0 = okio.a.class
                monitor-enter(r0)     // Catch:{ InterruptedException -> 0x0000 }
                okio.a r1 = okio.a.l()     // Catch:{ all -> 0x0019 }
                if (r1 != 0) goto L_0x000b
                monitor-exit(r0)     // Catch:{ all -> 0x0019 }
                goto L_0x0000
            L_0x000b:
                okio.a r2 = okio.a.f94263k     // Catch:{ all -> 0x0019 }
                if (r1 != r2) goto L_0x0014
                r1 = 0
                okio.a.f94263k = r1     // Catch:{ all -> 0x0019 }
                monitor-exit(r0)     // Catch:{ all -> 0x0019 }
                return
            L_0x0014:
                monitor-exit(r0)     // Catch:{ all -> 0x0019 }
                r1.w()     // Catch:{ InterruptedException -> 0x0000 }
                goto L_0x0000
            L_0x0019:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0019 }
                throw r1     // Catch:{ InterruptedException -> 0x0000 }
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.a.c.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60);
        f94261i = millis;
        f94262j = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    @Nullable
    static a l() throws InterruptedException {
        a aVar = f94263k.f94265f;
        Class<a> cls = a.class;
        long nanoTime = System.nanoTime();
        if (aVar == null) {
            cls.wait(f94261i);
            if (f94263k.f94265f != null || System.nanoTime() - nanoTime < f94262j) {
                return null;
            }
            return f94263k;
        }
        long s10 = aVar.s(nanoTime);
        if (s10 > 0) {
            long j10 = s10 / 1000000;
            cls.wait(j10, (int) (s10 - (1000000 * j10)));
            return null;
        }
        f94263k.f94265f = aVar.f94265f;
        aVar.f94265f = null;
        return aVar;
    }

    private static synchronized boolean m(a aVar) {
        synchronized (a.class) {
            a aVar2 = f94263k;
            while (aVar2 != null) {
                a aVar3 = aVar2.f94265f;
                if (aVar3 == aVar) {
                    aVar2.f94265f = aVar.f94265f;
                    aVar.f94265f = null;
                    return false;
                }
                aVar2 = aVar3;
            }
            return true;
        }
    }

    private long s(long j10) {
        return this.f94266g - j10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0050 A[EDGE_INSN: B:33:0x0050->B:22:0x0050 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized void t(okio.a r5, long r6, boolean r8) {
        /*
            java.lang.Class<okio.a> r0 = okio.a.class
            monitor-enter(r0)
            okio.a r1 = f94263k     // Catch:{ all -> 0x0067 }
            if (r1 != 0) goto L_0x0016
            okio.a r1 = new okio.a     // Catch:{ all -> 0x0067 }
            r1.<init>()     // Catch:{ all -> 0x0067 }
            f94263k = r1     // Catch:{ all -> 0x0067 }
            okio.a$c r1 = new okio.a$c     // Catch:{ all -> 0x0067 }
            r1.<init>()     // Catch:{ all -> 0x0067 }
            r1.start()     // Catch:{ all -> 0x0067 }
        L_0x0016:
            long r1 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0067 }
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x002f
            if (r8 == 0) goto L_0x002f
            long r3 = r5.d()     // Catch:{ all -> 0x0067 }
            long r3 = r3 - r1
            long r6 = java.lang.Math.min(r6, r3)     // Catch:{ all -> 0x0067 }
        L_0x002b:
            long r6 = r6 + r1
            r5.f94266g = r6     // Catch:{ all -> 0x0067 }
            goto L_0x003a
        L_0x002f:
            if (r3 == 0) goto L_0x0032
            goto L_0x002b
        L_0x0032:
            if (r8 == 0) goto L_0x0061
            long r6 = r5.d()     // Catch:{ all -> 0x0067 }
            r5.f94266g = r6     // Catch:{ all -> 0x0067 }
        L_0x003a:
            long r6 = r5.s(r1)     // Catch:{ all -> 0x0067 }
            okio.a r8 = f94263k     // Catch:{ all -> 0x0067 }
        L_0x0040:
            okio.a r3 = r8.f94265f     // Catch:{ all -> 0x0067 }
            if (r3 == 0) goto L_0x0050
            long r3 = r3.s(r1)     // Catch:{ all -> 0x0067 }
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x004d
            goto L_0x0050
        L_0x004d:
            okio.a r8 = r8.f94265f     // Catch:{ all -> 0x0067 }
            goto L_0x0040
        L_0x0050:
            okio.a r6 = r8.f94265f     // Catch:{ all -> 0x0067 }
            r5.f94265f = r6     // Catch:{ all -> 0x0067 }
            r8.f94265f = r5     // Catch:{ all -> 0x0067 }
            okio.a r5 = f94263k     // Catch:{ all -> 0x0067 }
            if (r8 != r5) goto L_0x005f
            java.lang.Class<okio.a> r5 = okio.a.class
            r5.notify()     // Catch:{ all -> 0x0067 }
        L_0x005f:
            monitor-exit(r0)
            return
        L_0x0061:
            java.lang.AssertionError r5 = new java.lang.AssertionError     // Catch:{ all -> 0x0067 }
            r5.<init>()     // Catch:{ all -> 0x0067 }
            throw r5     // Catch:{ all -> 0x0067 }
        L_0x0067:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.a.t(okio.a, long, boolean):void");
    }

    public final void n() {
        if (!this.f94264e) {
            long j10 = j();
            boolean f10 = f();
            if (j10 != 0 || f10) {
                this.f94264e = true;
                t(this, j10, f10);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    /* access modifiers changed from: package-private */
    public final IOException o(IOException iOException) throws IOException {
        return !q() ? iOException : r(iOException);
    }

    /* access modifiers changed from: package-private */
    public final void p(boolean z10) throws IOException {
        if (q() && z10) {
            throw r((IOException) null);
        }
    }

    public final boolean q() {
        if (!this.f94264e) {
            return false;
        }
        this.f94264e = false;
        return m(this);
    }

    /* access modifiers changed from: protected */
    public IOException r(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(RtspHeaders.Values.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final x u(x xVar) {
        return new C0601a(xVar);
    }

    public final y v(y yVar) {
        return new b(yVar);
    }

    /* access modifiers changed from: protected */
    public void w() {
    }
}
