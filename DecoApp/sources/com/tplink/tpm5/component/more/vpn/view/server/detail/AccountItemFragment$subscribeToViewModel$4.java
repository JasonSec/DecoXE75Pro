package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.app.Dialog;
import android.content.Context;
import com.tplink.design.dialog.b;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class AccountItemFragment$subscribeToViewModel$4 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ AccountItemFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountItemFragment$subscribeToViewModel$4(AccountItemFragment accountItemFragment) {
        super(1);
        this.this$0 = accountItemFragment;
    }

    public final void a(@Nullable Boolean bool) {
        String str;
        if (bool == null) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
            return;
        }
        Boolean bool2 = Boolean.TRUE;
        int i10 = 0;
        if (!f0.g(bool, bool2)) {
            b.f46261a.d();
            Dialog dialog = this.this$0.getDialog();
            String string = this.this$0.getString(R.string.common_save_failed);
            TPTopBar O3 = this.this$0.W0();
            if (O3 != null) {
                i10 = O3.getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        } else if (f0.g(this.this$0.a1(), bool2)) {
            this.this$0.i4();
        } else {
            VPNServerViewModel N3 = this.this$0.g4();
            AccountBean M3 = this.this$0.f69964v2;
            if (M3 == null || (str = M3.getId()) == null) {
                str = "";
            }
            N3.a1(str, false, true);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
