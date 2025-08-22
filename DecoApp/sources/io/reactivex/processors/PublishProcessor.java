package io.reactivex.processors;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class PublishProcessor<T> extends a<T> {

    /* renamed from: d  reason: collision with root package name */
    static final PublishSubscription[] f90451d = new PublishSubscription[0];

    /* renamed from: e  reason: collision with root package name */
    static final PublishSubscription[] f90452e = new PublishSubscription[0];

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<PublishSubscription<T>[]> f90453b = new AtomicReference<>(f90452e);

    /* renamed from: c  reason: collision with root package name */
    Throwable f90454c;

    static final class PublishSubscription<T> extends AtomicLong implements q {
        private static final long serialVersionUID = 3562861878281475070L;
        final p<? super T> downstream;
        final PublishProcessor<T> parent;

        PublishSubscription(p<? super T> pVar, PublishProcessor<T> publishProcessor) {
            this.downstream = pVar;
            this.parent = publishProcessor;
        }

        public boolean a() {
            return get() == Long.MIN_VALUE;
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return get() == 0;
        }

        public void c() {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onComplete();
            }
        }

        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.V8(this);
            }
        }

        public void d(Throwable th2) {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onError(th2);
            } else {
                a.Y(th2);
            }
        }

        public void e(T t10) {
            long j10 = get();
            if (j10 != Long.MIN_VALUE) {
                if (j10 != 0) {
                    this.downstream.onNext(t10);
                    b.f(this, 1);
                    return;
                }
                cancel();
                this.downstream.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.b(this, j10);
            }
        }
    }

    PublishProcessor() {
    }

    @CheckReturnValue
    @NonNull
    public static <T> PublishProcessor<T> T8() {
        return new PublishProcessor<>();
    }

    @Nullable
    public Throwable N8() {
        if (this.f90453b.get() == f90451d) {
            return this.f90454c;
        }
        return null;
    }

    public boolean O8() {
        return this.f90453b.get() == f90451d && this.f90454c == null;
    }

    public boolean P8() {
        return ((PublishSubscription[]) this.f90453b.get()).length != 0;
    }

    public boolean Q8() {
        return this.f90453b.get() == f90451d && this.f90454c != null;
    }

    /* access modifiers changed from: package-private */
    public boolean S8(PublishSubscription<T> publishSubscription) {
        PublishSubscription[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = (PublishSubscription[]) this.f90453b.get();
            if (publishSubscriptionArr == f90451d) {
                return false;
            }
            int length = publishSubscriptionArr.length;
            publishSubscriptionArr2 = new PublishSubscription[(length + 1)];
            System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr2, 0, length);
            publishSubscriptionArr2[length] = publishSubscription;
        } while (!o.a(this.f90453b, publishSubscriptionArr, publishSubscriptionArr2));
        return true;
    }

    public boolean U8(T t10) {
        if (t10 == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        PublishSubscription[] publishSubscriptionArr = (PublishSubscription[]) this.f90453b.get();
        for (PublishSubscription b10 : publishSubscriptionArr) {
            if (b10.b()) {
                return false;
            }
        }
        for (PublishSubscription e10 : publishSubscriptionArr) {
            e10.e(t10);
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void V8(PublishSubscription<T> publishSubscription) {
        PublishSubscription<T>[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = (PublishSubscription[]) this.f90453b.get();
            if (publishSubscriptionArr != f90451d && publishSubscriptionArr != f90452e) {
                int length = publishSubscriptionArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (publishSubscriptionArr[i10] == publishSubscription) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        publishSubscriptionArr2 = f90452e;
                    } else {
                        PublishSubscription[] publishSubscriptionArr3 = new PublishSubscription[(length - 1)];
                        System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr3, 0, i10);
                        System.arraycopy(publishSubscriptionArr, i10 + 1, publishSubscriptionArr3, i10, (length - i10) - 1);
                        publishSubscriptionArr2 = publishSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90453b, publishSubscriptionArr, publishSubscriptionArr2));
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        PublishSubscription publishSubscription = new PublishSubscription(pVar, this);
        pVar.onSubscribe(publishSubscription);
        if (!S8(publishSubscription)) {
            Throwable th2 = this.f90454c;
            if (th2 != null) {
                pVar.onError(th2);
            } else {
                pVar.onComplete();
            }
        } else if (publishSubscription.a()) {
            V8(publishSubscription);
        }
    }

    public void onComplete() {
        PublishSubscription<T>[] publishSubscriptionArr = this.f90453b.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = f90451d;
        if (publishSubscriptionArr != publishSubscriptionArr2) {
            for (PublishSubscription c10 : (PublishSubscription[]) this.f90453b.getAndSet(publishSubscriptionArr2)) {
                c10.c();
            }
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishSubscription<T>[] publishSubscriptionArr = this.f90453b.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = f90451d;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            a.Y(th2);
            return;
        }
        this.f90454c = th2;
        for (PublishSubscription d10 : (PublishSubscription[]) this.f90453b.getAndSet(publishSubscriptionArr2)) {
            d10.d(th2);
        }
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishSubscription e10 : (PublishSubscription[]) this.f90453b.get()) {
            e10.e(t10);
        }
    }

    public void onSubscribe(q qVar) {
        if (this.f90453b.get() == f90451d) {
            qVar.cancel();
        } else {
            qVar.request(Long.MAX_VALUE);
        }
    }
}
