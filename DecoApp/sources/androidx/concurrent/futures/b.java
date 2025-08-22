package androidx.concurrent.futures;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import e3.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class b<V> extends AbstractResolvableFuture<V> {
    private b() {
    }

    public static <V> b<V> a() {
        return new b<>();
    }

    public boolean set(@Nullable V v10) {
        return super.set(v10);
    }

    public boolean setException(Throwable th2) {
        return super.setException(th2);
    }

    public boolean setFuture(a<? extends V> aVar) {
        return super.setFuture(aVar);
    }
}
