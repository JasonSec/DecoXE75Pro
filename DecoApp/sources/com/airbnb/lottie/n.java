package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.utils.f;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

public class n<T> {

    /* renamed from: e  reason: collision with root package name */
    public static Executor f17071e = Executors.newCachedThreadPool();

    /* renamed from: a  reason: collision with root package name */
    private final Set<i<T>> f17072a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<i<Throwable>> f17073b;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f17074c;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public volatile m<T> f17075d;

    class a implements Runnable {
        a() {
        }

        public void run() {
            if (n.this.f17075d != null) {
                m a10 = n.this.f17075d;
                if (a10.b() != null) {
                    n.this.i(a10.b());
                } else {
                    n.this.g(a10.a());
                }
            }
        }
    }

    private class b extends FutureTask<m<T>> {
        b(Callable<m<T>> callable) {
            super(callable);
        }

        /* access modifiers changed from: protected */
        public void done() {
            if (!isCancelled()) {
                try {
                    n.this.l((m) get());
                } catch (InterruptedException | ExecutionException e10) {
                    n.this.l(new m(e10));
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public n(Callable<m<T>> callable) {
        this(callable, false);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    n(Callable<m<T>> callable, boolean z10) {
        this.f17072a = new LinkedHashSet(1);
        this.f17073b = new LinkedHashSet(1);
        this.f17074c = new Handler(Looper.getMainLooper());
        this.f17075d = null;
        if (z10) {
            try {
                l(callable.call());
            } catch (Throwable th2) {
                l(new m(th2));
            }
        } else {
            f17071e.execute(new b(callable));
        }
    }

    /* access modifiers changed from: private */
    public synchronized void g(Throwable th2) {
        ArrayList<i> arrayList = new ArrayList<>(this.f17073b);
        if (arrayList.isEmpty()) {
            f.f("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        for (i onResult : arrayList) {
            onResult.onResult(th2);
        }
    }

    private void h() {
        this.f17074c.post(new a());
    }

    /* access modifiers changed from: private */
    public synchronized void i(T t10) {
        for (i onResult : new ArrayList(this.f17072a)) {
            onResult.onResult(t10);
        }
    }

    /* access modifiers changed from: private */
    public void l(@Nullable m<T> mVar) {
        if (this.f17075d == null) {
            this.f17075d = mVar;
            h();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized n<T> e(i<Throwable> iVar) {
        if (!(this.f17075d == null || this.f17075d.a() == null)) {
            iVar.onResult(this.f17075d.a());
        }
        this.f17073b.add(iVar);
        return this;
    }

    public synchronized n<T> f(i<T> iVar) {
        if (!(this.f17075d == null || this.f17075d.b() == null)) {
            iVar.onResult(this.f17075d.b());
        }
        this.f17072a.add(iVar);
        return this;
    }

    public synchronized n<T> j(i<Throwable> iVar) {
        this.f17073b.remove(iVar);
        return this;
    }

    public synchronized n<T> k(i<T> iVar) {
        this.f17072a.remove(iVar);
        return this;
    }
}
