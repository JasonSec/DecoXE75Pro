package androidx.navigation;

import androidx.navigation.o;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005R\u001c\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR*\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u0018\u001a\u0004\u0018\u00010\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u00018\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\b\u0010\u0015\"\u0004\b\u0016\u0010\u0017R,\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00078F@FX\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Landroidx/navigation/p;", "", "Landroidx/navigation/o;", "a", "Landroidx/navigation/o$a;", "Landroidx/navigation/o$a;", "builder", "Landroidx/navigation/j0;", "b", "Landroidx/navigation/j0;", "_type", "", "value", "c", "Z", "()Z", "f", "(Z)V", "nullable", "d", "Ljava/lang/Object;", "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "defaultValue", "()Landroidx/navigation/j0;", "g", "(Landroidx/navigation/j0;)V", "type", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
@NavDestinationDsl
public final class p {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final o.a f12718a = new o.a();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private j0<?> f12719b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f12720c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Object f12721d;

    @NotNull
    public final o a() {
        return this.f12718a.a();
    }

    @Nullable
    public final Object b() {
        return this.f12721d;
    }

    public final boolean c() {
        return this.f12720c;
    }

    @NotNull
    public final j0<?> d() {
        j0<?> j0Var = this.f12719b;
        if (j0Var != null) {
            return j0Var;
        }
        throw new IllegalStateException("NavType has not been set on this builder.");
    }

    public final void e(@Nullable Object obj) {
        this.f12721d = obj;
        this.f12718a.b(obj);
    }

    public final void f(boolean z10) {
        this.f12720c = z10;
        this.f12718a.c(z10);
    }

    public final void g(@NotNull j0<?> j0Var) {
        f0.p(j0Var, "value");
        this.f12719b = j0Var;
        this.f12718a.d(j0Var);
    }
}
