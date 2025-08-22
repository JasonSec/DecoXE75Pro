package io.reactivex.processors;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class AsyncProcessor<T> extends a<T> {

    /* renamed from: e  reason: collision with root package name */
    static final AsyncSubscription[] f90422e = new AsyncSubscription[0];

    /* renamed from: f  reason: collision with root package name */
    static final AsyncSubscription[] f90423f = new AsyncSubscription[0];

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<AsyncSubscription<T>[]> f90424b = new AtomicReference<>(f90422e);

    /* renamed from: c  reason: collision with root package name */
    Throwable f90425c;

    /* renamed from: d  reason: collision with root package name */
    T f90426d;

    static final class AsyncSubscription<T> extends DeferredScalarSubscription<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncProcessor<T> parent;

        AsyncSubscription(p<? super T> pVar, AsyncProcessor<T> asyncProcessor) {
            super(pVar);
            this.parent = asyncProcessor;
        }

        public void cancel() {
            if (super.tryCancel()) {
                this.parent.Y8(this);
            }
        }

        /* access modifiers changed from: package-private */
        public void onComplete() {
            if (!isCancelled()) {
                this.downstream.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void onError(Throwable th2) {
            if (isCancelled()) {
                a.Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }
    }

    AsyncProcessor() {
    }

    @CheckReturnValue
    @NonNull
    public static <T> AsyncProcessor<T> T8() {
        return new AsyncProcessor<>();
    }

    @Nullable
    public Throwable N8() {
        if (this.f90424b.get() == f90423f) {
            return this.f90425c;
        }
        return null;
    }

    public boolean O8() {
        return this.f90424b.get() == f90423f && this.f90425c == null;
    }

    public boolean P8() {
        return ((AsyncSubscription[]) this.f90424b.get()).length != 0;
    }

    public boolean Q8() {
        return this.f90424b.get() == f90423f && this.f90425c != null;
    }

    /* access modifiers changed from: package-private */
    public boolean S8(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription[] asyncSubscriptionArr;
        AsyncSubscription[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = (AsyncSubscription[]) this.f90424b.get();
            if (asyncSubscriptionArr == f90423f) {
                return false;
            }
            int length = asyncSubscriptionArr.length;
            asyncSubscriptionArr2 = new AsyncSubscription[(length + 1)];
            System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr2, 0, length);
            asyncSubscriptionArr2[length] = asyncSubscription;
        } while (!o.a(this.f90424b, asyncSubscriptionArr, asyncSubscriptionArr2));
        return true;
    }

    @Nullable
    public T U8() {
        if (this.f90424b.get() == f90423f) {
            return this.f90426d;
        }
        return null;
    }

    @Deprecated
    public Object[] V8() {
        Object U8 = U8();
        if (U8 == null) {
            return new Object[0];
        }
        return new Object[]{U8};
    }

    @Deprecated
    public T[] W8(T[] tArr) {
        T U8 = U8();
        if (U8 == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = Arrays.copyOf(tArr, 1);
        }
        tArr[0] = U8;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }

    public boolean X8() {
        return this.f90424b.get() == f90423f && this.f90426d != null;
    }

    /* access modifiers changed from: package-private */
    public void Y8(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = (AsyncSubscription[]) this.f90424b.get();
            int length = asyncSubscriptionArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (asyncSubscriptionArr[i10] == asyncSubscription) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        asyncSubscriptionArr2 = f90422e;
                    } else {
                        AsyncSubscription[] asyncSubscriptionArr3 = new AsyncSubscription[(length - 1)];
                        System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr3, 0, i10);
                        System.arraycopy(asyncSubscriptionArr, i10 + 1, asyncSubscriptionArr3, i10, (length - i10) - 1);
                        asyncSubscriptionArr2 = asyncSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90424b, asyncSubscriptionArr, asyncSubscriptionArr2));
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        AsyncSubscription asyncSubscription = new AsyncSubscription(pVar, this);
        pVar.onSubscribe(asyncSubscription);
        if (!S8(asyncSubscription)) {
            Throwable th2 = this.f90425c;
            if (th2 != null) {
                pVar.onError(th2);
                return;
            }
            T t10 = this.f90426d;
            if (t10 != null) {
                asyncSubscription.complete(t10);
            } else {
                asyncSubscription.onComplete();
            }
        } else if (asyncSubscription.isCancelled()) {
            Y8(asyncSubscription);
        }
    }

    public void onComplete() {
        AsyncSubscription<T>[] asyncSubscriptionArr = this.f90424b.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = f90423f;
        if (asyncSubscriptionArr != asyncSubscriptionArr2) {
            T t10 = this.f90426d;
            AsyncSubscription[] asyncSubscriptionArr3 = (AsyncSubscription[]) this.f90424b.getAndSet(asyncSubscriptionArr2);
            int i10 = 0;
            if (t10 == null) {
                int length = asyncSubscriptionArr3.length;
                while (i10 < length) {
                    asyncSubscriptionArr3[i10].onComplete();
                    i10++;
                }
                return;
            }
            int length2 = asyncSubscriptionArr3.length;
            while (i10 < length2) {
                asyncSubscriptionArr3[i10].complete(t10);
                i10++;
            }
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncSubscription<T>[] asyncSubscriptionArr = this.f90424b.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = f90423f;
        if (asyncSubscriptionArr == asyncSubscriptionArr2) {
            a.Y(th2);
            return;
        }
        this.f90426d = null;
        this.f90425c = th2;
        for (AsyncSubscription onError : (AsyncSubscription[]) this.f90424b.getAndSet(asyncSubscriptionArr2)) {
            onError.onError(th2);
        }
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90424b.get() != f90423f) {
            this.f90426d = t10;
        }
    }

    public void onSubscribe(q qVar) {
        if (this.f90424b.get() == f90423f) {
            qVar.cancel();
        } else {
            qVar.request(Long.MAX_VALUE);
        }
    }
}
