package okhttp3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.a0;
import okhttp3.internal.c;

public final class p {

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ boolean f94127h = false;

    /* renamed from: a  reason: collision with root package name */
    private int f94128a = 64;

    /* renamed from: b  reason: collision with root package name */
    private int f94129b = 5;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Runnable f94130c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private ExecutorService f94131d;

    /* renamed from: e  reason: collision with root package name */
    private final Deque<a0.b> f94132e = new ArrayDeque();

    /* renamed from: f  reason: collision with root package name */
    private final Deque<a0.b> f94133f = new ArrayDeque();

    /* renamed from: g  reason: collision with root package name */
    private final Deque<a0> f94134g = new ArrayDeque();

    public p() {
    }

    public p(ExecutorService executorService) {
        this.f94131d = executorService;
    }

    private <T> void e(Deque<T> deque, T t10) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t10)) {
                runnable = this.f94130c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!j() && runnable != null) {
            runnable.run();
        }
    }

    private boolean j() {
        int i10;
        boolean z10;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<a0.b> it2 = this.f94132e.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                a0.b next = it2.next();
                if (this.f94133f.size() >= this.f94128a) {
                    break;
                } else if (o(next) < this.f94129b) {
                    it2.remove();
                    arrayList.add(next);
                    this.f94133f.add(next);
                }
            }
            z10 = n() > 0;
        }
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((a0.b) arrayList.get(i10)).m(d());
        }
        return z10;
    }

    private int o(a0.b bVar) {
        int i10 = 0;
        for (a0.b next : this.f94133f) {
            if (!next.n().f93272f && next.o().equals(bVar.o())) {
                i10++;
            }
        }
        return i10;
    }

    public synchronized void a() {
        for (a0.b n10 : this.f94132e) {
            n10.n().cancel();
        }
        for (a0.b n11 : this.f94133f) {
            n11.n().cancel();
        }
        for (a0 cancel : this.f94134g) {
            cancel.cancel();
        }
    }

    /* access modifiers changed from: package-private */
    public void b(a0.b bVar) {
        synchronized (this) {
            this.f94132e.add(bVar);
        }
        j();
    }

    /* access modifiers changed from: package-private */
    public synchronized void c(a0 a0Var) {
        this.f94134g.add(a0Var);
    }

    public synchronized ExecutorService d() {
        if (this.f94131d == null) {
            this.f94131d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), c.H("OkHttp Dispatcher", false));
        }
        return this.f94131d;
    }

    /* access modifiers changed from: package-private */
    public void f(a0.b bVar) {
        e(this.f94133f, bVar);
    }

    /* access modifiers changed from: package-private */
    public void g(a0 a0Var) {
        e(this.f94134g, a0Var);
    }

    public synchronized int h() {
        return this.f94128a;
    }

    public synchronized int i() {
        return this.f94129b;
    }

    public synchronized List<e> k() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (a0.b n10 : this.f94132e) {
            arrayList.add(n10.n());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized int l() {
        return this.f94132e.size();
    }

    public synchronized List<e> m() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f94134g);
        for (a0.b n10 : this.f94133f) {
            arrayList.add(n10.n());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized int n() {
        return this.f94133f.size() + this.f94134g.size();
    }

    public synchronized void p(@Nullable Runnable runnable) {
        this.f94130c = runnable;
    }

    public void q(int i10) {
        if (i10 >= 1) {
            synchronized (this) {
                this.f94128a = i10;
            }
            j();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i10);
    }

    public void r(int i10) {
        if (i10 >= 1) {
            synchronized (this) {
                this.f94129b = i10;
            }
            j();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i10);
    }
}
