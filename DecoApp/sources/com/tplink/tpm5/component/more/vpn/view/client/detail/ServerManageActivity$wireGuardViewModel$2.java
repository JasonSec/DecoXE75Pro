package com.tplink.tpm5.component.more.vpn.view.client.detail;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.vpn.viewmodel.WireGuardVPNClientViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;", "a", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;"}, k = 3, mv = {1, 7, 1})
final class ServerManageActivity$wireGuardViewModel$2 extends Lambda implements a<WireGuardVPNClientViewModel> {
    final /* synthetic */ ServerManageActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ServerManageActivity$wireGuardViewModel$2(ServerManageActivity serverManageActivity) {
        super(0);
        this.this$0 = serverManageActivity;
    }

    @NotNull
    /* renamed from: a */
    public final WireGuardVPNClientViewModel invoke() {
        return (WireGuardVPNClientViewModel) new w0((a1) this.this$0, (w0.b) new i((FragmentActivity) this.this$0)).a(WireGuardVPNClientViewModel.class);
    }
}
