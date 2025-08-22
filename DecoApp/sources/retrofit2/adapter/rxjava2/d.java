package retrofit2.adapter.rxjava2;

import javax.annotation.Nullable;
import retrofit2.s;

public final class d<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final s<T> f103688a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f103689b;

    private d(@Nullable s<T> sVar, @Nullable Throwable th2) {
        this.f103688a = sVar;
        this.f103689b = th2;
    }

    public static <T> d<T> b(Throwable th2) {
        if (th2 != null) {
            return new d<>((s) null, th2);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> d<T> e(s<T> sVar) {
        if (sVar != null) {
            return new d<>(sVar, (Throwable) null);
        }
        throw new NullPointerException("response == null");
    }

    @Nullable
    public Throwable a() {
        return this.f103689b;
    }

    public boolean c() {
        return this.f103689b != null;
    }

    @Nullable
    public s<T> d() {
        return this.f103688a;
    }
}
