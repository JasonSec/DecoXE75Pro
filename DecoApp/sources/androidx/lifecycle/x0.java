package androidx.lifecycle;

import androidx.annotation.MainThread;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import y0.a;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u001a \u0010\u0007\u001a\u00028\u0000\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0004*\u00020\u0006H\b¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/a1;", "owner", "Ly0/a;", "a", "Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/w0;", "b", "(Landroidx/lifecycle/w0;)Landroidx/lifecycle/u0;", "lifecycle-viewmodel_release"}, k = 2, mv = {1, 6, 0})
@JvmName(name = "ViewModelProviderGetKt")
public final class x0 {
    @NotNull
    public static final a a(@NotNull a1 a1Var) {
        f0.p(a1Var, "owner");
        if (!(a1Var instanceof q)) {
            return a.C0189a.f16456b;
        }
        a defaultViewModelCreationExtras = ((q) a1Var).getDefaultViewModelCreationExtras();
        f0.o(defaultViewModelCreationExtras, "{\n        owner.defaultV…ModelCreationExtras\n    }");
        return defaultViewModelCreationExtras;
    }

    @MainThread
    public static final /* synthetic */ <VM extends u0> VM b(w0 w0Var) {
        f0.p(w0Var, "<this>");
        f0.y(4, "VM");
        return w0Var.a(u0.class);
    }
}
