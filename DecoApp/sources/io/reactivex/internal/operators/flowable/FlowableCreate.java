package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import io.reactivex.l;
import io.reactivex.m;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.f;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.n;

public final class FlowableCreate<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final m<T> f88238b;

    /* renamed from: c  reason: collision with root package name */
    final BackpressureStrategy f88239c;

    static abstract class BaseEmitter<T> extends AtomicLong implements l<T>, q {
        private static final long serialVersionUID = 7326289992464377023L;
        final p<? super T> downstream;
        final SequentialDisposable serial = new SequentialDisposable();

        BaseEmitter(p<? super T> pVar) {
            this.downstream = pVar;
        }

        public boolean a(Throwable th2) {
            return f(th2);
        }

        public final void b(f fVar) {
            c(new CancellableDisposable(fVar));
        }

        public final void c(b bVar) {
            this.serial.update(bVar);
        }

        public final void cancel() {
            this.serial.dispose();
            h();
        }

        public final long d() {
            return get();
        }

        /* access modifiers changed from: protected */
        public void e() {
            if (!isCancelled()) {
                try {
                    this.downstream.onComplete();
                } finally {
                    this.serial.dispose();
                }
            }
        }

        /* JADX INFO: finally extract failed */
        /* access modifiers changed from: protected */
        public boolean f(Throwable th2) {
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isCancelled()) {
                return false;
            }
            try {
                this.downstream.onError(th2);
                this.serial.dispose();
                return true;
            } catch (Throwable th3) {
                this.serial.dispose();
                throw th3;
            }
        }

        /* access modifiers changed from: package-private */
        public void g() {
        }

        /* access modifiers changed from: package-private */
        public void h() {
        }

        public final boolean isCancelled() {
            return this.serial.isDisposed();
        }

        public void onComplete() {
            e();
        }

        public final void onError(Throwable th2) {
            if (!a(th2)) {
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public final void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                io.reactivex.internal.util.b.a(this, j10);
                g();
            }
        }

        public final l<T> serialize() {
            return new SerializedEmitter(this);
        }

        public String toString() {
            return String.format("%s{%s}", new Object[]{getClass().getSimpleName(), super.toString()});
        }
    }

    static final class BufferAsyncEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 2427151001689639875L;
        volatile boolean done;
        Throwable error;
        final io.reactivex.internal.queue.a<T> queue;
        final AtomicInteger wip = new AtomicInteger();

        BufferAsyncEmitter(p<? super T> pVar, int i10) {
            super(pVar);
            this.queue = new io.reactivex.internal.queue.a<>(i10);
        }

        public boolean a(Throwable th2) {
            if (this.done || isCancelled()) {
                return false;
            }
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.error = th2;
            this.done = true;
            i();
            return true;
        }

        /* access modifiers changed from: package-private */
        public void g() {
            i();
        }

        /* access modifiers changed from: package-private */
        public void h() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        /* access modifiers changed from: package-private */
        public void i() {
            int i10;
            if (this.wip.getAndIncrement() == 0) {
                p<? super T> pVar = this.downstream;
                io.reactivex.internal.queue.a<T> aVar = this.queue;
                int i11 = 1;
                do {
                    long j10 = get();
                    long j11 = 0;
                    while (true) {
                        i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                        if (i10 == 0) {
                            break;
                        } else if (isCancelled()) {
                            aVar.clear();
                            return;
                        } else {
                            boolean z10 = this.done;
                            T poll = aVar.poll();
                            boolean z11 = poll == null;
                            if (z10 && z11) {
                                Throwable th2 = this.error;
                                if (th2 != null) {
                                    f(th2);
                                    return;
                                } else {
                                    e();
                                    return;
                                }
                            } else if (z11) {
                                break;
                            } else {
                                pVar.onNext(poll);
                                j11++;
                            }
                        }
                    }
                    if (i10 == 0) {
                        if (isCancelled()) {
                            aVar.clear();
                            return;
                        }
                        boolean z12 = this.done;
                        boolean isEmpty = aVar.isEmpty();
                        if (z12 && isEmpty) {
                            Throwable th3 = this.error;
                            if (th3 != null) {
                                f(th3);
                                return;
                            } else {
                                e();
                                return;
                            }
                        }
                    }
                    if (j11 != 0) {
                        io.reactivex.internal.util.b.e(this, j11);
                    }
                    i11 = this.wip.addAndGet(-i11);
                } while (i11 != 0);
            }
        }

        public void onComplete() {
            this.done = true;
            i();
        }

        public void onNext(T t10) {
            if (!this.done && !isCancelled()) {
                if (t10 == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                this.queue.offer(t10);
                i();
            }
        }
    }

    static final class DropAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        DropAsyncEmitter(p<? super T> pVar) {
            super(pVar);
        }

        /* access modifiers changed from: package-private */
        public void i() {
        }
    }

    static final class ErrorAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        private static final long serialVersionUID = 338953216916120960L;

        ErrorAsyncEmitter(p<? super T> pVar) {
            super(pVar);
        }

        /* access modifiers changed from: package-private */
        public void i() {
            onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }
    }

    static final class LatestAsyncEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 4023437720691792495L;
        volatile boolean done;
        Throwable error;
        final AtomicReference<T> queue = new AtomicReference<>();
        final AtomicInteger wip = new AtomicInteger();

        LatestAsyncEmitter(p<? super T> pVar) {
            super(pVar);
        }

        public boolean a(Throwable th2) {
            if (this.done || isCancelled()) {
                return false;
            }
            if (th2 == null) {
                onError(new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
            this.error = th2;
            this.done = true;
            i();
            return true;
        }

        /* access modifiers changed from: package-private */
        public void g() {
            i();
        }

        /* access modifiers changed from: package-private */
        public void h() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.lazySet((Object) null);
            }
        }

        /* access modifiers changed from: package-private */
        public void i() {
            int i10;
            boolean z10;
            if (this.wip.getAndIncrement() == 0) {
                p<? super T> pVar = this.downstream;
                AtomicReference<T> atomicReference = this.queue;
                int i11 = 1;
                do {
                    long j10 = get();
                    long j11 = 0;
                    while (true) {
                        i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                        z10 = false;
                        if (i10 == 0) {
                            break;
                        } else if (isCancelled()) {
                            atomicReference.lazySet((Object) null);
                            return;
                        } else {
                            boolean z11 = this.done;
                            T andSet = atomicReference.getAndSet((Object) null);
                            boolean z12 = andSet == null;
                            if (z11 && z12) {
                                Throwable th2 = this.error;
                                if (th2 != null) {
                                    f(th2);
                                    return;
                                } else {
                                    e();
                                    return;
                                }
                            } else if (z12) {
                                break;
                            } else {
                                pVar.onNext(andSet);
                                j11++;
                            }
                        }
                    }
                    if (i10 == 0) {
                        if (isCancelled()) {
                            atomicReference.lazySet((Object) null);
                            return;
                        }
                        boolean z13 = this.done;
                        if (atomicReference.get() == null) {
                            z10 = true;
                        }
                        if (z13 && z10) {
                            Throwable th3 = this.error;
                            if (th3 != null) {
                                f(th3);
                                return;
                            } else {
                                e();
                                return;
                            }
                        }
                    }
                    if (j11 != 0) {
                        io.reactivex.internal.util.b.e(this, j11);
                    }
                    i11 = this.wip.addAndGet(-i11);
                } while (i11 != 0);
            }
        }

        public void onComplete() {
            this.done = true;
            i();
        }

        public void onNext(T t10) {
            if (!this.done && !isCancelled()) {
                if (t10 == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                this.queue.set(t10);
                i();
            }
        }
    }

    static final class MissingEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        MissingEmitter(p<? super T> pVar) {
            super(pVar);
        }

        public void onNext(T t10) {
            long j10;
            if (!isCancelled()) {
                if (t10 != null) {
                    this.downstream.onNext(t10);
                    do {
                        j10 = get();
                        if (j10 == 0 || compareAndSet(j10, j10 - 1)) {
                            return;
                        }
                        j10 = get();
                        return;
                    } while (compareAndSet(j10, j10 - 1));
                    return;
                }
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
        }
    }

    static abstract class NoOverflowBaseAsyncEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 4127754106204442833L;

        NoOverflowBaseAsyncEmitter(p<? super T> pVar) {
            super(pVar);
        }

        /* access modifiers changed from: package-private */
        public abstract void i();

        public final void onNext(T t10) {
            if (!isCancelled()) {
                if (t10 == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else if (get() != 0) {
                    this.downstream.onNext(t10);
                    io.reactivex.internal.util.b.e(this, 1);
                } else {
                    i();
                }
            }
        }
    }

    static final class SerializedEmitter<T> extends AtomicInteger implements l<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        volatile boolean done;
        final BaseEmitter<T> emitter;
        final AtomicThrowable error = new AtomicThrowable();
        final n<T> queue = new io.reactivex.internal.queue.a(16);

        SerializedEmitter(BaseEmitter<T> baseEmitter) {
            this.emitter = baseEmitter;
        }

        public boolean a(Throwable th2) {
            if (!this.emitter.isCancelled() && !this.done) {
                if (th2 == null) {
                    th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.error.addThrowable(th2)) {
                    this.done = true;
                    e();
                    return true;
                }
            }
            return false;
        }

        public void b(f fVar) {
            this.emitter.b(fVar);
        }

        public void c(b bVar) {
            this.emitter.c(bVar);
        }

        public long d() {
            return this.emitter.d();
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (getAndIncrement() == 0) {
                f();
            }
        }

        /* access modifiers changed from: package-private */
        public void f() {
            BaseEmitter<T> baseEmitter = this.emitter;
            n<T> nVar = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            int i10 = 1;
            while (!baseEmitter.isCancelled()) {
                if (atomicThrowable.get() != null) {
                    nVar.clear();
                    baseEmitter.onError(atomicThrowable.terminate());
                    return;
                }
                boolean z10 = this.done;
                T poll = nVar.poll();
                boolean z11 = poll == null;
                if (z10 && z11) {
                    baseEmitter.onComplete();
                    return;
                } else if (z11) {
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    baseEmitter.onNext(poll);
                }
            }
            nVar.clear();
        }

        public boolean isCancelled() {
            return this.emitter.isCancelled();
        }

        public void onComplete() {
            if (!this.emitter.isCancelled() && !this.done) {
                this.done = true;
                e();
            }
        }

        public void onError(Throwable th2) {
            if (!a(th2)) {
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void onNext(T t10) {
            if (!this.emitter.isCancelled() && !this.done) {
                if (t10 == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                if (get() != 0 || !compareAndSet(0, 1)) {
                    n<T> nVar = this.queue;
                    synchronized (nVar) {
                        nVar.offer(t10);
                    }
                    if (getAndIncrement() != 0) {
                        return;
                    }
                } else {
                    this.emitter.onNext(t10);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                f();
            }
        }

        public l<T> serialize() {
            return this;
        }

        public String toString() {
            return this.emitter.toString();
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f88240a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                io.reactivex.BackpressureStrategy[] r0 = io.reactivex.BackpressureStrategy.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f88240a = r0
                io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.MISSING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f88240a     // Catch:{ NoSuchFieldError -> 0x001d }
                io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.ERROR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f88240a     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.DROP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f88240a     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.LATEST     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCreate.a.<clinit>():void");
        }
    }

    public FlowableCreate(m<T> mVar, BackpressureStrategy backpressureStrategy) {
        this.f88238b = mVar;
        this.f88239c = backpressureStrategy;
    }

    public void l6(p<? super T> pVar) {
        int i10 = a.f88240a[this.f88239c.ordinal()];
        BaseEmitter bufferAsyncEmitter = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? new BufferAsyncEmitter(pVar, j.Y()) : new LatestAsyncEmitter(pVar) : new DropAsyncEmitter(pVar) : new ErrorAsyncEmitter(pVar) : new MissingEmitter(pVar);
        pVar.onSubscribe(bufferAsyncEmitter);
        try {
            this.f88238b.a(bufferAsyncEmitter);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            bufferAsyncEmitter.onError(th2);
        }
    }
}
