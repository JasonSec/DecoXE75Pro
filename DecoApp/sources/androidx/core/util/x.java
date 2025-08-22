package androidx.core.util;

import android.annotation.SuppressLint;
import java.util.Objects;

@SuppressLint({"UnknownNullness"})
public interface x<T> {
    /* access modifiers changed from: private */
    /* synthetic */ boolean c(Object obj) {
        return !test(obj);
    }

    /* access modifiers changed from: private */
    /* synthetic */ boolean e(x xVar, Object obj) {
        return test(obj) || xVar.test(obj);
    }

    @SuppressLint({"MissingNullability"})
    static <T> x<T> isEqual(@SuppressLint({"MissingNullability"}) Object obj) {
        return obj == null ? new t() : new u(obj);
    }

    /* access modifiers changed from: private */
    /* synthetic */ boolean j(x xVar, Object obj) {
        return test(obj) && xVar.test(obj);
    }

    @SuppressLint({"MissingNullability"})
    static <T> x<T> k(@SuppressLint({"MissingNullability"}) x<? super T> xVar) {
        Objects.requireNonNull(xVar);
        return xVar.negate();
    }

    @SuppressLint({"MissingNullability"})
    x<T> b(@SuppressLint({"MissingNullability"}) x<? super T> xVar) {
        Objects.requireNonNull(xVar);
        return new v(this, xVar);
    }

    @SuppressLint({"MissingNullability"})
    x<T> f(@SuppressLint({"MissingNullability"}) x<? super T> xVar) {
        Objects.requireNonNull(xVar);
        return new s(this, xVar);
    }

    @SuppressLint({"MissingNullability"})
    x<T> negate() {
        return new w(this);
    }

    boolean test(T t10);
}
