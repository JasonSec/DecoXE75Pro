package com.tplink.apps.feature.iptv.multiwan.view;

import android.widget.LinearLayout;
import com.tplink.apps.design.c;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class IPTVMultiWanConnectionFragment$subscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ IPTVMultiWanConnectionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IPTVMultiWanConnectionFragment$subscribeViewModel$2(IPTVMultiWanConnectionFragment iPTVMultiWanConnectionFragment) {
        super(1);
        this.this$0 = iPTVMultiWanConnectionFragment;
    }

    public final void a(@Nullable Boolean bool) {
        if (bool == null) {
            IPTVMultiWanConnectionFragment.x1(this.this$0).f35029e.getActionSwitch().setStateLoading(true);
        } else if (f0.g(bool, Boolean.TRUE)) {
            IPTVMultiWanConnectionFragment.x1(this.this$0).f35029e.getActionSwitch().setStateLoading(false);
        } else if (f0.g(bool, Boolean.FALSE)) {
            IPTVMultiWanConnectionFragment.x1(this.this$0).f35029e.getActionSwitch().setStateLoading(false);
            IPTVMultiWanConnectionFragment.x1(this.this$0).f35029e.setActionChecked(true ^ IPTVMultiWanConnectionFragment.x1(this.this$0).f35029e.I());
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            LinearLayout b10 = IPTVMultiWanConnectionFragment.x1(this.this$0).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = this.this$0.getString(c.k.common_save_failed);
            f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
            companion.b(b10, string, AnonymousClass1.f31727a);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
