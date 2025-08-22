package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.tplink.design.dialog.b;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import ok.a;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;)V"}, k = 3, mv = {1, 7, 1})
final class AccountItemFragment$subscribeToViewModel$5 extends Lambda implements l<WireGuardAccountConfigResult, d1> {
    final /* synthetic */ AccountItemFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountItemFragment$subscribeToViewModel$5(AccountItemFragment accountItemFragment) {
        super(1);
        this.this$0 = accountItemFragment;
    }

    public final void a(@Nullable WireGuardAccountConfigResult wireGuardAccountConfigResult) {
        int i10 = 0;
        if (wireGuardAccountConfigResult == null) {
            b.f46261a.d();
            AccountBean M3 = this.this$0.f69964v2;
            if ((M3 != null ? M3.getId() : null) != null && !f0.g(this.this$0.a1(), Boolean.TRUE)) {
                this.this$0.A4(true);
                TPTopBar O3 = this.this$0.W0();
                if (O3 != null) {
                    O3.setEndOptionLoadingIndicatorVisible(false);
                }
                Dialog dialog = this.this$0.getDialog();
                String string = this.this$0.getString(R.string.common_failed);
                TPTopBar O32 = this.this$0.W0();
                if (O32 != null) {
                    i10 = O32.getMeasuredHeight();
                }
                nk.b.B(dialog, string, i10);
                return;
            }
        } else if (f0.g(wireGuardAccountConfigResult.getConfig(), a.f87262g)) {
            return;
        } else {
            if (f0.g(wireGuardAccountConfigResult.getConfig(), a.f87261f)) {
                b.a aVar = b.f46261a;
                Context requireContext = this.this$0.requireContext();
                f0.o(requireContext, "requireContext()");
                b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
                return;
            }
            b.f46261a.d();
            WireGuardAccountConfigFragment a10 = WireGuardAccountConfigFragment.f69998v2.a(wireGuardAccountConfigResult.getConfig());
            FragmentManager parentFragmentManager = this.this$0.getParentFragmentManager();
            f0.o(parentFragmentManager, "parentFragmentManager");
            a10.show(parentFragmentManager, WireGuardAccountConfigFragment.class.getName());
            if (this.this$0.f69964v2 != null && !f0.g(this.this$0.a1(), Boolean.TRUE)) {
                this.this$0.h2(Boolean.FALSE);
                this.this$0.A4(true);
                TPTopBar O33 = this.this$0.W0();
                if (O33 != null) {
                    O33.setEndOptionLoadingIndicatorVisible(false);
                    return;
                }
                return;
            }
        }
        this.this$0.dismiss();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((WireGuardAccountConfigResult) obj);
        return d1.f92397a;
    }
}
