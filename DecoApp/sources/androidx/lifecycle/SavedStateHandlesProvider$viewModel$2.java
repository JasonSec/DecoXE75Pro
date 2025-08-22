package androidx.lifecycle;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/n0;", "a", "()Landroidx/lifecycle/n0;"}, k = 3, mv = {1, 6, 0})
final class SavedStateHandlesProvider$viewModel$2 extends Lambda implements a<n0> {
    final /* synthetic */ a1 $viewModelStoreOwner;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SavedStateHandlesProvider$viewModel$2(a1 a1Var) {
        super(0);
        this.$viewModelStoreOwner = a1Var;
    }

    @NotNull
    /* renamed from: a */
    public final n0 invoke() {
        return SavedStateHandleSupport.e(this.$viewModelStoreOwner);
    }
}
