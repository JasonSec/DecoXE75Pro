package com.tplink.apps.feature.parentalcontrols.scaffold.view;

import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.z0;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/z0;", "invoke", "()Landroidx/lifecycle/z0;", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$6", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class ParentControlContainerFragment$special$$inlined$viewModels$default$3 extends Lambda implements a<z0> {
    final /* synthetic */ p $owner$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ParentControlContainerFragment$special$$inlined$viewModels$default$3(p pVar) {
        super(0);
        this.$owner$delegate = pVar;
    }

    @NotNull
    public final z0 invoke() {
        z0 viewModelStore = FragmentViewModelLazyKt.p(this.$owner$delegate).getViewModelStore();
        f0.o(viewModelStore, "owner.viewModelStore");
        return viewModelStore;
    }
}
