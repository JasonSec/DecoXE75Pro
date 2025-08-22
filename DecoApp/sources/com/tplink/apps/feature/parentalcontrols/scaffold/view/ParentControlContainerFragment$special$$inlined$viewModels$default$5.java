package com.tplink.apps.feature.parentalcontrols.scaffold.view;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.a1;
import androidx.lifecycle.q;
import androidx.lifecycle.w0;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/w0$b;", "invoke", "()Landroidx/lifecycle/w0$b;", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$8", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class ParentControlContainerFragment$special$$inlined$viewModels$default$5 extends Lambda implements a<w0.b> {
    final /* synthetic */ p $owner$delegate;
    final /* synthetic */ Fragment $this_viewModels;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ParentControlContainerFragment$special$$inlined$viewModels$default$5(Fragment fragment, p pVar) {
        super(0);
        this.$this_viewModels = fragment;
        this.$owner$delegate = pVar;
    }

    @NotNull
    public final w0.b invoke() {
        w0.b bVar;
        a1 b10 = FragmentViewModelLazyKt.p(this.$owner$delegate);
        q qVar = b10 instanceof q ? (q) b10 : null;
        if (qVar == null || (bVar = qVar.getDefaultViewModelProviderFactory()) == null) {
            bVar = this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
        f0.o(bVar, "(owner as? HasDefaultVie…tViewModelProviderFactory");
        return bVar;
    }
}
