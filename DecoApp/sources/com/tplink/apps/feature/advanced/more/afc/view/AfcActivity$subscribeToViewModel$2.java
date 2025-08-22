package com.tplink.apps.feature.advanced.more.afc.view;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class AfcActivity$subscribeToViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ AfcActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AfcActivity$subscribeToViewModel$2(AfcActivity afcActivity) {
        super(1);
        this.this$0 = afcActivity;
    }

    public final void a(Boolean bool) {
        TPSnackBar.Companion companion;
        String str;
        String str2;
        if (f0.g(bool, Boolean.TRUE)) {
            companion = TPSnackBar.f46707y;
            str2 = this.this$0.getString(c.g.mp_ad_afc_turn_off_failed);
            str = "getString(R.string.mp_ad_afc_turn_off_failed)";
        } else {
            companion = TPSnackBar.f46707y;
            str2 = this.this$0.getString(c.g.mp_ad_afc_turn_on_failed);
            str = "getString(R.string.mp_ad_afc_turn_on_failed)";
        }
        f0.o(str2, str);
        ConstraintLayout b10 = AfcActivity.G2(this.this$0).getRoot();
        f0.o(b10, "viewBinding.root");
        companion.h(str2, b10);
        this.this$0.Z2();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
