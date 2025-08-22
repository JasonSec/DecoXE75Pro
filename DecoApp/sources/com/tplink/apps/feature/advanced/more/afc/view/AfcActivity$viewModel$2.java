package com.tplink.apps.feature.advanced.more.afc.view;

import androidx.lifecycle.w0;
import com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/viewmodel/AfcViewModel;", "a", "()Lcom/tplink/apps/feature/advanced/more/afc/viewmodel/AfcViewModel;"}, k = 3, mv = {1, 7, 1})
final class AfcActivity$viewModel$2 extends Lambda implements a<AfcViewModel> {
    final /* synthetic */ AfcActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AfcActivity$viewModel$2(AfcActivity afcActivity) {
        super(0);
        this.this$0 = afcActivity;
    }

    @NotNull
    /* renamed from: a */
    public final AfcViewModel invoke() {
        return (AfcViewModel) new w0(this.this$0).a(AfcViewModel.class);
    }
}
