package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import pl.j;

public abstract class a<T, R> implements g0<T>, j<R> {

    /* renamed from: a  reason: collision with root package name */
    protected final g0<? super R> f88001a;

    /* renamed from: b  reason: collision with root package name */
    protected b f88002b;

    /* renamed from: c  reason: collision with root package name */
    protected j<T> f88003c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f88004d;

    /* renamed from: e  reason: collision with root package name */
    protected int f88005e;

    public a(g0<? super R> g0Var) {
        this.f88001a = g0Var;
    }

    /* access modifiers changed from: protected */
    public void a() {
    }

    /* access modifiers changed from: protected */
    public boolean b() {
        return true;
    }

    public void clear() {
        this.f88003c.clear();
    }

    /* access modifiers changed from: protected */
    public final void d(Throwable th2) {
        io.reactivex.exceptions.a.b(th2);
        this.f88002b.dispose();
        onError(th2);
    }

    public void dispose() {
        this.f88002b.dispose();
    }

    /* access modifiers changed from: protected */
    public final int e(int i10) {
        j<T> jVar = this.f88003c;
        if (jVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int requestFusion = jVar.requestFusion(i10);
        if (requestFusion != 0) {
            this.f88005e = requestFusion;
        }
        return requestFusion;
    }

    public boolean isDisposed() {
        return this.f88002b.isDisposed();
    }

    public boolean isEmpty() {
        return this.f88003c.isEmpty();
    }

    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public final boolean offer(R r10, R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public void onComplete() {
        if (!this.f88004d) {
            this.f88004d = true;
            this.f88001a.onComplete();
        }
    }

    public void onError(Throwable th2) {
        if (this.f88004d) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f88004d = true;
        this.f88001a.onError(th2);
    }

    public final void onSubscribe(b bVar) {
        if (DisposableHelper.validate(this.f88002b, bVar)) {
            this.f88002b = bVar;
            if (bVar instanceof j) {
                this.f88003c = (j) bVar;
            }
            if (b()) {
                this.f88001a.onSubscribe(this);
                a();
            }
        }
    }
}
