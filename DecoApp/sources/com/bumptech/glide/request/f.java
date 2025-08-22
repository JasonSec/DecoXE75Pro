package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.o;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.util.n;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class f<R> implements d<R>, g<R> {

    /* renamed from: k  reason: collision with root package name */
    private static final a f19693k = new a();

    /* renamed from: a  reason: collision with root package name */
    private final int f19694a;

    /* renamed from: b  reason: collision with root package name */
    private final int f19695b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f19696c;

    /* renamed from: d  reason: collision with root package name */
    private final a f19697d;
    @GuardedBy("this")
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private R f19698e;
    @GuardedBy("this")
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private e f19699f;
    @GuardedBy("this")

    /* renamed from: g  reason: collision with root package name */
    private boolean f19700g;
    @GuardedBy("this")

    /* renamed from: h  reason: collision with root package name */
    private boolean f19701h;
    @GuardedBy("this")

    /* renamed from: i  reason: collision with root package name */
    private boolean f19702i;
    @GuardedBy("this")
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private GlideException f19703j;

    @VisibleForTesting
    static class a {
        a() {
        }

        /* access modifiers changed from: package-private */
        public void a(Object obj) {
            obj.notifyAll();
        }

        /* access modifiers changed from: package-private */
        public void b(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }
    }

    public f(int i10, int i11) {
        this(i10, i11, true, f19693k);
    }

    f(int i10, int i11, boolean z10, a aVar) {
        this.f19694a = i10;
        this.f19695b = i11;
        this.f19696c = z10;
        this.f19697d = aVar;
    }

    private synchronized R d(Long l10) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f19696c && !isDone()) {
            n.a();
        }
        if (this.f19700g) {
            throw new CancellationException();
        } else if (this.f19702i) {
            throw new ExecutionException(this.f19703j);
        } else if (this.f19701h) {
            return this.f19698e;
        } else {
            if (l10 == null) {
                this.f19697d.b(this, 0);
            } else if (l10.longValue() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long longValue = l10.longValue() + currentTimeMillis;
                while (!isDone() && currentTimeMillis < longValue) {
                    this.f19697d.b(this, longValue - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            } else if (this.f19702i) {
                throw new ExecutionException(this.f19703j);
            } else if (this.f19700g) {
                throw new CancellationException();
            } else if (this.f19701h) {
                return this.f19698e;
            } else {
                throw new TimeoutException();
            }
        }
    }

    public void a(@NonNull o oVar) {
    }

    public synchronized boolean b(@Nullable GlideException glideException, Object obj, p<R> pVar, boolean z10) {
        this.f19702i = true;
        this.f19703j = glideException;
        this.f19697d.a(this);
        return false;
    }

    public synchronized boolean c(R r10, Object obj, p<R> pVar, DataSource dataSource, boolean z10) {
        this.f19701h = true;
        this.f19698e = r10;
        this.f19697d.a(this);
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001b, code lost:
        if (r1 == null) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001d, code lost:
        r1.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean cancel(boolean r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isDone()     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x000a
            monitor-exit(r2)     // Catch:{ all -> 0x0021 }
            r3 = 0
            return r3
        L_0x000a:
            r0 = 1
            r2.f19700g = r0     // Catch:{ all -> 0x0021 }
            com.bumptech.glide.request.f$a r1 = r2.f19697d     // Catch:{ all -> 0x0021 }
            r1.a(r2)     // Catch:{ all -> 0x0021 }
            r1 = 0
            if (r3 == 0) goto L_0x001a
            com.bumptech.glide.request.e r3 = r2.f19699f     // Catch:{ all -> 0x0021 }
            r2.f19699f = r1     // Catch:{ all -> 0x0021 }
            r1 = r3
        L_0x001a:
            monitor-exit(r2)     // Catch:{ all -> 0x0021 }
            if (r1 == 0) goto L_0x0020
            r1.clear()
        L_0x0020:
            return r0
        L_0x0021:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0021 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.f.cancel(boolean):boolean");
    }

    public R get() throws InterruptedException, ExecutionException {
        try {
            return d((Long) null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    public R get(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return d(Long.valueOf(timeUnit.toMillis(j10)));
    }

    public void h(@Nullable Drawable drawable) {
    }

    @Nullable
    public synchronized e i() {
        return this.f19699f;
    }

    public synchronized boolean isCancelled() {
        return this.f19700g;
    }

    public synchronized boolean isDone() {
        return this.f19700g || this.f19701h || this.f19702i;
    }

    public void j(@Nullable Drawable drawable) {
    }

    public synchronized void k(@NonNull R r10, @Nullable com.bumptech.glide.request.transition.f<? super R> fVar) {
    }

    public synchronized void m(@Nullable e eVar) {
        this.f19699f = eVar;
    }

    public synchronized void n(@Nullable Drawable drawable) {
    }

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void q(@NonNull o oVar) {
        oVar.e(this.f19694a, this.f19695b);
    }

    public String toString() {
        e eVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            eVar = null;
            if (this.f19700g) {
                str = "CANCELLED";
            } else if (this.f19702i) {
                str = "FAILURE";
            } else if (this.f19701h) {
                str = "SUCCESS";
            } else {
                str = "PENDING";
                eVar = this.f19699f;
            }
        }
        if (eVar != null) {
            return str2 + str + ", request=[" + eVar + "]]";
        }
        return str2 + str + "]";
    }
}
