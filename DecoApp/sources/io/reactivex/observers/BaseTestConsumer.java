package io.reactivex.observers;

import androidx.lifecycle.CoroutineLiveDataKt;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.VolatileSizeArrayList;
import io.reactivex.observers.BaseTestConsumer;
import io.reactivex.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import ol.r;

public abstract class BaseTestConsumer<T, U extends BaseTestConsumer<T, U>> implements b {

    /* renamed from: a  reason: collision with root package name */
    protected final CountDownLatch f90360a = new CountDownLatch(1);

    /* renamed from: b  reason: collision with root package name */
    protected final List<T> f90361b = new VolatileSizeArrayList();

    /* renamed from: c  reason: collision with root package name */
    protected final List<Throwable> f90362c = new VolatileSizeArrayList();

    /* renamed from: d  reason: collision with root package name */
    protected long f90363d;

    /* renamed from: e  reason: collision with root package name */
    protected Thread f90364e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f90365f;

    /* renamed from: g  reason: collision with root package name */
    protected int f90366g;

    /* renamed from: h  reason: collision with root package name */
    protected int f90367h;

    /* renamed from: i  reason: collision with root package name */
    protected CharSequence f90368i;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f90369j;

    public enum TestWaitStrategy implements Runnable {
        SPIN {
            public void run() {
            }
        },
        YIELD {
            public void run() {
                Thread.yield();
            }
        },
        SLEEP_1MS {
            public void run() {
                TestWaitStrategy.sleep(1);
            }
        },
        SLEEP_10MS {
            public void run() {
                TestWaitStrategy.sleep(10);
            }
        },
        SLEEP_100MS {
            public void run() {
                TestWaitStrategy.sleep(100);
            }
        },
        SLEEP_1000MS {
            public void run() {
                TestWaitStrategy.sleep(1000);
            }
        };

        static void sleep(int i10) {
            try {
                Thread.sleep((long) i10);
            } catch (InterruptedException e10) {
                throw new RuntimeException(e10);
            }
        }

        public abstract void run();
    }

    public static String Y(Object obj) {
        if (obj == null) {
            return "null";
        }
        return obj + " (class: " + obj.getClass().getSimpleName() + ")";
    }

    public final U A(int i10) {
        int size = this.f90361b.size();
        if (size == i10) {
            return this;
        }
        throw T("Value counts differ; expected: " + i10 + " but was: " + size);
    }

    public final U B(Iterable<? extends T> iterable) {
        boolean hasNext;
        boolean hasNext2;
        Iterator<T> it2 = this.f90361b.iterator();
        Iterator<? extends T> it3 = iterable.iterator();
        int i10 = 0;
        while (true) {
            hasNext = it3.hasNext();
            hasNext2 = it2.hasNext();
            if (hasNext2 && hasNext) {
                Object next = it3.next();
                T next2 = it2.next();
                if (io.reactivex.internal.functions.a.c(next, next2)) {
                    i10++;
                } else {
                    throw T("Values at position " + i10 + " differ; expected: " + Y(next) + " but was: " + Y(next2));
                }
            }
        }
        if (hasNext2) {
            throw T("More values received than expected (" + i10 + ")");
        } else if (!hasNext) {
            return this;
        } else {
            throw T("Fewer values received than expected (" + i10 + ")");
        }
    }

    public final U C(Iterable<? extends T> iterable) {
        return t().B(iterable).l().o();
    }

    public final U D(Collection<? extends T> collection) {
        if (collection.isEmpty()) {
            n();
            return this;
        }
        for (T next : this.f90361b) {
            if (!collection.contains(next)) {
                throw T("Value not in the expected collection: " + Y(next));
            }
        }
        return this;
    }

    public final U E(Collection<? extends T> collection) {
        return t().D(collection).l().o();
    }

    public final U F(T... tArr) {
        int size = this.f90361b.size();
        if (size == tArr.length) {
            int i10 = 0;
            while (i10 < size) {
                T t10 = this.f90361b.get(i10);
                T t11 = tArr[i10];
                if (io.reactivex.internal.functions.a.c(t11, t10)) {
                    i10++;
                } else {
                    throw T("Values at position " + i10 + " differ; expected: " + Y(t11) + " but was: " + Y(t10));
                }
            }
            return this;
        }
        throw T("Value count differs; expected: " + tArr.length + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Arrays.toString(tArr) + " but was: " + size + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f90361b);
    }

    public final U G(T... tArr) {
        return t().F(tArr).l().o();
    }

    public final U H() throws InterruptedException {
        if (this.f90360a.getCount() == 0) {
            return this;
        }
        this.f90360a.await();
        return this;
    }

    public final boolean I(long j10, TimeUnit timeUnit) throws InterruptedException {
        boolean z10 = this.f90360a.getCount() == 0 || this.f90360a.await(j10, timeUnit);
        this.f90369j = !z10;
        return z10;
    }

    public final U J(int i10) {
        return L(i10, TestWaitStrategy.SLEEP_10MS, CoroutineLiveDataKt.f11872a);
    }

    public final U K(int i10, Runnable runnable) {
        return L(i10, runnable, CoroutineLiveDataKt.f11872a);
    }

    public final U L(int i10, Runnable runnable, long j10) {
        long currentTimeMillis = System.currentTimeMillis();
        while (true) {
            if (j10 <= 0 || System.currentTimeMillis() - currentTimeMillis < j10) {
                if (this.f90360a.getCount() == 0 || this.f90361b.size() >= i10) {
                    break;
                }
                runnable.run();
            } else {
                this.f90369j = true;
                break;
            }
        }
        return this;
    }

    public final U M(long j10, TimeUnit timeUnit) {
        try {
            if (!this.f90360a.await(j10, timeUnit)) {
                this.f90369j = true;
                dispose();
            }
            return this;
        } catch (InterruptedException e10) {
            dispose();
            throw ExceptionHelper.f(e10);
        }
    }

    public final boolean N() {
        try {
            H();
            return true;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final boolean O(long j10, TimeUnit timeUnit) {
        try {
            return I(j10, timeUnit);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final U P() {
        this.f90369j = false;
        return this;
    }

    public final long Q() {
        return this.f90363d;
    }

    public final int R() {
        return this.f90362c.size();
    }

    public final List<Throwable> S() {
        return this.f90362c;
    }

    /* access modifiers changed from: protected */
    public final AssertionError T(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 64);
        sb2.append(str);
        sb2.append(" (");
        sb2.append("latch = ");
        sb2.append(this.f90360a.getCount());
        sb2.append(", ");
        sb2.append("values = ");
        sb2.append(this.f90361b.size());
        sb2.append(", ");
        sb2.append("errors = ");
        sb2.append(this.f90362c.size());
        sb2.append(", ");
        sb2.append("completions = ");
        sb2.append(this.f90363d);
        if (this.f90369j) {
            sb2.append(", timeout!");
        }
        if (isDisposed()) {
            sb2.append(", disposed!");
        }
        CharSequence charSequence = this.f90368i;
        if (charSequence != null) {
            sb2.append(", tag = ");
            sb2.append(charSequence);
        }
        sb2.append(')');
        AssertionError assertionError = new AssertionError(sb2.toString());
        if (!this.f90362c.isEmpty()) {
            assertionError.initCause(this.f90362c.size() == 1 ? this.f90362c.get(0) : new CompositeException((Iterable<? extends Throwable>) this.f90362c));
        }
        return assertionError;
    }

    public final List<List<Object>> U() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(a0());
        arrayList.add(S());
        ArrayList arrayList2 = new ArrayList();
        for (long j10 = 0; j10 < this.f90363d; j10++) {
            arrayList2.add(y.a());
        }
        arrayList.add(arrayList2);
        return arrayList;
    }

    public final boolean V() {
        return this.f90360a.getCount() == 0;
    }

    public final boolean W() {
        return this.f90369j;
    }

    public final Thread X() {
        return this.f90364e;
    }

    public final int Z() {
        return this.f90361b.size();
    }

    public final U a() {
        long j10 = this.f90363d;
        if (j10 == 0) {
            throw T("Not completed");
        } else if (j10 <= 1) {
            return this;
        } else {
            throw T("Multiple completions: " + j10);
        }
    }

    public final List<T> a0() {
        return this.f90361b;
    }

    public final U b() {
        return t().n().l().o();
    }

    public final U b0(CharSequence charSequence) {
        this.f90368i = charSequence;
        return this;
    }

    public final U c(Class<? extends Throwable> cls) {
        return e(Functions.l(cls));
    }

    public final U d(Throwable th2) {
        return e(Functions.i(th2));
    }

    public final U e(r<Throwable> rVar) {
        boolean z10;
        int size = this.f90362c.size();
        if (size != 0) {
            Iterator<Throwable> it2 = this.f90362c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                try {
                    if (rVar.test(it2.next())) {
                        z10 = true;
                        break;
                    }
                } catch (Exception e10) {
                    throw ExceptionHelper.f(e10);
                }
            }
            if (!z10) {
                throw T("Error not present");
            } else if (size == 1) {
                return this;
            } else {
                throw T("Error present but other errors as well");
            }
        } else {
            throw T("No errors");
        }
    }

    public final U f(String str) {
        int size = this.f90362c.size();
        if (size == 0) {
            throw T("No errors");
        } else if (size == 1) {
            String message = this.f90362c.get(0).getMessage();
            if (io.reactivex.internal.functions.a.c(str, message)) {
                return this;
            }
            throw T("Error message differs; exptected: " + str + " but was: " + message);
        } else {
            throw T("Multiple errors");
        }
    }

    public final U g(Class<? extends Throwable> cls, T... tArr) {
        return t().F(tArr).c(cls).o();
    }

    public final U h(r<Throwable> rVar, T... tArr) {
        return t().F(tArr).e(rVar).o();
    }

    public final U i(Class<? extends Throwable> cls, String str, T... tArr) {
        return t().F(tArr).c(cls).f(str).o();
    }

    public final U j(T t10) {
        int size = this.f90361b.size();
        int i10 = 0;
        while (i10 < size) {
            if (!io.reactivex.internal.functions.a.c(this.f90361b.get(i10), t10)) {
                i10++;
            } else {
                throw T("Value at position " + i10 + " is equal to " + Y(t10) + "; Expected them to be different");
            }
        }
        return this;
    }

    public final U k(r<? super T> rVar) {
        int size = this.f90361b.size();
        int i10 = 0;
        while (i10 < size) {
            try {
                if (!rVar.test(this.f90361b.get(i10))) {
                    i10++;
                } else {
                    throw T("Value at position " + i10 + " matches predicate " + rVar.toString() + ", which was not expected.");
                }
            } catch (Exception e10) {
                throw ExceptionHelper.f(e10);
            }
        }
        return this;
    }

    public final U l() {
        if (this.f90362c.size() == 0) {
            return this;
        }
        throw T("Error(s) present: " + this.f90362c);
    }

    public final U m() {
        if (!this.f90369j) {
            return this;
        }
        throw T("Timeout?!");
    }

    public final U n() {
        return A(0);
    }

    public final U o() {
        long j10 = this.f90363d;
        int i10 = (j10 > 1 ? 1 : (j10 == 1 ? 0 : -1));
        if (i10 == 0) {
            throw T("Completed!");
        } else if (i10 <= 0) {
            return this;
        } else {
            throw T("Multiple completions: " + j10);
        }
    }

    public abstract U q();

    public final U r() {
        if (this.f90360a.getCount() != 0) {
            return this;
        }
        throw T("Subscriber terminated!");
    }

    public final U s(T... tArr) {
        return t().F(tArr).l().a();
    }

    public abstract U t();

    public final U u() {
        if (this.f90360a.getCount() == 0) {
            long j10 = this.f90363d;
            if (j10 <= 1) {
                int size = this.f90362c.size();
                if (size > 1) {
                    throw T("Terminated with multiple errors: " + size);
                } else if (j10 == 0 || size == 0) {
                    return this;
                } else {
                    throw T("Terminated with multiple completions and errors: " + j10);
                }
            } else {
                throw T("Terminated with multiple completions: " + j10);
            }
        } else {
            throw T("Subscriber still running!");
        }
    }

    public final U v() {
        if (this.f90369j) {
            return this;
        }
        throw T("No timeout?!");
    }

    public final U w(T t10) {
        if (this.f90361b.size() == 1) {
            T t11 = this.f90361b.get(0);
            if (io.reactivex.internal.functions.a.c(t10, t11)) {
                return this;
            }
            throw T("expected: " + Y(t10) + " but was: " + Y(t11));
        }
        throw T("expected: " + Y(t10) + " but was: " + this.f90361b);
    }

    public final U x(r<T> rVar) {
        z(0, rVar);
        if (this.f90361b.size() <= 1) {
            return this;
        }
        throw T("Value present but other values as well");
    }

    public final U y(int i10, T t10) {
        int size = this.f90361b.size();
        if (size == 0) {
            throw T("No values");
        } else if (i10 < size) {
            T t11 = this.f90361b.get(i10);
            if (io.reactivex.internal.functions.a.c(t10, t11)) {
                return this;
            }
            throw T("expected: " + Y(t10) + " but was: " + Y(t11));
        } else {
            throw T("Invalid index: " + i10);
        }
    }

    public final U z(int i10, r<T> rVar) {
        if (this.f90361b.size() == 0) {
            throw T("No values");
        } else if (i10 < this.f90361b.size()) {
            try {
                if (rVar.test(this.f90361b.get(i10))) {
                    return this;
                }
                throw T("Value not present");
            } catch (Exception e10) {
                throw ExceptionHelper.f(e10);
            }
        } else {
            throw T("Invalid index: " + i10);
        }
    }
}
