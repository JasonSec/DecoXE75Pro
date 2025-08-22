package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.app.Dialog;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import nk.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class AccountListFragment$subscribeToViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ AccountListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountListFragment$subscribeToViewModel$2(AccountListFragment accountListFragment) {
        super(1);
        this.this$0 = accountListFragment;
    }

    public final void a(Boolean bool) {
        List list;
        if (f0.g(bool, Boolean.FALSE)) {
            Dialog dialog = this.this$0.getDialog();
            String string = this.this$0.getString(R.string.common_save_failed);
            TPTopBar K3 = this.this$0.W0();
            b.B(dialog, string, K3 != null ? K3.getMeasuredHeight() : 0);
            VPNServerInfoBean f10 = this.this$0.T3().Y0().f();
            AccountListFragment accountListFragment = this.this$0;
            if (f10 == null || (list = f10.getServerList()) == null) {
                list = new ArrayList();
            }
            accountListFragment.v4(list);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
