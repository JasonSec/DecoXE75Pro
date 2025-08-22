package qp;

import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.KoinApplication;
import org.koin.core.error.KoinAppAlreadyStartedException;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0007J\b\u0010\b\u001a\u00020\u0006H\u0007R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lqp/a;", "", "Lorg/koin/core/KoinApplication;", "a", "c", "koinApplication", "Lkotlin/d1;", "e", "f", "Lorg/koin/core/KoinApplication;", "b", "()Lorg/koin/core/KoinApplication;", "d", "(Lorg/koin/core/KoinApplication;)V", "app", "<init>", "()V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private static KoinApplication f103663a;

    /* renamed from: b  reason: collision with root package name */
    public static final a f103664b = new a();

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final KoinApplication a() {
        KoinApplication koinApplication = f103663a;
        if (koinApplication != null) {
            return koinApplication;
        }
        throw new IllegalStateException("KoinApplication has not been started".toString());
    }

    @JvmStatic
    @Nullable
    public static final KoinApplication c() {
        return f103663a;
    }

    @JvmStatic
    public static final void e(@NotNull KoinApplication koinApplication) {
        f0.q(koinApplication, "koinApplication");
        if (f103663a == null) {
            f103663a = koinApplication;
            return;
        }
        throw new KoinAppAlreadyStartedException("A Koin Application has already been started");
    }

    @JvmStatic
    public static final void f() {
        synchronized (f103664b) {
            KoinApplication koinApplication = f103663a;
            if (koinApplication != null) {
                koinApplication.d();
            }
            f103663a = null;
            d1 d1Var = d1.f92397a;
        }
    }

    @Nullable
    public final KoinApplication b() {
        return f103663a;
    }

    public final void d(@Nullable KoinApplication koinApplication) {
        f103663a = koinApplication;
    }
}
