package io.reactivex.processors;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;
import io.reactivex.internal.util.b;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class BehaviorProcessor<T> extends a<T> {

    /* renamed from: i  reason: collision with root package name */
    static final Object[] f90427i = new Object[0];

    /* renamed from: j  reason: collision with root package name */
    static final BehaviorSubscription[] f90428j = new BehaviorSubscription[0];

    /* renamed from: k  reason: collision with root package name */
    static final BehaviorSubscription[] f90429k = new BehaviorSubscription[0];

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<BehaviorSubscription<T>[]> f90430b;

    /* renamed from: c  reason: collision with root package name */
    final ReadWriteLock f90431c;

    /* renamed from: d  reason: collision with root package name */
    final Lock f90432d;

    /* renamed from: e  reason: collision with root package name */
    final Lock f90433e;

    /* renamed from: f  reason: collision with root package name */
    final AtomicReference<Object> f90434f;

    /* renamed from: g  reason: collision with root package name */
    final AtomicReference<Throwable> f90435g;

    /* renamed from: h  reason: collision with root package name */
    long f90436h;

    static final class BehaviorSubscription<T> extends AtomicLong implements q, a.C0563a<Object> {
        private static final long serialVersionUID = 3293175281126227086L;
        volatile boolean cancelled;
        final p<? super T> downstream;
        boolean emitting;
        boolean fastPath;
        long index;
        boolean next;
        a<Object> queue;
        final BehaviorProcessor<T> state;

        BehaviorSubscription(p<? super T> pVar, BehaviorProcessor<T> behaviorProcessor) {
            this.downstream = pVar;
            this.state = behaviorProcessor;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
            if (r0 == null) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0037, code lost:
            if (test(r0) == false) goto L_0x003a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0039, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x003a, code lost:
            b();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a() {
            /*
                r4 = this;
                boolean r0 = r4.cancelled
                if (r0 == 0) goto L_0x0005
                return
            L_0x0005:
                monitor-enter(r4)
                boolean r0 = r4.cancelled     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x000c
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                return
            L_0x000c:
                boolean r0 = r4.next     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x0012
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                return
            L_0x0012:
                io.reactivex.processors.BehaviorProcessor<T> r0 = r4.state     // Catch:{ all -> 0x003e }
                java.util.concurrent.locks.Lock r1 = r0.f90432d     // Catch:{ all -> 0x003e }
                r1.lock()     // Catch:{ all -> 0x003e }
                long r2 = r0.f90436h     // Catch:{ all -> 0x003e }
                r4.index = r2     // Catch:{ all -> 0x003e }
                java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r0.f90434f     // Catch:{ all -> 0x003e }
                java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x003e }
                r1.unlock()     // Catch:{ all -> 0x003e }
                r1 = 1
                if (r0 == 0) goto L_0x002b
                r2 = r1
                goto L_0x002c
            L_0x002b:
                r2 = 0
            L_0x002c:
                r4.emitting = r2     // Catch:{ all -> 0x003e }
                r4.next = r1     // Catch:{ all -> 0x003e }
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x003d
                boolean r0 = r4.test(r0)
                if (r0 == 0) goto L_0x003a
                return
            L_0x003a:
                r4.b()
            L_0x003d:
                return
            L_0x003e:
                r0 = move-exception
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.BehaviorProcessor.BehaviorSubscription.a():void");
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0013, code lost:
            r0.d(r2);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b() {
            /*
                r2 = this;
            L_0x0000:
                boolean r0 = r2.cancelled
                if (r0 == 0) goto L_0x0005
                return
            L_0x0005:
                monitor-enter(r2)
                io.reactivex.internal.util.a<java.lang.Object> r0 = r2.queue     // Catch:{ all -> 0x0017 }
                if (r0 != 0) goto L_0x000f
                r0 = 0
                r2.emitting = r0     // Catch:{ all -> 0x0017 }
                monitor-exit(r2)     // Catch:{ all -> 0x0017 }
                return
            L_0x000f:
                r1 = 0
                r2.queue = r1     // Catch:{ all -> 0x0017 }
                monitor-exit(r2)     // Catch:{ all -> 0x0017 }
                r0.d(r2)
                goto L_0x0000
            L_0x0017:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0017 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.BehaviorProcessor.BehaviorSubscription.b():void");
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0031, code lost:
            r2.fastPath = true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c(java.lang.Object r3, long r4) {
            /*
                r2 = this;
                boolean r0 = r2.cancelled
                if (r0 == 0) goto L_0x0005
                return
            L_0x0005:
                boolean r0 = r2.fastPath
                if (r0 != 0) goto L_0x0037
                monitor-enter(r2)
                boolean r0 = r2.cancelled     // Catch:{ all -> 0x0034 }
                if (r0 == 0) goto L_0x0010
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                return
            L_0x0010:
                long r0 = r2.index     // Catch:{ all -> 0x0034 }
                int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r4 != 0) goto L_0x0018
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                return
            L_0x0018:
                boolean r4 = r2.emitting     // Catch:{ all -> 0x0034 }
                if (r4 == 0) goto L_0x002d
                io.reactivex.internal.util.a<java.lang.Object> r4 = r2.queue     // Catch:{ all -> 0x0034 }
                if (r4 != 0) goto L_0x0028
                io.reactivex.internal.util.a r4 = new io.reactivex.internal.util.a     // Catch:{ all -> 0x0034 }
                r5 = 4
                r4.<init>(r5)     // Catch:{ all -> 0x0034 }
                r2.queue = r4     // Catch:{ all -> 0x0034 }
            L_0x0028:
                r4.c(r3)     // Catch:{ all -> 0x0034 }
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                return
            L_0x002d:
                r4 = 1
                r2.next = r4     // Catch:{ all -> 0x0034 }
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                r2.fastPath = r4
                goto L_0x0037
            L_0x0034:
                r3 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                throw r3
            L_0x0037:
                r2.test(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.BehaviorProcessor.BehaviorSubscription.c(java.lang.Object, long):void");
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.a9(this);
            }
        }

        public boolean d() {
            return get() == 0;
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this, j10);
            }
        }

        public boolean test(Object obj) {
            if (this.cancelled) {
                return true;
            }
            if (NotificationLite.isComplete(obj)) {
                this.downstream.onComplete();
                return true;
            } else if (NotificationLite.isError(obj)) {
                this.downstream.onError(NotificationLite.getError(obj));
                return true;
            } else {
                long j10 = get();
                if (j10 != 0) {
                    this.downstream.onNext(NotificationLite.getValue(obj));
                    if (j10 == Long.MAX_VALUE) {
                        return false;
                    }
                    decrementAndGet();
                    return false;
                }
                cancel();
                this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                return true;
            }
        }
    }

    BehaviorProcessor() {
        this.f90434f = new AtomicReference<>();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f90431c = reentrantReadWriteLock;
        this.f90432d = reentrantReadWriteLock.readLock();
        this.f90433e = reentrantReadWriteLock.writeLock();
        this.f90430b = new AtomicReference<>(f90428j);
        this.f90435g = new AtomicReference<>();
    }

    BehaviorProcessor(T t10) {
        this();
        this.f90434f.lazySet(io.reactivex.internal.functions.a.g(t10, "defaultValue is null"));
    }

    @CheckReturnValue
    @NonNull
    public static <T> BehaviorProcessor<T> T8() {
        return new BehaviorProcessor<>();
    }

    @CheckReturnValue
    @NonNull
    public static <T> BehaviorProcessor<T> U8(T t10) {
        io.reactivex.internal.functions.a.g(t10, "defaultValue is null");
        return new BehaviorProcessor<>(t10);
    }

    @Nullable
    public Throwable N8() {
        Object obj = this.f90434f.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    public boolean O8() {
        return NotificationLite.isComplete(this.f90434f.get());
    }

    public boolean P8() {
        return ((BehaviorSubscription[]) this.f90430b.get()).length != 0;
    }

    public boolean Q8() {
        return NotificationLite.isError(this.f90434f.get());
    }

    /* access modifiers changed from: package-private */
    public boolean S8(BehaviorSubscription<T> behaviorSubscription) {
        BehaviorSubscription[] behaviorSubscriptionArr;
        BehaviorSubscription[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = (BehaviorSubscription[]) this.f90430b.get();
            if (behaviorSubscriptionArr == f90429k) {
                return false;
            }
            int length = behaviorSubscriptionArr.length;
            behaviorSubscriptionArr2 = new BehaviorSubscription[(length + 1)];
            System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr2, 0, length);
            behaviorSubscriptionArr2[length] = behaviorSubscription;
        } while (!o.a(this.f90430b, behaviorSubscriptionArr, behaviorSubscriptionArr2));
        return true;
    }

    @Nullable
    public T V8() {
        Object obj = this.f90434f.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return NotificationLite.getValue(obj);
    }

    @Deprecated
    public Object[] W8() {
        Object[] objArr = f90427i;
        Object[] X8 = X8(objArr);
        return X8 == objArr ? new Object[0] : X8;
    }

    @Deprecated
    public T[] X8(T[] tArr) {
        Object obj = this.f90434f.get();
        if (obj == null || NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        T value = NotificationLite.getValue(obj);
        if (tArr.length != 0) {
            tArr[0] = value;
            if (tArr.length == 1) {
                return tArr;
            }
            tArr[1] = null;
            return tArr;
        }
        T[] tArr2 = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1);
        tArr2[0] = value;
        return tArr2;
    }

    public boolean Y8() {
        Object obj = this.f90434f.get();
        return obj != null && !NotificationLite.isComplete(obj) && !NotificationLite.isError(obj);
    }

    public boolean Z8(T t10) {
        if (t10 == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        BehaviorSubscription[] behaviorSubscriptionArr = (BehaviorSubscription[]) this.f90430b.get();
        for (BehaviorSubscription d10 : behaviorSubscriptionArr) {
            if (d10.d()) {
                return false;
            }
        }
        Object next = NotificationLite.next(t10);
        b9(next);
        for (BehaviorSubscription c10 : behaviorSubscriptionArr) {
            c10.c(next, this.f90436h);
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void a9(BehaviorSubscription<T> behaviorSubscription) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr;
        BehaviorSubscription[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = (BehaviorSubscription[]) this.f90430b.get();
            int length = behaviorSubscriptionArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (behaviorSubscriptionArr[i10] == behaviorSubscription) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        behaviorSubscriptionArr2 = f90428j;
                    } else {
                        BehaviorSubscription[] behaviorSubscriptionArr3 = new BehaviorSubscription[(length - 1)];
                        System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr3, 0, i10);
                        System.arraycopy(behaviorSubscriptionArr, i10 + 1, behaviorSubscriptionArr3, i10, (length - i10) - 1);
                        behaviorSubscriptionArr2 = behaviorSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90430b, behaviorSubscriptionArr, behaviorSubscriptionArr2));
    }

    /* access modifiers changed from: package-private */
    public void b9(Object obj) {
        Lock lock = this.f90433e;
        lock.lock();
        this.f90436h++;
        this.f90434f.lazySet(obj);
        lock.unlock();
    }

    /* access modifiers changed from: package-private */
    public int c9() {
        return ((BehaviorSubscription[]) this.f90430b.get()).length;
    }

    /* access modifiers changed from: package-private */
    public BehaviorSubscription<T>[] d9(Object obj) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr = (BehaviorSubscription[]) this.f90430b.get();
        BehaviorSubscription<T>[] behaviorSubscriptionArr2 = f90429k;
        if (!(behaviorSubscriptionArr == behaviorSubscriptionArr2 || (behaviorSubscriptionArr = (BehaviorSubscription[]) this.f90430b.getAndSet(behaviorSubscriptionArr2)) == behaviorSubscriptionArr2)) {
            b9(obj);
        }
        return behaviorSubscriptionArr;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        BehaviorSubscription behaviorSubscription = new BehaviorSubscription(pVar, this);
        pVar.onSubscribe(behaviorSubscription);
        if (!S8(behaviorSubscription)) {
            Throwable th2 = this.f90435g.get();
            if (th2 == ExceptionHelper.f90335a) {
                pVar.onComplete();
            } else {
                pVar.onError(th2);
            }
        } else if (behaviorSubscription.cancelled) {
            a9(behaviorSubscription);
        } else {
            behaviorSubscription.a();
        }
    }

    public void onComplete() {
        if (o.a(this.f90435g, (Object) null, ExceptionHelper.f90335a)) {
            Object complete = NotificationLite.complete();
            for (BehaviorSubscription c10 : d9(complete)) {
                c10.c(complete, this.f90436h);
            }
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!o.a(this.f90435g, (Object) null, th2)) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        Object error = NotificationLite.error(th2);
        for (BehaviorSubscription c10 : d9(error)) {
            c10.c(error, this.f90436h);
        }
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90435g.get() == null) {
            Object next = NotificationLite.next(t10);
            b9(next);
            for (BehaviorSubscription c10 : (BehaviorSubscription[]) this.f90430b.get()) {
                c10.c(next, this.f90436h);
            }
        }
    }

    public void onSubscribe(q qVar) {
        if (this.f90435g.get() != null) {
            qVar.cancel();
        } else {
            qVar.request(Long.MAX_VALUE);
        }
    }
}
