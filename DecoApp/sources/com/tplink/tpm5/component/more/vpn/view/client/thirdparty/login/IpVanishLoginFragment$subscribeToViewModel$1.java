package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import com.tplink.tpm5.R;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class IpVanishLoginFragment$subscribeToViewModel$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ IpVanishLoginFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpVanishLoginFragment$subscribeToViewModel$1(IpVanishLoginFragment ipVanishLoginFragment) {
        super(1);
        this.this$0 = ipVanishLoginFragment;
    }

    public final void a(@Nullable Integer num) {
        IpVanishLoginFragment ipVanishLoginFragment;
        String string;
        String str;
        boolean z10 = false;
        this.this$0.W3(num != null);
        IpVanishLoginFragment.n4(this.this$0).f86969p.setInProgress(num == null);
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            this.this$0.O3();
            return;
        }
        if (num.intValue() == 1099) {
            ipVanishLoginFragment = this.this$0;
            string = ipVanishLoginFragment.getString(R.string.vpn_client_ipvanish_error_1);
            str = "getString(R.string.vpn_client_ipvanish_error_1)";
        } else if (num.intValue() == 1100) {
            ipVanishLoginFragment = this.this$0;
            string = ipVanishLoginFragment.getString(R.string.vpn_client_ipvanish_error_2);
            str = "getString(R.string.vpn_client_ipvanish_error_2)";
        } else {
            if (num.intValue() == 1105 || num.intValue() == 1001) {
                z10 = true;
            }
            if (z10) {
                ipVanishLoginFragment = this.this$0;
                string = ipVanishLoginFragment.getString(R.string.vpn_client_token_expired);
                str = "getString(R.string.vpn_client_token_expired)";
            } else if (num.intValue() == 1002) {
                ipVanishLoginFragment = this.this$0;
                string = ipVanishLoginFragment.getString(R.string.vpn_client_ipvanish_error_3);
                str = "getString(R.string.vpn_client_ipvanish_error_3)";
            } else if (num.intValue() == 1202) {
                ipVanishLoginFragment = this.this$0;
                string = ipVanishLoginFragment.getString(R.string.vpn_client_ipvanish_error_4);
                str = "getString(R.string.vpn_client_ipvanish_error_4)";
            } else {
                ipVanishLoginFragment = this.this$0;
                string = ipVanishLoginFragment.getString(R.string.login_failed_to_login);
                str = "getString(R.string.login_failed_to_login)";
            }
        }
        f0.o(string, str);
        ipVanishLoginFragment.Z3(true, string);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
