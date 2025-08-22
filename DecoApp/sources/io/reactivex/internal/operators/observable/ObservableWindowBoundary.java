package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.d;
import io.reactivex.subjects.UnicastSubject;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowBoundary<T, B> extends a<T, z<T>> {

    /* renamed from: b  reason: collision with root package name */
    final e0<B> f89460b;

    /* renamed from: c  reason: collision with root package name */
    final int f89461c;

    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements g0<T>, b, Runnable {

        /* renamed from: a  reason: collision with root package name */
        static final Object f89462a = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final a<T, B> boundaryObserver = new a<>(this);
        final int capacityHint;
        volatile boolean done;
        final g0<? super z<T>> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
        final AtomicBoolean stopWindows = new AtomicBoolean();
        final AtomicReference<b> upstream = new AtomicReference<>();
        UnicastSubject<T> window;
        final AtomicInteger windows = new AtomicInteger(1);

        WindowBoundaryMainObserver(g0<? super z<T>> g0Var, int i10) {
            this.downstream = g0Var;
            this.capacityHint = i10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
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
                        } else if (poll != f89462a) {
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
                                g0Var.onNext(m10);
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
        public void b() {
            DisposableHelper.dispose(this.upstream);
            this.done = true;
            a();
        }

        /* access modifiers changed from: package-private */
        public void c(Throwable th2) {
            DisposableHelper.dispose(this.upstream);
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                a();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.queue.offer(f89462a);
            a();
        }

        public void dispose() {
            if (this.stopWindows.compareAndSet(false, true)) {
                this.boundaryObserver.dispose();
                if (this.windows.decrementAndGet() == 0) {
                    DisposableHelper.dispose(this.upstream);
                }
            }
        }

        public boolean isDisposed() {
            return this.stopWindows.get();
        }

        public void onComplete() {
            this.boundaryObserver.dispose();
            this.done = true;
            a();
        }

        public void onError(Throwable th2) {
            this.boundaryObserver.dispose();
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                a();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            this.queue.offer(t10);
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this.upstream, bVar)) {
                d();
            }
        }

        public void run() {
            if (this.windows.decrementAndGet() == 0) {
                DisposableHelper.dispose(this.upstream);
            }
        }
    }

    static final class a<T, B> extends d<B> {

        /* renamed from: b  reason: collision with root package name */
        final WindowBoundaryMainObserver<T, B> f89463b;

        /* renamed from: c  reason: collision with root package name */
        boolean f89464c;

        a(WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
            this.f89463b = windowBoundaryMainObserver;
        }

        public void onComplete() {
            if (!this.f89464c) {
                this.f89464c = true;
                this.f89463b.b();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89464c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89464c = true;
            this.f89463b.c(th2);
        }

        public void onNext(B b10) {
            if (!this.f89464c) {
                this.f89463b.d();
            }
        }
    }

    public ObservableWindowBoundary(e0<T> e0Var, e0<B> e0Var2, int i10) {
        super(e0Var);
        this.f89460b = e0Var2;
        this.f89461c = i10;
    }

    public void subscribeActual(g0<? super z<T>> g0Var) {
        WindowBoundaryMainObserver windowBoundaryMainObserver = new WindowBoundaryMainObserver(g0Var, this.f89461c);
        g0Var.onSubscribe(windowBoundaryMainObserver);
        this.f89460b.subscribe(windowBoundaryMainObserver.boundaryObserver);
        this.f89489a.subscribe(windowBoundaryMainObserver);
    }
}
