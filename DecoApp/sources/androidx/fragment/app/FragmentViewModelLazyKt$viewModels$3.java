package androidx.fragment.app;

import androidx.lifecycle.a1;
import androidx.lifecycle.q;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import y0.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Ly0/a;", "invoke", "()Ly0/a;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class FragmentViewModelLazyKt$viewModels$3 extends Lambda implements a<y0.a> {
    final /* synthetic */ p<a1> $owner$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentViewModelLazyKt$viewModels$3(p<? extends a1> pVar) {
        super(0);
        this.$owner$delegate = pVar;
    }

    @NotNull
    public final y0.a invoke() {
        a1 a10 = FragmentViewModelLazyKt.o(this.$owner$delegate);
        y0.a aVar = null;
        q qVar = a10 instanceof q ? (q) a10 : null;
        if (qVar != null) {
            aVar = qVar.getDefaultViewModelCreationExtras();
        }
        return aVar == null ? a.C0189a.f16456b : aVar;
    }
}
