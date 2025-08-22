package com.tplink.apps.feature.lan.ip.lanip.view;

import android.os.Bundle;
import android.view.View;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import td.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(I)V"}, k = 3, mv = {1, 7, 1})
final class LanIpFragment$subscribeViewModel$2 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ LanIpFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanIpFragment$subscribeViewModel$2(LanIpFragment lanIpFragment) {
        super(1);
        this.this$0 = lanIpFragment;
    }

    public final void a(int i10) {
        if (i10 == 0) {
            a.e(LanIpFragment.f32111v, "COMMON_SUCCESS");
            this.this$0.requireActivity().finish();
        } else if (i10 == 1) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            View requireView = this.this$0.requireView();
            f0.o(requireView, "requireView()");
            LanIpFragment lanIpFragment = this.this$0;
            String string = lanIpFragment.getString(c.e.mp_wl_lanip_common_failed_to_configure, lanIpFragment.getString(c.e.mp_wl_lanip_lan_ip));
            f0.o(string, "getString(R.string.mp_wl…ring.mp_wl_lanip_lan_ip))");
            companion.b(requireView, string, AnonymousClass1.f32118a);
        } else if (i10 == 2) {
            a.e(LanIpFragment.f32111v, "COMMON_SUCCESS_AND_NEED_REBOOT");
            Bundle bundle = new Bundle();
            bundle.putString(LanIpFragment.f32109t, LanIpFragment.f32110u);
            this.this$0.V0("tplink://modular.platform/feature/dashboard", bundle, 67108864);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Number) obj).intValue());
        return d1.f92397a;
    }
}
