package com.tplink.apps.feature.parentalcontrols.scaffold.view;

import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.a1;
import androidx.lifecycle.q;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import y0.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Ly0/a;", "invoke", "()Ly0/a;", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$7", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class ParentControlContainerFragment$special$$inlined$viewModels$default$4 extends Lambda implements a<y0.a> {
    final /* synthetic */ a $extrasProducer;
    final /* synthetic */ p $owner$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ParentControlContainerFragment$special$$inlined$viewModels$default$4(a aVar, p pVar) {
        super(0);
        this.$extrasProducer = aVar;
        this.$owner$delegate = pVar;
    }

    @NotNull
    public final y0.a invoke() {
        y0.a aVar;
        a aVar2 = this.$extrasProducer;
        if (aVar2 != null && (aVar = (y0.a) aVar2.invoke()) != null) {
            return aVar;
        }
        a1 b10 = FragmentViewModelLazyKt.p(this.$owner$delegate);
        q qVar = b10 instanceof q ? (q) b10 : null;
        y0.a defaultViewModelCreationExtras = qVar != null ? qVar.getDefaultViewModelCreationExtras() : null;
        return defaultViewModelCreationExtras == null ? a.C0189a.f16456b : defaultViewModelCreationExtras;
    }
}
