package y0;

import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\r\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000b0\n\"\u0006\u0012\u0002\b\u00030\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR \u0010\r\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\u0010"}, d2 = {"Ly0/b;", "Landroidx/lifecycle/w0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "Ly0/a;", "extras", "b", "(Ljava/lang/Class;Ly0/a;)Landroidx/lifecycle/u0;", "", "Ly0/g;", "[Ly0/g;", "initializers", "<init>", "([Ly0/g;)V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
public final class b implements w0.b {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final g<?>[] f16457b;

    public b(@NotNull g<?>... gVarArr) {
        f0.p(gVarArr, "initializers");
        this.f16457b = gVarArr;
    }

    @NotNull
    public <T extends u0> T b(@NotNull Class<T> cls, @NotNull a aVar) {
        f0.p(cls, "modelClass");
        f0.p(aVar, "extras");
        T t10 = null;
        for (g<?> gVar : this.f16457b) {
            if (f0.g(gVar.a(), cls)) {
                T invoke = gVar.b().invoke(aVar);
                t10 = invoke instanceof u0 ? (u0) invoke : null;
            }
        }
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException("No initializer set for given class " + cls.getName());
    }
}
