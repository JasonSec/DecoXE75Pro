package com.tplink.tpm5.component.more.vpn.view.server.detail;

import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "defaultAccount", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;)V"}, k = 3, mv = {1, 7, 1})
final class AccountItemFragment$subscribeToViewModel$3 extends Lambda implements l<AccountBean, d1> {
    final /* synthetic */ AccountItemFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountItemFragment$subscribeToViewModel$3(AccountItemFragment accountItemFragment) {
        super(1);
        this.this$0 = accountItemFragment;
    }

    public final void a(@Nullable AccountBean accountBean) {
        if (!this.this$0.f69966x2) {
            AccountBean M3 = this.this$0.f69964v2;
            String id2 = M3 != null ? M3.getId() : null;
            if ((id2 == null || id2.length() == 0) && accountBean != null) {
                AccountItemFragment.Q3(this.this$0).f85112e.setText(accountBean.getClientAddress());
                AccountItemFragment.Q3(this.this$0).f85114g.setText(accountBean.getAllowedServerIPs());
                this.this$0.w4();
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((AccountBean) obj);
        return d1.f92397a;
    }
}
