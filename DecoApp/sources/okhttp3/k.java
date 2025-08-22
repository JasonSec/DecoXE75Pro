package okhttp3;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.internal.c;
import okhttp3.internal.connection.d;
import okhttp3.internal.connection.f;

public final class k {

    /* renamed from: g  reason: collision with root package name */
    private static final Executor f94073g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), c.H("OkHttp ConnectionPool", true));

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ boolean f94074h = false;

    /* renamed from: a  reason: collision with root package name */
    private final int f94075a;

    /* renamed from: b  reason: collision with root package name */
    private final long f94076b;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f94077c;

    /* renamed from: d  reason: collision with root package name */
    private final Deque<okhttp3.internal.connection.c> f94078d;

    /* renamed from: e  reason: collision with root package name */
    final d f94079e;

    /* renamed from: f  reason: collision with root package name */
    boolean f94080f;

    class a implements Runnable {
        a() {
        }

        /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
        /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x002a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r6 = this;
            L_0x0000:
                okhttp3.k r0 = okhttp3.k.this
                long r1 = java.lang.System.nanoTime()
                long r0 = r0.a(r1)
                r2 = -1
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L_0x0011
                return
            L_0x0011:
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 <= 0) goto L_0x0000
                r2 = 1000000(0xf4240, double:4.940656E-318)
                long r4 = r0 / r2
                long r2 = r2 * r4
                long r0 = r0 - r2
                okhttp3.k r2 = okhttp3.k.this
                monitor-enter(r2)
                okhttp3.k r3 = okhttp3.k.this     // Catch:{ InterruptedException -> 0x002a }
                int r0 = (int) r0     // Catch:{ InterruptedException -> 0x002a }
                r3.wait(r4, r0)     // Catch:{ InterruptedException -> 0x002a }
                goto L_0x002a
            L_0x0028:
                r0 = move-exception
                goto L_0x002c
            L_0x002a:
                monitor-exit(r2)     // Catch:{ all -> 0x0028 }
                goto L_0x0000
            L_0x002c:
                monitor-exit(r2)     // Catch:{ all -> 0x0028 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.k.a.run():void");
        }
    }

    public k() {
        this(5, 5, TimeUnit.MINUTES);
    }

    public k(int i10, long j10, TimeUnit timeUnit) {
        this.f94077c = new a();
        this.f94078d = new ArrayDeque();
        this.f94079e = new d();
        this.f94075a = i10;
        this.f94076b = timeUnit.toNanos(j10);
        if (j10 <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + j10);
        }
    }

    private int h(okhttp3.internal.connection.c cVar, long j10) {
        List<Reference<f>> list = cVar.f93614n;
        int i10 = 0;
        while (i10 < list.size()) {
            Reference reference = list.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                okhttp3.internal.platform.k.m().v("A connection to " + cVar.a().a().l() + " was leaked. Did you forget to close a response body?", ((f.a) reference).f93644a);
                list.remove(i10);
                cVar.f93611k = true;
                if (list.isEmpty()) {
                    cVar.f93615o = j10 - this.f94076b;
                    return 0;
                }
            }
        }
        return list.size();
    }

    /* access modifiers changed from: package-private */
    public long a(long j10) {
        synchronized (this) {
            okhttp3.internal.connection.c cVar = null;
            long j11 = Long.MIN_VALUE;
            int i10 = 0;
            int i11 = 0;
            for (okhttp3.internal.connection.c next : this.f94078d) {
                if (h(next, j10) > 0) {
                    i11++;
                } else {
                    i10++;
                    long j12 = j10 - next.f93615o;
                    if (j12 > j11) {
                        cVar = next;
                        j11 = j12;
                    }
                }
            }
            long j13 = this.f94076b;
            if (j11 < j13) {
                if (i10 <= this.f94075a) {
                    if (i10 > 0) {
                        long j14 = j13 - j11;
                        return j14;
                    } else if (i11 > 0) {
                        return j13;
                    } else {
                        this.f94080f = false;
                        return -1;
                    }
                }
            }
            this.f94078d.remove(cVar);
            c.i(cVar.c());
            return 0;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean b(okhttp3.internal.connection.c cVar) {
        if (cVar.f93611k || this.f94075a == 0) {
            this.f94078d.remove(cVar);
            return true;
        }
        notifyAll();
        return false;
    }

    public synchronized int c() {
        return this.f94078d.size();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Socket d(a aVar, f fVar) {
        for (okhttp3.internal.connection.c next : this.f94078d) {
            if (next.n(aVar, (f0) null) && next.p() && next != fVar.d()) {
                return fVar.m(next);
            }
        }
        return null;
    }

    public void e() {
        ArrayList<okhttp3.internal.connection.c> arrayList = new ArrayList<>();
        synchronized (this) {
            Iterator<okhttp3.internal.connection.c> it2 = this.f94078d.iterator();
            while (it2.hasNext()) {
                okhttp3.internal.connection.c next = it2.next();
                if (next.f93614n.isEmpty()) {
                    next.f93611k = true;
                    arrayList.add(next);
                    it2.remove();
                }
            }
        }
        for (okhttp3.internal.connection.c c10 : arrayList) {
            c.i(c10.c());
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public okhttp3.internal.connection.c f(a aVar, f fVar, f0 f0Var) {
        for (okhttp3.internal.connection.c next : this.f94078d) {
            if (next.n(aVar, f0Var)) {
                fVar.a(next, true);
                return next;
            }
        }
        return null;
    }

    public synchronized int g() {
        int i10;
        i10 = 0;
        for (okhttp3.internal.connection.c cVar : this.f94078d) {
            if (cVar.f93614n.isEmpty()) {
                i10++;
            }
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public void i(okhttp3.internal.connection.c cVar) {
        if (!this.f94080f) {
            this.f94080f = true;
            f94073g.execute(this.f94077c);
        }
        this.f94078d.add(cVar);
    }
}
