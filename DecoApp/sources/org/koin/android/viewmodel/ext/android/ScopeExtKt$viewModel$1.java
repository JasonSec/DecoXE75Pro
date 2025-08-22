package org.koin.android.viewmodel.ext.android;

import androidx.lifecycle.x;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.Scope;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/u0;", "T", "invoke", "()Landroid/arch/lifecycle/ViewModel;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ScopeExtKt$viewModel$1 extends Lambda implements a<T> {
    final /* synthetic */ d $clazz;
    final /* synthetic */ x $owner;
    final /* synthetic */ a $parameters;
    final /* synthetic */ up.a $qualifier;
    final /* synthetic */ Scope $this_viewModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ScopeExtKt$viewModel$1(Scope scope, x xVar, d dVar, up.a aVar, a aVar2) {
        super(0);
        this.$this_viewModel = scope;
        this.$owner = xVar;
        this.$clazz = dVar;
        this.$qualifier = aVar;
        this.$parameters = aVar2;
    }

    @NotNull
    public final T invoke() {
        return ScopeExtKt.a(this.$this_viewModel, this.$owner, this.$clazz, this.$qualifier, this.$parameters);
    }
}
