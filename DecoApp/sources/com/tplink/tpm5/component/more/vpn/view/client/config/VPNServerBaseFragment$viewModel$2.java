package com.tplink.tpm5.component.more.vpn.view.client.config;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "a", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;"}, k = 3, mv = {1, 7, 1})
final class VPNServerBaseFragment$viewModel$2 extends Lambda implements a<VPNClientViewModel> {
    final /* synthetic */ VPNServerBaseFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNServerBaseFragment$viewModel$2(VPNServerBaseFragment vPNServerBaseFragment) {
        super(0);
        this.this$0 = vPNServerBaseFragment;
    }

    @NotNull
    /* renamed from: a */
    public final VPNClientViewModel invoke() {
        FragmentActivity requireActivity = this.this$0.requireActivity();
        f0.o(requireActivity, "requireActivity()");
        return (VPNClientViewModel) new w0((a1) requireActivity, (w0.b) new i(this.this$0.requireActivity())).a(VPNClientViewModel.class);
    }
}
