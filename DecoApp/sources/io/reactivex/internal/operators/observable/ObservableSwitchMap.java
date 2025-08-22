package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import pl.j;

public final class ObservableSwitchMap<T, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends e0<? extends R>> f89418b;

    /* renamed from: c  reason: collision with root package name */
    final int f89419c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f89420d;

    static final class SwitchMapInnerObserver<T, R> extends AtomicReference<b> implements g0<R> {
        private static final long serialVersionUID = 3837284832786408377L;
        final int bufferSize;
        volatile boolean done;
        final long index;
        final SwitchMapObserver<T, R> parent;
        volatile pl.o<R> queue;

        SwitchMapInnerObserver(SwitchMapObserver<T, R> switchMapObserver, long j10, int i10) {
            this.parent = switchMapObserver;
            this.index = j10;
            this.bufferSize = i10;
        }

        public void a() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            if (this.index == this.parent.unique) {
                this.done = true;
                this.parent.b();
            }
        }

        public void onError(Throwable th2) {
            this.parent.c(this, th2);
        }

        public void onNext(R r10) {
            if (this.index == this.parent.unique) {
                if (r10 != null) {
                    this.queue.offer(r10);
                }
                this.parent.b();
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                if (bVar instanceof j) {
                    j jVar = (j) bVar;
                    int requestFusion = jVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.queue = jVar;
                        this.done = true;
                        this.parent.b();
                        return;
                    } else if (requestFusion == 2) {
                        this.queue = jVar;
                        return;
                    }
                }
                this.queue = new a(this.bufferSize);
            }
        }
    }

    static final class SwitchMapObserver<T, R> extends AtomicInteger implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        static final SwitchMapInnerObserver<Object, Object> f89421a;
        private static final long serialVersionUID = -3491074160481096299L;
        final AtomicReference<SwitchMapInnerObserver<T, R>> active = new AtomicReference<>();
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final g0<? super R> downstream;
        final AtomicThrowable errors;
        final o<? super T, ? extends e0<? extends R>> mapper;
        volatile long unique;
        b upstream;

        static {
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver = new SwitchMapInnerObserver<>((SwitchMapObserver) null, -1, 1);
            f89421a = switchMapInnerObserver;
            switchMapInnerObserver.a();
        }

        SwitchMapObserver(g0<? super R> g0Var, o<? super T, ? extends e0<? extends R>> oVar, int i10, boolean z10) {
            this.downstream = g0Var;
            this.mapper = oVar;
            this.bufferSize = i10;
            this.delayErrors = z10;
            this.errors = new AtomicThrowable();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            SwitchMapInnerObserver<Object, Object> andSet;
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver = this.active.get();
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver2 = f89421a;
            if (switchMapInnerObserver != switchMapInnerObserver2 && (andSet = this.active.getAndSet(switchMapInnerObserver2)) != switchMapInnerObserver2 && andSet != null) {
                andSet.a();
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Removed duplicated region for block: B:82:0x000f A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b() {
            /*
                r13 = this;
                int r0 = r13.getAndIncrement()
                if (r0 == 0) goto L_0x0007
                return
            L_0x0007:
                io.reactivex.g0<? super R> r0 = r13.downstream
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservableSwitchMap$SwitchMapInnerObserver<T, R>> r1 = r13.active
                boolean r2 = r13.delayErrors
                r3 = 1
                r4 = r3
            L_0x000f:
                boolean r5 = r13.cancelled
                if (r5 == 0) goto L_0x0014
                return
            L_0x0014:
                boolean r5 = r13.done
                r6 = 0
                if (r5 == 0) goto L_0x0052
                java.lang.Object r5 = r1.get()
                if (r5 != 0) goto L_0x0021
                r5 = r3
                goto L_0x0022
            L_0x0021:
                r5 = r6
            L_0x0022:
                if (r2 == 0) goto L_0x0038
                if (r5 == 0) goto L_0x0052
                io.reactivex.internal.util.AtomicThrowable r1 = r13.errors
                java.lang.Object r1 = r1.get()
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                if (r1 == 0) goto L_0x0034
                r0.onError(r1)
                goto L_0x0037
            L_0x0034:
                r0.onComplete()
            L_0x0037:
                return
            L_0x0038:
                io.reactivex.internal.util.AtomicThrowable r7 = r13.errors
                java.lang.Object r7 = r7.get()
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 == 0) goto L_0x004c
            L_0x0042:
                io.reactivex.internal.util.AtomicThrowable r1 = r13.errors
                java.lang.Throwable r1 = r1.terminate()
                r0.onError(r1)
                return
            L_0x004c:
                if (r5 == 0) goto L_0x0052
                r0.onComplete()
                return
            L_0x0052:
                java.lang.Object r5 = r1.get()
                io.reactivex.internal.operators.observable.ObservableSwitchMap$SwitchMapInnerObserver r5 = (io.reactivex.internal.operators.observable.ObservableSwitchMap.SwitchMapInnerObserver) r5
                if (r5 == 0) goto L_0x00d7
                pl.o<R> r7 = r5.queue
                if (r7 == 0) goto L_0x00d7
                boolean r8 = r5.done
                r9 = 0
                if (r8 == 0) goto L_0x0080
                boolean r8 = r7.isEmpty()
                if (r2 == 0) goto L_0x006f
                if (r8 == 0) goto L_0x0080
                androidx.camera.view.o.a(r1, r5, r9)
                goto L_0x000f
            L_0x006f:
                io.reactivex.internal.util.AtomicThrowable r10 = r13.errors
                java.lang.Object r10 = r10.get()
                java.lang.Throwable r10 = (java.lang.Throwable) r10
                if (r10 == 0) goto L_0x007a
                goto L_0x0042
            L_0x007a:
                if (r8 == 0) goto L_0x0080
                androidx.camera.view.o.a(r1, r5, r9)
                goto L_0x000f
            L_0x0080:
                r8 = r6
            L_0x0081:
                boolean r10 = r13.cancelled
                if (r10 == 0) goto L_0x0086
                return
            L_0x0086:
                java.lang.Object r10 = r1.get()
                if (r5 == r10) goto L_0x008e
            L_0x008c:
                r8 = r3
                goto L_0x00cf
            L_0x008e:
                if (r2 != 0) goto L_0x009b
                io.reactivex.internal.util.AtomicThrowable r10 = r13.errors
                java.lang.Object r10 = r10.get()
                java.lang.Throwable r10 = (java.lang.Throwable) r10
                if (r10 == 0) goto L_0x009b
                goto L_0x0042
            L_0x009b:
                boolean r10 = r5.done
                java.lang.Object r11 = r7.poll()     // Catch:{ all -> 0x00a2 }
                goto L_0x00c0
            L_0x00a2:
                r8 = move-exception
                io.reactivex.exceptions.a.b(r8)
                io.reactivex.internal.util.AtomicThrowable r11 = r13.errors
                r11.addThrowable(r8)
                androidx.camera.view.o.a(r1, r5, r9)
                if (r2 != 0) goto L_0x00bb
                r13.a()
                io.reactivex.disposables.b r8 = r13.upstream
                r8.dispose()
                r13.done = r3
                goto L_0x00be
            L_0x00bb:
                r5.a()
            L_0x00be:
                r8 = r3
                r11 = r9
            L_0x00c0:
                if (r11 != 0) goto L_0x00c4
                r12 = r3
                goto L_0x00c5
            L_0x00c4:
                r12 = r6
            L_0x00c5:
                if (r10 == 0) goto L_0x00cd
                if (r12 == 0) goto L_0x00cd
                androidx.camera.view.o.a(r1, r5, r9)
                goto L_0x008c
            L_0x00cd:
                if (r12 == 0) goto L_0x00d3
            L_0x00cf:
                if (r8 == 0) goto L_0x00d7
                goto L_0x000f
            L_0x00d3:
                r0.onNext(r11)
                goto L_0x0081
            L_0x00d7:
                int r4 = -r4
                int r4 = r13.addAndGet(r4)
                if (r4 != 0) goto L_0x000f
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSwitchMap.SwitchMapObserver.b():void");
        }

        /* access modifiers changed from: package-private */
        public void c(SwitchMapInnerObserver<T, R> switchMapInnerObserver, Throwable th2) {
            if (switchMapInnerObserver.index != this.unique || !this.errors.addThrowable(th2)) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            if (!this.delayErrors) {
                this.upstream.dispose();
                this.done = true;
            }
            switchMapInnerObserver.done = true;
            b();
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                a();
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                b();
            }
        }

        public void onError(Throwable th2) {
            if (this.done || !this.errors.addThrowable(th2)) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            if (!this.delayErrors) {
                a();
            }
            this.done = true;
            b();
        }

        public void onNext(T t10) {
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver;
            long j10 = this.unique + 1;
            this.unique = j10;
            SwitchMapInnerObserver switchMapInnerObserver2 = this.active.get();
            if (switchMapInnerObserver2 != null) {
                switchMapInnerObserver2.a();
            }
            try {
                e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The ObservableSource returned is null");
                SwitchMapInnerObserver switchMapInnerObserver3 = new SwitchMapInnerObserver(this, j10, this.bufferSize);
                do {
                    switchMapInnerObserver = this.active.get();
                    if (switchMapInnerObserver == f89421a) {
                        return;
                    }
                } while (!androidx.camera.view.o.a(this.active, switchMapInnerObserver, switchMapInnerObserver3));
                e0Var.subscribe(switchMapInnerObserver3);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableSwitchMap(e0<T> e0Var, o<? super T, ? extends e0<? extends R>> oVar, int i10, boolean z10) {
        super(e0Var);
        this.f89418b = oVar;
        this.f89419c = i10;
        this.f89420d = z10;
    }

    public void subscribeActual(g0<? super R> g0Var) {
        if (!ObservableScalarXMap.b(this.f89489a, g0Var, this.f89418b)) {
            this.f89489a.subscribe(new SwitchMapObserver(g0Var, this.f89418b, this.f89419c, this.f89420d));
        }
    }
}
