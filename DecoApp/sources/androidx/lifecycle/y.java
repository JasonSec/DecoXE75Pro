package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/x;", "Landroidx/lifecycle/LifecycleCoroutineScope;", "a", "(Landroidx/lifecycle/x;)Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycleScope", "lifecycle-runtime-ktx_release"}, k = 2, mv = {1, 6, 0})
public final class y {
    @NotNull
    public static final LifecycleCoroutineScope a(@NotNull x xVar) {
        f0.p(xVar, "<this>");
        Lifecycle lifecycle = xVar.getLifecycle();
        f0.o(lifecycle, "lifecycle");
        return v.a(lifecycle);
    }
}
