package com.tplink.tpm5.component.more.vpn.view.server.config;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lt1/c;", "T", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "a", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;"}, k = 3, mv = {1, 7, 1})
final class VPNBaseFragment$viewModel$2 extends Lambda implements a<VPNServerViewModel> {
    final /* synthetic */ VPNBaseFragment<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNBaseFragment$viewModel$2(VPNBaseFragment<T> vPNBaseFragment) {
        super(0);
        this.this$0 = vPNBaseFragment;
    }

    @NotNull
    /* renamed from: a */
    public final VPNServerViewModel invoke() {
        FragmentActivity requireActivity = this.this$0.requireActivity();
        f0.o(requireActivity, "requireActivity()");
        return (VPNServerViewModel) new w0((a1) requireActivity, (w0.b) new i(this.this$0.requireActivity())).a(VPNServerViewModel.class);
    }
}
