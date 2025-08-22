package io.reactivex.subjects;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class a<T> extends c<T> {

    /* renamed from: h  reason: collision with root package name */
    private static final Object[] f90560h = new Object[0];

    /* renamed from: i  reason: collision with root package name */
    static final C0566a[] f90561i = new C0566a[0];

    /* renamed from: j  reason: collision with root package name */
    static final C0566a[] f90562j = new C0566a[0];

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<Object> f90563a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<C0566a<T>[]> f90564b;

    /* renamed from: c  reason: collision with root package name */
    final ReadWriteLock f90565c;

    /* renamed from: d  reason: collision with root package name */
    final Lock f90566d;

    /* renamed from: e  reason: collision with root package name */
    final Lock f90567e;

    /* renamed from: f  reason: collision with root package name */
    final AtomicReference<Throwable> f90568f;

    /* renamed from: g  reason: collision with root package name */
    long f90569g;

    /* renamed from: io.reactivex.subjects.a$a  reason: collision with other inner class name */
    static final class C0566a<T> implements b, a.C0563a<Object> {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f90570a;

        /* renamed from: b  reason: collision with root package name */
        final a<T> f90571b;

        /* renamed from: c  reason: collision with root package name */
        boolean f90572c;

        /* renamed from: d  reason: collision with root package name */
        boolean f90573d;

        /* renamed from: e  reason: collision with root package name */
        io.reactivex.internal.util.a<Object> f90574e;

        /* renamed from: f  reason: collision with root package name */
        boolean f90575f;

        /* renamed from: g  reason: collision with root package name */
        volatile boolean f90576g;

        /* renamed from: h  reason: collision with root package name */
        long f90577h;

        C0566a(g0<? super T> g0Var, a<T> aVar) {
            this.f90570a = g0Var;
            this.f90571b = aVar;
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
                boolean r0 = r4.f90576g
                if (r0 == 0) goto L_0x0005
                return
            L_0x0005:
                monitor-enter(r4)
                boolean r0 = r4.f90576g     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x000c
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                return
            L_0x000c:
                boolean r0 = r4.f90572c     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x0012
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                return
            L_0x0012:
                io.reactivex.subjects.a<T> r0 = r4.f90571b     // Catch:{ all -> 0x003e }
                java.util.concurrent.locks.Lock r1 = r0.f90566d     // Catch:{ all -> 0x003e }
                r1.lock()     // Catch:{ all -> 0x003e }
                long r2 = r0.f90569g     // Catch:{ all -> 0x003e }
                r4.f90577h = r2     // Catch:{ all -> 0x003e }
                java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r0.f90563a     // Catch:{ all -> 0x003e }
                java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x003e }
                r1.unlock()     // Catch:{ all -> 0x003e }
                r1 = 1
                if (r0 == 0) goto L_0x002b
                r2 = r1
                goto L_0x002c
            L_0x002b:
                r2 = 0
            L_0x002c:
                r4.f90573d = r2     // Catch:{ all -> 0x003e }
                r4.f90572c = r1     // Catch:{ all -> 0x003e }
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.a.C0566a.a():void");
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
                boolean r0 = r2.f90576g
                if (r0 == 0) goto L_0x0005
                return
            L_0x0005:
                monitor-enter(r2)
                io.reactivex.internal.util.a<java.lang.Object> r0 = r2.f90574e     // Catch:{ all -> 0x0017 }
                if (r0 != 0) goto L_0x000f
                r0 = 0
                r2.f90573d = r0     // Catch:{ all -> 0x0017 }
                monitor-exit(r2)     // Catch:{ all -> 0x0017 }
                return
            L_0x000f:
                r1 = 0
                r2.f90574e = r1     // Catch:{ all -> 0x0017 }
                monitor-exit(r2)     // Catch:{ all -> 0x0017 }
                r0.d(r2)
                goto L_0x0000
            L_0x0017:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0017 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.a.C0566a.b():void");
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0031, code lost:
            r2.f90575f = true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c(java.lang.Object r3, long r4) {
            /*
                r2 = this;
                boolean r0 = r2.f90576g
                if (r0 == 0) goto L_0x0005
                return
            L_0x0005:
                boolean r0 = r2.f90575f
                if (r0 != 0) goto L_0x0037
                monitor-enter(r2)
                boolean r0 = r2.f90576g     // Catch:{ all -> 0x0034 }
                if (r0 == 0) goto L_0x0010
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                return
            L_0x0010:
                long r0 = r2.f90577h     // Catch:{ all -> 0x0034 }
                int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r4 != 0) goto L_0x0018
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                return
            L_0x0018:
                boolean r4 = r2.f90573d     // Catch:{ all -> 0x0034 }
                if (r4 == 0) goto L_0x002d
                io.reactivex.internal.util.a<java.lang.Object> r4 = r2.f90574e     // Catch:{ all -> 0x0034 }
                if (r4 != 0) goto L_0x0028
                io.reactivex.internal.util.a r4 = new io.reactivex.internal.util.a     // Catch:{ all -> 0x0034 }
                r5 = 4
                r4.<init>(r5)     // Catch:{ all -> 0x0034 }
                r2.f90574e = r4     // Catch:{ all -> 0x0034 }
            L_0x0028:
                r4.c(r3)     // Catch:{ all -> 0x0034 }
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                return
            L_0x002d:
                r4 = 1
                r2.f90572c = r4     // Catch:{ all -> 0x0034 }
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                r2.f90575f = r4
                goto L_0x0037
            L_0x0034:
                r3 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0034 }
                throw r3
            L_0x0037:
                r2.test(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.a.C0566a.c(java.lang.Object, long):void");
        }

        public void dispose() {
            if (!this.f90576g) {
                this.f90576g = true;
                this.f90571b.r(this);
            }
        }

        public boolean isDisposed() {
            return this.f90576g;
        }

        public boolean test(Object obj) {
            return this.f90576g || NotificationLite.accept(obj, this.f90570a);
        }
    }

    a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f90565c = reentrantReadWriteLock;
        this.f90566d = reentrantReadWriteLock.readLock();
        this.f90567e = reentrantReadWriteLock.writeLock();
        this.f90564b = new AtomicReference<>(f90561i);
        this.f90563a = new AtomicReference<>();
        this.f90568f = new AtomicReference<>();
    }

    a(T t10) {
        this();
        this.f90563a.lazySet(io.reactivex.internal.functions.a.g(t10, "defaultValue is null"));
    }

    @CheckReturnValue
    @NonNull
    public static <T> a<T> l() {
        return new a<>();
    }

    @CheckReturnValue
    @NonNull
    public static <T> a<T> m(T t10) {
        return new a<>(t10);
    }

    @Nullable
    public Throwable f() {
        Object obj = this.f90563a.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    public boolean g() {
        return NotificationLite.isComplete(this.f90563a.get());
    }

    public boolean h() {
        return ((C0566a[]) this.f90564b.get()).length != 0;
    }

    public boolean i() {
        return NotificationLite.isError(this.f90563a.get());
    }

    /* access modifiers changed from: package-private */
    public boolean k(C0566a<T> aVar) {
        C0566a[] aVarArr;
        C0566a[] aVarArr2;
        do {
            aVarArr = (C0566a[]) this.f90564b.get();
            if (aVarArr == f90562j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new C0566a[(length + 1)];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!o.a(this.f90564b, aVarArr, aVarArr2));
        return true;
    }

    @Nullable
    public T n() {
        Object obj = this.f90563a.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return NotificationLite.getValue(obj);
    }

    @Deprecated
    public Object[] o() {
        Object[] objArr = f90560h;
        Object[] p10 = p(objArr);
        return p10 == objArr ? new Object[0] : p10;
    }

    public void onComplete() {
        if (o.a(this.f90568f, (Object) null, ExceptionHelper.f90335a)) {
            Object complete = NotificationLite.complete();
            for (C0566a c10 : u(complete)) {
                c10.c(complete, this.f90569g);
            }
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!o.a(this.f90568f, (Object) null, th2)) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        Object error = NotificationLite.error(th2);
        for (C0566a c10 : u(error)) {
            c10.c(error, this.f90569g);
        }
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90568f.get() == null) {
            Object next = NotificationLite.next(t10);
            s(next);
            for (C0566a c10 : (C0566a[]) this.f90564b.get()) {
                c10.c(next, this.f90569g);
            }
        }
    }

    public void onSubscribe(b bVar) {
        if (this.f90568f.get() != null) {
            bVar.dispose();
        }
    }

    @Deprecated
    public T[] p(T[] tArr) {
        Object obj = this.f90563a.get();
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

    public boolean q() {
        Object obj = this.f90563a.get();
        return obj != null && !NotificationLite.isComplete(obj) && !NotificationLite.isError(obj);
    }

    /* access modifiers changed from: package-private */
    public void r(C0566a<T> aVar) {
        C0566a<T>[] aVarArr;
        C0566a[] aVarArr2;
        do {
            aVarArr = (C0566a[]) this.f90564b.get();
            int length = aVarArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (aVarArr[i10] == aVar) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        aVarArr2 = f90561i;
                    } else {
                        C0566a[] aVarArr3 = new C0566a[(length - 1)];
                        System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                        System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                        aVarArr2 = aVarArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90564b, aVarArr, aVarArr2));
    }

    /* access modifiers changed from: package-private */
    public void s(Object obj) {
        this.f90567e.lock();
        this.f90569g++;
        this.f90563a.lazySet(obj);
        this.f90567e.unlock();
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        C0566a aVar = new C0566a(g0Var, this);
        g0Var.onSubscribe(aVar);
        if (!k(aVar)) {
            Throwable th2 = this.f90568f.get();
            if (th2 == ExceptionHelper.f90335a) {
                g0Var.onComplete();
            } else {
                g0Var.onError(th2);
            }
        } else if (aVar.f90576g) {
            r(aVar);
        } else {
            aVar.a();
        }
    }

    /* access modifiers changed from: package-private */
    public int t() {
        return ((C0566a[]) this.f90564b.get()).length;
    }

    /* access modifiers changed from: package-private */
    public C0566a<T>[] u(Object obj) {
        AtomicReference<C0566a<T>[]> atomicReference = this.f90564b;
        C0566a<T>[] aVarArr = f90562j;
        C0566a<T>[] aVarArr2 = (C0566a[]) atomicReference.getAndSet(aVarArr);
        if (aVarArr2 != aVarArr) {
            s(obj);
        }
        return aVarArr2;
    }
}
