package com.tplink.apps.feature.lan.ip.dhcp.view;

import android.content.Context;
import android.content.DialogInterface;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "b", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class DHCPServerConfigFragment$subscribeViewModel$3 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ DHCPServerConfigFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DHCPServerConfigFragment$subscribeViewModel$3(DHCPServerConfigFragment dHCPServerConfigFragment) {
        super(1);
        this.this$0 = dHCPServerConfigFragment;
    }

    /* access modifiers changed from: private */
    public static final void c(DHCPServerConfigFragment dHCPServerConfigFragment, DialogInterface dialogInterface) {
        f0.p(dHCPServerConfigFragment, "this$0");
        FragmentActivity activity = dHCPServerConfigFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void b(Integer num) {
        if (num != null && num.intValue() == 0) {
            MenuItem A1 = this.this$0.f31952p;
            if (A1 != null) {
                A1.setActionView((View) null);
            }
            if (this.this$0.M1().P()) {
                b.a aVar = b.f46261a;
                Context requireContext = this.this$0.requireContext();
                f0.o(requireContext, "requireContext()");
                c I = b.a.I(aVar, requireContext, (Integer) null, (CharSequence) null, 6, (Object) null);
                if (I != null) {
                    I.setOnDismissListener(new m(this.this$0));
                    return;
                }
                return;
            }
            this.this$0.l2(true);
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        b.f46261a.d();
        MenuItem A12 = this.this$0.f31952p;
        if (A12 != null) {
            A12.setActionView((View) null);
        }
        this.this$0.l2(true);
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = DHCPServerConfigFragment.B1(this.this$0).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = this.this$0.getString(c.e.mp_wl_dhcp_common_failed);
        f0.o(string, "getString(R.string.mp_wl_dhcp_common_failed)");
        companion.b(b10, string, AnonymousClass2.f31968a);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Integer) obj);
        return d1.f92397a;
    }
}
