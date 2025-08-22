package org.koin.android.viewmodel;

import androidx.lifecycle.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.Scope;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/lifecycle/u0;", "T", "Lorg/koin/core/scope/Scope;", "Lorg/koin/android/viewmodel/c;", "parameters", "getViewModel", "(Lorg/koin/core/scope/Scope;Lorg/koin/android/viewmodel/c;)Landroid/arch/lifecycle/ViewModel;", "koin-android-viewmodel_release"}, k = 2, mv = {1, 4, 0})
public final class e {
    @NotNull
    public static final <T extends u0> T a(@NotNull Scope scope, @NotNull c<T> cVar) {
        f0.q(scope, "$this$getViewModel");
        f0.q(cVar, "parameters");
        return ViewModelResolutionKt.b(ViewModelResolutionKt.a(scope, ViewModelResolutionKt.d(cVar.c(), cVar), cVar), cVar);
    }
}
