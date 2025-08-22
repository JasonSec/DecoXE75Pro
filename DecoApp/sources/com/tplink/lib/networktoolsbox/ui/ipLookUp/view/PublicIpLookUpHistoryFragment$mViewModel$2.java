package com.tplink.lib.networktoolsbox.ui.ipLookUp.view;

import androidx.lifecycle.w0;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel.PublicIpLookUpHistoryViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/viewModel/PublicIpLookUpHistoryViewModel;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/viewModel/PublicIpLookUpHistoryViewModel;"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpHistoryFragment$mViewModel$2 extends Lambda implements a<PublicIpLookUpHistoryViewModel> {
    final /* synthetic */ PublicIpLookUpHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpHistoryFragment$mViewModel$2(PublicIpLookUpHistoryFragment publicIpLookUpHistoryFragment) {
        super(0);
        this.this$0 = publicIpLookUpHistoryFragment;
    }

    @NotNull
    /* renamed from: a */
    public final PublicIpLookUpHistoryViewModel invoke() {
        return (PublicIpLookUpHistoryViewModel) new w0(this.this$0).a(PublicIpLookUpHistoryViewModel.class);
    }
}
