package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.tpm5.R;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class NordVpnLoginFragment$subscribeToViewModel$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ NordVpnLoginFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NordVpnLoginFragment$subscribeToViewModel$1(NordVpnLoginFragment nordVpnLoginFragment) {
        super(1);
        this.this$0 = nordVpnLoginFragment;
    }

    public final void a(@Nullable Integer num) {
        TPInnerErrorTextField tPInnerErrorTextField;
        int i10;
        NordVpnLoginFragment nordVpnLoginFragment;
        this.this$0.W3(num != null);
        NordVpnLoginFragment.n4(this.this$0).f86961h.setInProgress(num == null);
        if (num == null) {
            NordVpnLoginFragment.n4(this.this$0).f86961h.setInProgress(true);
        } else if (num.intValue() == 0) {
            this.this$0.O3();
        } else {
            if (num.intValue() == 401) {
                tPInnerErrorTextField = NordVpnLoginFragment.n4(this.this$0).f86960g;
                nordVpnLoginFragment = this.this$0;
                i10 = R.string.vpn_client_invalid_token;
            } else {
                tPInnerErrorTextField = NordVpnLoginFragment.n4(this.this$0).f86960g;
                nordVpnLoginFragment = this.this$0;
                i10 = R.string.login_failed_to_login;
            }
            tPInnerErrorTextField.setError((CharSequence) nordVpnLoginFragment.getString(i10));
            NordVpnLoginFragment.n4(this.this$0).f86961h.setEnabled(false);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
