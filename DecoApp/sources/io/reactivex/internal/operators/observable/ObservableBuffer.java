package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableBuffer<T, U extends Collection<? super T>> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final int f89187b;

    /* renamed from: c  reason: collision with root package name */
    final int f89188c;

    /* renamed from: d  reason: collision with root package name */
    final Callable<U> f89189d;

    static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements g0<T>, b {
        private static final long serialVersionUID = -8223395059921494546L;
        final Callable<U> bufferSupplier;
        final ArrayDeque<U> buffers = new ArrayDeque<>();
        final int count;
        final g0<? super U> downstream;
        long index;
        final int skip;
        b upstream;

        BufferSkipObserver(g0<? super U> g0Var, int i10, int i11, Callable<U> callable) {
            this.downstream = g0Var;
            this.count = i10;
            this.skip = i11;
            this.bufferSupplier = callable;
        }

        public void dispose() {
            this.upstream.dispose();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onComplete() {
            while (!this.buffers.isEmpty()) {
                this.downstream.onNext(this.buffers.poll());
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.buffers.clear();
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            long j10 = this.index;
            this.index = 1 + j10;
            if (j10 % ((long) this.skip) == 0) {
                try {
                    this.buffers.offer((Collection) io.reactivex.internal.functions.a.g(this.bufferSupplier.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources."));
                } catch (Throwable th2) {
                    this.buffers.clear();
                    this.upstream.dispose();
                    this.downstream.onError(th2);
                    return;
                }
            }
            Iterator<U> it2 = this.buffers.iterator();
            while (it2.hasNext()) {
                Collection collection = (Collection) it2.next();
                collection.add(t10);
                if (this.count <= collection.size()) {
                    it2.remove();
                    this.downstream.onNext(collection);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    static final class a<T, U extends Collection<? super T>> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super U> f89190a;

        /* renamed from: b  reason: collision with root package name */
        final int f89191b;

        /* renamed from: c  reason: collision with root package name */
        final Callable<U> f89192c;

        /* renamed from: d  reason: collision with root package name */
        U f89193d;

        /* renamed from: e  reason: collision with root package name */
        int f89194e;

        /* renamed from: f  reason: collision with root package name */
        b f89195f;

        a(g0<? super U> g0Var, int i10, Callable<U> callable) {
            this.f89190a = g0Var;
            this.f89191b = i10;
            this.f89192c = callable;
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            try {
                this.f89193d = (Collection) io.reactivex.internal.functions.a.g(this.f89192c.call(), "Empty buffer supplied");
                return true;
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89193d = null;
                b bVar = this.f89195f;
                if (bVar == null) {
                    EmptyDisposable.error(th2, (g0<?>) this.f89190a);
                    return false;
                }
                bVar.dispose();
                this.f89190a.onError(th2);
                return false;
            }
        }

        public void dispose() {
            this.f89195f.dispose();
        }

        public boolean isDisposed() {
            return this.f89195f.isDisposed();
        }

        public void onComplete() {
            U u10 = this.f89193d;
            if (u10 != null) {
                this.f89193d = null;
                if (!u10.isEmpty()) {
                    this.f89190a.onNext(u10);
                }
                this.f89190a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            this.f89193d = null;
            this.f89190a.onError(th2);
        }

        public void onNext(T t10) {
            U u10 = this.f89193d;
            if (u10 != null) {
                u10.add(t10);
                int i10 = this.f89194e + 1;
                this.f89194e = i10;
                if (i10 >= this.f89191b) {
                    this.f89190a.onNext(u10);
                    this.f89194e = 0;
                    a();
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89195f, bVar)) {
                this.f89195f = bVar;
                this.f89190a.onSubscribe(this);
            }
        }
    }

    public ObservableBuffer(e0<T> e0Var, int i10, int i11, Callable<U> callable) {
        super(e0Var);
        this.f89187b = i10;
        this.f89188c = i11;
        this.f89189d = callable;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super U> g0Var) {
        int i10 = this.f89188c;
        int i11 = this.f89187b;
        if (i10 == i11) {
            a aVar = new a(g0Var, i11, this.f89189d);
            if (aVar.a()) {
                this.f89489a.subscribe(aVar);
                return;
            }
            return;
        }
        this.f89489a.subscribe(new BufferSkipObserver(g0Var, this.f89187b, this.f89188c, this.f89189d));
    }
}
