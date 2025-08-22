package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.widget.TextView;
import com.tplink.tpm5.R;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class SurfSharkMfaFragment$subscribeToViewModel$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ SurfSharkMfaFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SurfSharkMfaFragment$subscribeToViewModel$1(SurfSharkMfaFragment surfSharkMfaFragment) {
        super(1);
        this.this$0 = surfSharkMfaFragment;
    }

    public final void a(@Nullable Integer num) {
        TextView textView;
        int i10;
        SurfSharkMfaFragment.F3(this.this$0).f85088b.setInProgress(num == null || num.intValue() == 204);
        if (num == null) {
            SurfSharkMfaFragment.F3(this.this$0).f85088b.setInProgress(true);
        } else if (num.intValue() == 204) {
            SurfSharkMfaFragment.F3(this.this$0).f85088b.setInProgress(true);
            this.this$0.P3().a3(this.this$0.P3().r4());
        } else {
            if (num.intValue() == 400) {
                textView = SurfSharkMfaFragment.F3(this.this$0).f85095i;
                i10 = R.string.mfa_incorrect_code;
            } else if (num.intValue() == 429) {
                textView = SurfSharkMfaFragment.F3(this.this$0).f85095i;
                i10 = R.string.mfa_request_new_code;
            } else if (num.intValue() == 403) {
                textView = SurfSharkMfaFragment.F3(this.this$0).f85095i;
                i10 = R.string.vpn_client_security_block;
            } else {
                textView = SurfSharkMfaFragment.F3(this.this$0).f85095i;
                i10 = R.string.trouble_shooting_unknown_error;
            }
            textView.setText(i10);
            SurfSharkMfaFragment.F3(this.this$0).f85095i.setVisibility(0);
            this.this$0.e4();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
