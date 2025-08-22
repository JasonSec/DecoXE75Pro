package com.tplink.lib.networktoolsbox.ui.vpn.viewModel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.m0;
import com.google.gson.Gson;
import com.tplink.base.module.q;
import com.tplink.base.util.wireless.d;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAVpnPhoneMessage;
import com.tplink.libtputility.platform.a;
import ec.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import sk.c;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u000e"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/vpn/viewModel/VPNViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Landroid/content/Context;", "ctx", "Lkotlin/d1;", "gotoNordVPN", "gotoSurfSharkVPN", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class VPNViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    @NotNull
    public static final String NORD_VPN = "NordVPN";
    @NotNull
    public static final String NORD_VPN_URL = "https://go.nordvpn.net/aff_c?offer_id=306&aff_id=84914&url_id=24923&&source=wifi-toolkit2";
    @NotNull
    public static final String SURF_SHARK_VPN = "SurfShark";
    @NotNull
    public static final String SURF_SHARK_VPN_URL = "https://get.surfshark.net/aff_c?offer_id=1320&aff_id=19937&source=wifi-toolkit2";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/vpn/viewModel/VPNViewModel$Companion;", "", "()V", "NORD_VPN", "", "NORD_VPN_URL", "SURF_SHARK_VPN", "SURF_SHARK_VPN_URL", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VPNViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        f0.p(application, "application");
        f0.p(m0Var, "savedStateHandle");
    }

    public final void gotoNordVPN(@NotNull Context context) {
        f0.p(context, "ctx");
        a.p(context, NORD_VPN_URL);
        c k10 = c.k();
        Gson a10 = d.a();
        String g10 = q.g(context);
        f0.o(g10, "getRegionString(ctx)");
        String e10 = q.e();
        f0.o(e10, "getMobileOsVersion()");
        String f10 = q.f();
        f0.o(f10, "getMobileType()");
        k10.v(a.b.f65999e, a.C0487a.f65994z, a10.z(new GAVpnPhoneMessage(NORD_VPN, g10, e10, f10)));
    }

    public final void gotoSurfSharkVPN(@NotNull Context context) {
        f0.p(context, "ctx");
        com.tplink.libtputility.platform.a.p(context, SURF_SHARK_VPN_URL);
        c k10 = c.k();
        Gson a10 = d.a();
        String g10 = q.g(context);
        f0.o(g10, "getRegionString(ctx)");
        String e10 = q.e();
        f0.o(e10, "getMobileOsVersion()");
        String f10 = q.f();
        f0.o(f10, "getMobileType()");
        k10.v(a.b.f65999e, a.C0487a.f65994z, a10.z(new GAVpnPhoneMessage(SURF_SHARK_VPN, g10, e10, f10)));
    }
}
