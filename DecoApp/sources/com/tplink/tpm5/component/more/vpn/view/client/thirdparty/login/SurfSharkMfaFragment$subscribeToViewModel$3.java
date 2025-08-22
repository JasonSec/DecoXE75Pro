package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.app.Dialog;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import nk.b;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class SurfSharkMfaFragment$subscribeToViewModel$3 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ SurfSharkMfaFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SurfSharkMfaFragment$subscribeToViewModel$3(SurfSharkMfaFragment surfSharkMfaFragment) {
        super(1);
        this.this$0 = surfSharkMfaFragment;
    }

    public final void a(@Nullable Boolean bool) {
        if (f0.g(bool, Boolean.TRUE)) {
            this.this$0.Q3();
        } else if (f0.g(bool, Boolean.FALSE)) {
            this.this$0.k4();
        } else {
            int i10 = 0;
            SurfSharkMfaFragment.F3(this.this$0).f85088b.setInProgress(false);
            Dialog dialog = this.this$0.getDialog();
            String string = this.this$0.getString(R.string.trouble_shooting_unknown_error);
            TPTopBar E3 = this.this$0.W0();
            if (E3 != null) {
                i10 = E3.getMeasuredHeight();
            }
            b.B(dialog, string, i10);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
