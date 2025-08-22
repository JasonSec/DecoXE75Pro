package com.tplink.tpm5.component.more.vpn.view.client.detail;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "a", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;"}, k = 3, mv = {1, 7, 1})
final class AccessPermissionActivity$mViewModel$2 extends Lambda implements a<VPNClientViewModel> {
    final /* synthetic */ AccessPermissionActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccessPermissionActivity$mViewModel$2(AccessPermissionActivity accessPermissionActivity) {
        super(0);
        this.this$0 = accessPermissionActivity;
    }

    @NotNull
    /* renamed from: a */
    public final VPNClientViewModel invoke() {
        return (VPNClientViewModel) new w0((a1) this.this$0, (w0.b) new i((FragmentActivity) this.this$0)).a(VPNClientViewModel.class);
    }
}
