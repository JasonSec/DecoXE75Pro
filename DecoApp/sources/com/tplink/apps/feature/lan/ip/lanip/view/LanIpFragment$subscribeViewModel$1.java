package com.tplink.apps.feature.lan.ip.lanip.view;

import android.view.View;
import com.google.gson.Gson;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.bean.analysis.LANIPInfoReportBean;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import rd.b;
import td.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "b", "(Z)V"}, k = 3, mv = {1, 7, 1})
final class LanIpFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ LanIpFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanIpFragment$subscribeViewModel$1(LanIpFragment lanIpFragment) {
        super(1);
        this.this$0 = lanIpFragment;
    }

    /* access modifiers changed from: private */
    public static final void c(LanIpFragment lanIpFragment) {
        f0.p(lanIpFragment, "this$0");
        a.e(LanIpFragment.f32111v, "Get LAN IP Failed!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        lanIpFragment.requireActivity().finish();
    }

    public final void b(boolean z10) {
        if (z10) {
            LanIpFragment.C1(this.this$0).f34855c.setVisibility(8);
            LanIpFragment.C1(this.this$0).f34856d.setVisibility(0);
            this.this$0.L1().Z().n(Boolean.TRUE);
            LanIpFragment lanIpFragment = this.this$0;
            Gson a10 = b.a();
            com.tplink.apps.data.lan.ip.lanip.model.b e10 = this.this$0.L1().N().e();
            String str = null;
            String o10 = e10 != null ? e10.o() : null;
            com.tplink.apps.data.lan.ip.lanip.model.b e11 = this.this$0.L1().N().e();
            if (e11 != null) {
                str = e11.v();
            }
            lanIpFragment.Y0(w7.a.f35201b, "Entry", a10.z(new LANIPInfoReportBean(o10, str)));
            this.this$0.L1().p();
            return;
        }
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        View requireView = this.this$0.requireView();
        f0.o(requireView, "requireView()");
        String string = this.this$0.getString(c.e.mp_wl_dhcp_common_failed);
        f0.o(string, "getString(R.string.mp_wl_dhcp_common_failed)");
        companion.b(requireView, string, AnonymousClass1.f32117a);
        this.this$0.J0().postDelayed(new s(this.this$0), 1000);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Boolean) obj).booleanValue());
        return d1.f92397a;
    }
}
