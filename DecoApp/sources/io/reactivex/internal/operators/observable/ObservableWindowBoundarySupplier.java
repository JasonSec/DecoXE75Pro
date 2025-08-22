package io.reactivex.internal.operators.observable;

import androidx.camera.view.o;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.d;
import io.reactivex.subjects.UnicastSubject;
import io.reactivex.z;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowBoundarySupplier<T, B> extends a<T, z<T>> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends e0<B>> f89465b;

    /* renamed from: c  reason: collision with root package name */
    final int f89466c;

    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements g0<T>, b, Runnable {

        /* renamed from: a  reason: collision with root package name */
        static final a<Object, Object> f89467a = new a<>((WindowBoundaryMainObserver) null);

        /* renamed from: b  reason: collision with root package name */
        static final Object f89468b = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final AtomicReference<a<T, B>> boundaryObserver = new AtomicReference<>();
        final int capacityHint;
        volatile boolean done;
        final g0<? super z<T>> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final Callable<? extends e0<B>> other;
        final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
        final AtomicBoolean stopWindows = new AtomicBoolean();
        b upstream;
        UnicastSubject<T> window;
        final AtomicInteger windows = new AtomicInteger(1);

        WindowBoundaryMainObserver(g0<? super z<T>> g0Var, int i10, Callable<? extends e0<B>> callable) {
            this.downstream = g0Var;
            this.capacityHint = i10;
            this.other = callable;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            AtomicReference<a<T, B>> atomicReference = this.boundaryObserver;
            a<Object, Object> aVar = f89467a;
            b andSet = atomicReference.getAndSet(aVar);
            if (andSet != null && andSet != aVar) {
                andSet.dispose();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (getAndIncrement() == 0) {
                g0<? super z<T>> g0Var = this.downstream;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                int i10 = 1;
                while (this.windows.get() != 0) {
                    UnicastSubject<T> unicastSubject = this.window;
                    boolean z10 = this.done;
                    if (!z10 || atomicThrowable.get() == null) {
                        Object poll = mpscLinkedQueue.poll();
                        boolean z11 = poll == null;
                        if (z10 && z11) {
                            Throwable terminate = atomicThrowable.terminate();
                            if (terminate == null) {
                                if (unicastSubject != null) {
                                    this.window = null;
                                    unicastSubject.onComplete();
                                }
                                g0Var.onComplete();
                                return;
                            }
                            if (unicastSubject != null) {
                                this.window = null;
                                unicastSubject.onError(terminate);
                            }
                            g0Var.onError(terminate);
                            return;
                        } else if (z11) {
                            i10 = addAndGet(-i10);
                            if (i10 == 0) {
                                return;
                            }
                        } else if (poll != f89468b) {
                            unicastSubject.onNext(poll);
                        } else {
                            if (unicastSubject != null) {
                                this.window = null;
                                unicastSubject.onComplete();
                            }
                            if (!this.stopWindows.get()) {
                                UnicastSubject<T> m10 = UnicastSubject.m(this.capacityHint, this);
                                this.window = m10;
                                this.windows.getAndIncrement();
                                try {
                                    e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.other.call(), "The other Callable returned a null ObservableSource");
                                    a aVar = new a(this);
                                    if (o.a(this.boundaryObserver, (Object) null, aVar)) {
                                        e0Var.subscribe(aVar);
                                        g0Var.onNext(m10);
                                    }
                                } catch (Throwable th2) {
                                    io.reactivex.exceptions.a.b(th2);
                                    atomicThrowable.addThrowable(th2);
                                    this.done = true;
                                }
                            }
                        }
                    } else {
                        mpscLinkedQueue.clear();
                        Throwable terminate2 = atomicThrowable.terminate();
                        if (unicastSubject != null) {
                            this.window = null;
                            unicastSubject.onError(terminate2);
                        }
                        g0Var.onError(terminate2);
                        return;
                    }
                }
                mpscLinkedQueue.clear();
                this.window = null;
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.upstream.dispose();
            this.done = true;
            b();
        }

        /* access modifiers changed from: package-private */
        public void d(Throwable th2) {
            this.upstream.dispose();
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                b();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void dispose() {
            if (this.stopWindows.compareAndSet(false, true)) {
                a();
                if (this.windows.decrementAndGet() == 0) {
                    this.upstream.dispose();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e(a<T, B> aVar) {
            o.a(this.boundaryObserver, aVar, (Object) null);
            this.queue.offer(f89468b);
            b();
        }

        public boolean isDisposed() {
            return this.stopWindows.get();
        }

        public void onComplete() {
            a();
            this.done = true;
            b();
        }

        public void onError(Throwable th2) {
            a();
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                b();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            this.queue.offer(t10);
            b();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
                this.queue.offer(f89468b);
                b();
            }
        }

        public void run() {
            if (this.windows.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }
    }

    static final class a<T, B> extends d<B> {

        /* renamed from: b  reason: collision with root package name */
        final WindowBoundaryMainObserver<T, B> f89469b;

        /* renamed from: c  reason: collision with root package name */
        boolean f89470c;

        a(WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
            this.f89469b = windowBoundaryMainObserver;
        }

        public void onComplete() {
            if (!this.f89470c) {
                this.f89470c = true;
                this.f89469b.c();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89470c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89470c = true;
            this.f89469b.d(th2);
        }

        public void onNext(B b10) {
            if (!this.f89470c) {
                this.f89470c = true;
                dispose();
                this.f89469b.e(this);
            }
        }
    }

    public ObservableWindowBoundarySupplier(e0<T> e0Var, Callable<? extends e0<B>> callable, int i10) {
        super(e0Var);
        this.f89465b = callable;
        this.f89466c = i10;
    }

    public void subscribeActual(g0<? super z<T>> g0Var) {
        this.f89489a.subscribe(new WindowBoundaryMainObserver(g0Var, this.f89466c, this.f89465b));
    }
}
