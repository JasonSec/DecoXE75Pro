package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002XT¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0006¨\u0006\b"}, d2 = {"", "a", "Ljava/lang/String;", "JOB_KEY", "Landroidx/lifecycle/u0;", "Lkotlinx/coroutines/CoroutineScope;", "(Landroidx/lifecycle/u0;)Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "lifecycle-viewmodel-ktx_release"}, k = 2, mv = {1, 6, 0})
public final class v0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final String f12052a = "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY";

    @NotNull
    public static final CoroutineScope a(@NotNull u0 u0Var) {
        f0.p(u0Var, "<this>");
        CoroutineScope coroutineScope = (CoroutineScope) u0Var.getTag(f12052a);
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Object tagIfAbsent = u0Var.setTagIfAbsent(f12052a, new f(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate())));
        f0.o(tagIfAbsent, "setTagIfAbsent(\n        …Main.immediate)\n        )");
        return (CoroutineScope) tagIfAbsent;
    }
}
