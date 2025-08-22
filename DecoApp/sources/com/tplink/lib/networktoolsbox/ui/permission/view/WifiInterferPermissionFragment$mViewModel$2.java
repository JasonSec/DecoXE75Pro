package com.tplink.lib.networktoolsbox.ui.permission.view;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import com.tplink.lib.networktoolsbox.ui.permission.viewModel.PermissionViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/permission/viewModel/PermissionViewModel;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/permission/viewModel/PermissionViewModel;"}, k = 3, mv = {1, 7, 1})
final class WifiInterferPermissionFragment$mViewModel$2 extends Lambda implements a<PermissionViewModel> {
    final /* synthetic */ WifiInterferPermissionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferPermissionFragment$mViewModel$2(WifiInterferPermissionFragment wifiInterferPermissionFragment) {
        super(0);
        this.this$0 = wifiInterferPermissionFragment;
    }

    @NotNull
    /* renamed from: a */
    public final PermissionViewModel invoke() {
        FragmentActivity requireActivity = this.this$0.requireActivity();
        f0.o(requireActivity, "requireActivity()");
        return (PermissionViewModel) new w0(requireActivity).a(PermissionViewModel.class);
    }
}
