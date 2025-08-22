package org.koin.android.viewmodel;

import androidx.lifecycle.w0;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/u0;", "T", "invoke", "()Landroid/arch/lifecycle/ViewModel;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ViewModelResolutionKt$getInstance$1 extends Lambda implements a<T> {
    final /* synthetic */ Class $javaClass;
    final /* synthetic */ c $parameters;
    final /* synthetic */ w0 $this_getInstance;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ViewModelResolutionKt$getInstance$1(w0 w0Var, c cVar, Class cls) {
        super(0);
        this.$this_getInstance = w0Var;
        this.$parameters = cVar;
        this.$javaClass = cls;
    }

    @NotNull
    public final T invoke() {
        return this.$parameters.e() != null ? this.$this_getInstance.b(this.$parameters.e().toString(), this.$javaClass) : this.$this_getInstance.a(this.$javaClass);
    }
}
