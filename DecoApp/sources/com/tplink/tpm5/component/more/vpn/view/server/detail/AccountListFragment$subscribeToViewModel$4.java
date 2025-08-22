package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.tplink.design.dialog.b;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;)V"}, k = 3, mv = {1, 7, 1})
final class AccountListFragment$subscribeToViewModel$4 extends Lambda implements l<WireGuardAccountConfigResult, d1> {
    final /* synthetic */ AccountListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountListFragment$subscribeToViewModel$4(AccountListFragment accountListFragment) {
        super(1);
        this.this$0 = accountListFragment;
    }

    public final void a(@Nullable WireGuardAccountConfigResult wireGuardAccountConfigResult) {
        if (wireGuardAccountConfigResult == null) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
        } else if (f0.g(wireGuardAccountConfigResult.getConfig(), "")) {
            b.f46261a.d();
            Dialog dialog = this.this$0.getDialog();
            String string = this.this$0.getString(R.string.common_failed);
            TPTopBar K3 = this.this$0.W0();
            nk.b.B(dialog, string, K3 != null ? K3.getMeasuredHeight() : 0);
        } else {
            b.f46261a.d();
            WireGuardAccountConfigFragment a10 = WireGuardAccountConfigFragment.f69998v2.a(wireGuardAccountConfigResult.getConfig());
            FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            a10.show(childFragmentManager, WireGuardAccountConfigFragment.class.getName());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((WireGuardAccountConfigResult) obj);
        return d1.f92397a;
    }
}
