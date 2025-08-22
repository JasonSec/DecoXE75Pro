package y0;

import androidx.lifecycle.u0;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B.\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0000X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R+\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\b\u000b8\u0000X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0012"}, d2 = {"Ly0/g;", "Landroidx/lifecycle/u0;", "T", "", "Ljava/lang/Class;", "a", "Ljava/lang/Class;", "()Ljava/lang/Class;", "clazz", "Lkotlin/Function1;", "Ly0/a;", "Lkotlin/ExtensionFunctionType;", "b", "Lgm/l;", "()Lgm/l;", "initializer", "<init>", "(Ljava/lang/Class;Lgm/l;)V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
public final class g<T extends u0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f16459a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l<a, T> f16460b;

    public g(@NotNull Class<T> cls, @NotNull l<? super a, ? extends T> lVar) {
        f0.p(cls, "clazz");
        f0.p(lVar, "initializer");
        this.f16459a = cls;
        this.f16460b = lVar;
    }

    @NotNull
    public final Class<T> a() {
        return this.f16459a;
    }

    @NotNull
    public final l<a, T> b() {
        return this.f16460b;
    }
}
