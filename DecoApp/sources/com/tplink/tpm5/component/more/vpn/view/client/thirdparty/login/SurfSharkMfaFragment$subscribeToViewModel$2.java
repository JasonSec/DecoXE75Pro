package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.widget.TextView;
import com.tplink.tpm5.R;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class SurfSharkMfaFragment$subscribeToViewModel$2 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ SurfSharkMfaFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SurfSharkMfaFragment$subscribeToViewModel$2(SurfSharkMfaFragment surfSharkMfaFragment) {
        super(1);
        this.this$0 = surfSharkMfaFragment;
    }

    public final void a(Integer num) {
        TextView textView;
        int i10;
        if ((num != null && num.intValue() == 0) || (num != null && num.intValue() == 423)) {
            SurfSharkMfaFragment surfSharkMfaFragment = this.this$0;
            surfSharkMfaFragment.f69760x2 = surfSharkMfaFragment.P3().r4();
            return;
        }
        if (num != null && num.intValue() == 429) {
            this.this$0.m4();
            SurfSharkMfaFragment.F3(this.this$0).f85095i.setVisibility(0);
            textView = SurfSharkMfaFragment.F3(this.this$0).f85095i;
            i10 = R.string.mfa_request_new_code;
        } else if (num != null && num.intValue() == 403) {
            this.this$0.m4();
            SurfSharkMfaFragment.F3(this.this$0).f85095i.setVisibility(0);
            textView = SurfSharkMfaFragment.F3(this.this$0).f85095i;
            i10 = R.string.vpn_client_security_block;
        } else {
            this.this$0.m4();
            SurfSharkMfaFragment.F3(this.this$0).f85095i.setVisibility(0);
            textView = SurfSharkMfaFragment.F3(this.this$0).f85095i;
            i10 = R.string.trouble_shooting_unknown_error;
        }
        textView.setText(i10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
