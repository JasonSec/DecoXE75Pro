package com.tplink.tpm5.component.core.lifecycle;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.g0;
import androidx.lifecycle.i0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.architecture.h;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.scaffold.view.ParentalControlAviraScaffoldFragment;
import com.tplink.apps.feature.security.homeshield.view.AntivirusPageFragment;
import com.tplink.apps.feature.security.homeshield.view.AntivirusScanScaffoldFragment;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.dashboard.view.DashboardFragment;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.scaffold.view.MoreScaffoldFragment;
import com.tplink.tpm5.component.network.scaffold.view.NetworkScaffoldFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentalControlTMScaffoldFragment;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.MeshScanDeviceActivity;
import com.tplink.tpm5.util.spannable.d;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.d1;
import nk.b;

public class o {

    /* renamed from: m  reason: collision with root package name */
    private static final String f60646m = "networkErrorInternetUnavailable";

    /* renamed from: n  reason: collision with root package name */
    private static final String f60647n = "networkErrorUnreachable";

    /* renamed from: o  reason: collision with root package name */
    private static final String f60648o = "networkErrorGatewayDisconnect";

    /* renamed from: p  reason: collision with root package name */
    private static final String f60649p = "networkErrorGatewayNoneAvailable";

    /* renamed from: q  reason: collision with root package name */
    private static final String f60650q = "networkErrorBridgeRemoteConnect";

    /* renamed from: r  reason: collision with root package name */
    private static final String f60651r = "MeshNetworkStatusWatchdog";

    /* renamed from: s  reason: collision with root package name */
    private static final Map<String, Boolean> f60652s = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final s1 f60653a;

    /* renamed from: b  reason: collision with root package name */
    private final g0<k<NetworkConnectionResult>> f60654b;

    /* renamed from: c  reason: collision with root package name */
    private final g0<Boolean> f60655c;

    /* renamed from: d  reason: collision with root package name */
    private final e f60656d;

    /* renamed from: e  reason: collision with root package name */
    private String f60657e = null;

    /* renamed from: f  reason: collision with root package name */
    private String f60658f = null;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f60659g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f60660h = false;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f60661i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f60662j = false;

    /* renamed from: k  reason: collision with root package name */
    private h f60663k = null;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public Snackbar f60664l = null;

    class a extends h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f60665a;

        a(Activity activity) {
            this.f60665a = activity;
        }

        public void p(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            super.p(fragmentManager, fragment);
            if (o.this.f60661i) {
                o.this.M(fragment.getParentFragment());
            } else if (!(fragment instanceof AntivirusPageFragment)) {
                if ((fragment instanceof ParentalControlAviraScaffoldFragment) || (fragment instanceof ParentalControlTMScaffoldFragment) || (fragment instanceof MoreScaffoldFragment) || (fragment instanceof AntivirusScanScaffoldFragment)) {
                    boolean unused = o.this.f60659g = true;
                    o.this.K(this.f60665a);
                    return;
                }
                boolean unused2 = o.this.f60659g = false;
                if (o.this.f60664l != null && o.this.f60664l.S()) {
                    o.this.f60664l.A();
                }
            }
        }
    }

    public o(e eVar, c cVar) {
        this.f60653a = (s1) t.a(cVar, s1.class);
        this.f60656d = eVar;
        j jVar = new j(this, cVar);
        this.f60654b = jVar;
        k kVar = new k(this, cVar);
        this.f60655c = kVar;
        cVar.h().k(kVar);
        cVar.A0().k(jVar);
        cVar.w().j(i0.h(), new l(this, cVar));
        Activity p10 = e.p();
        if (p10 instanceof MainActivity) {
            H(p10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(View view) {
        r();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 B(Activity activity, TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.V(com.tplink.libtputility.platform.a.j(activity));
        aVar.L(true);
        aVar.Q(0);
        aVar.R(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(DialogInterface dialogInterface, int i10) {
        s();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(c cVar, k kVar) {
        if (e.q() && kVar.c() != NetworkConnectionResult.RESET) {
            String L = L(cVar, (NetworkConnectionResult) kVar.c());
            if (!Objects.equals(L, this.f60658f) || !kVar.j()) {
                G(L);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(c cVar, Boolean bool) {
        if (Boolean.FALSE.equals(bool)) {
            this.f60656d.m((c) this.f60653a.getNetworkContext());
            return;
        }
        cVar.w().p(i0.h());
        cVar.A0().o(this.f60654b);
        this.f60661i = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(c cVar, GenericNetwork genericNetwork) {
        String str = cVar.C() + cVar.y();
        this.f60657e = str;
        if (this.f60653a.U(str) && !Boolean.TRUE.equals(cVar.h().f())) {
            v(true);
        }
    }

    private void H(Activity activity) {
        if (this.f60663k == null) {
            for (Fragment next : ((MainActivity) activity).B0().I0()) {
                if ((next instanceof DashboardFragment) && next.isAdded()) {
                    h p10 = p(activity);
                    this.f60663k = p10;
                    ((DashboardFragment) next).i1(p10, true);
                    return;
                }
            }
        }
    }

    private void J(boolean z10) {
        String str = this.f60657e;
        if (str != null) {
            f60652s.put(str, Boolean.valueOf(z10));
        }
    }

    /* access modifiers changed from: private */
    public void K(Activity activity) {
        if (!w()) {
            if (this.f60660h) {
                o(activity);
            }
            Snackbar snackbar = this.f60664l;
            if (snackbar != null && !snackbar.S()) {
                this.f60664l.m0();
            }
        }
    }

    private String L(c cVar, NetworkConnectionResult networkConnectionResult) {
        if (networkConnectionResult == NetworkConnectionResult.INTERNET_UNAVAILABLE) {
            return "networkErrorInternetUnavailable";
        }
        if (networkConnectionResult == NetworkConnectionResult.UNREACHABLE) {
            return cVar.h6() ? f60650q : "networkErrorUnreachable";
        }
        boolean K = cVar.K();
        boolean R3 = cVar.R3();
        if (K && R3) {
            return "networkErrorGatewayNoneAvailable";
        }
        if (K) {
            return "networkErrorGatewayDisconnect";
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void M(Fragment fragment) {
        h hVar;
        if ((fragment instanceof DashboardFragment) && fragment.isAdded() && (hVar = this.f60663k) != null) {
            ((DashboardFragment) fragment).n1(hVar);
            this.f60663k = null;
        }
        Snackbar snackbar = this.f60664l;
        if (snackbar != null && snackbar.S()) {
            this.f60664l.A();
        }
    }

    private void o(Activity activity) {
        Snackbar p10 = TPSnackBar.p(activity.getWindow().getDecorView(), q(activity, this.f60658f), new n(this, activity));
        this.f60664l = p10;
        ((TextView) p10.M().findViewById(R.id.snackbar_text)).setMovementMethod(d.H().I());
        this.f60660h = false;
    }

    private h p(Activity activity) {
        return new a(activity);
    }

    private CharSequence q(Activity activity, String str) {
        if ("networkErrorInternetUnavailable".equals(str)) {
            return activity.getString(R.string.dashboard_internet_unavailable_hint1) + "\n" + activity.getString(R.string.dashboard_internet_unavailable_hint2);
        } else if ("networkErrorUnreachable".equals(str)) {
            return new SpannableStringBuilder(activity.getString(R.string.dashboard_unable_connect_deco_title)).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(d.H().p(activity, R.string.dashboard_unable_connect_deco_please_placeholder, activity.getString(R.string.dashboard_unable_connect_deco_check_status), true, b.r(activity), b.u(activity), new h(this)));
        } else if (f60650q.equals(str)) {
            return activity.getString(R.string.bridge_mode_remote_tip);
        } else {
            return new SpannableStringBuilder(activity.getString(R.string.dashboard_unable_find_main_deco_title)).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(d.H().p(activity, R.string.dashboard_unable_connect_deco_please_placeholder, activity.getString(R.string.dashboard_unable_connect_deco_check_status), true, b.r(activity), b.u(activity), new i(this)));
        }
    }

    private void r() {
        Activity p10 = e.p();
        if (p10 != null) {
            Intent intent = new Intent(p10, MainActivity.class);
            intent.addFlags(67108864);
            intent.putExtra("switch_tab_page_name", NetworkScaffoldFragment.class.getName());
            p10.startActivity(intent);
        }
    }

    private void s() {
        Activity p10 = e.p();
        if (p10 != null) {
            Intent intent = new Intent(p10, MainActivity.class);
            intent.putExtra("auto_reconnect_result", 2);
            intent.addFlags(67108864);
            p10.startActivity(intent);
        }
    }

    private void t() {
        Activity p10 = e.p();
        if (p10 != null) {
            ((TextView) TPSnackBar.p(p10.getWindow().getDecorView(), q(p10, this.f60658f), new f(p10)).M().findViewById(R.id.snackbar_text)).setMovementMethod(d.H().I());
        }
    }

    private void u() {
        Activity p10 = e.p();
        if (p10 != null && !w()) {
            if (this.f60659g) {
                o(p10);
            } else {
                this.f60660h = true;
            }
        }
    }

    private void v(boolean z10) {
        Activity p10;
        if (!this.f60662j && z10 && (p10 = e.p()) != null) {
            this.f60662j = true;
            new x2.b(p10).m(R.string.dashboard_network_deleted_notice).B(R.string.common_ok, new g(this)).d(false).O();
        }
    }

    private boolean w() {
        String str = this.f60657e;
        return str != null && Boolean.TRUE.equals(f60652s.get(str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 x() {
        J(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 y(Activity activity, TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.V(com.tplink.libtputility.platform.a.j(activity));
        aVar.L(true);
        aVar.Q(-2);
        aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_surface));
        aVar.T(new m(this));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(View view) {
        r();
    }

    public void G(String str) {
        Activity p10 = e.p();
        if (p10 == null) {
            return;
        }
        if ((!Objects.equals(str, this.f60658f) || !(p10 instanceof MainActivity)) && !(p10 instanceof MeshOnboardingActivity) && !(p10 instanceof MeshScanDeviceActivity)) {
            this.f60658f = str;
            boolean z10 = p10 instanceof MainActivity;
            if (z10) {
                H(p10);
            }
            if (this.f60658f == null) {
                Snackbar snackbar = this.f60664l;
                if (snackbar != null) {
                    snackbar.A();
                    this.f60664l = null;
                }
                this.f60660h = false;
                J(false);
            } else if (z10) {
                u();
            } else {
                this.f60660h = true;
                t();
            }
        }
    }

    public void I() {
        td.a.B(f60651r, "MeshNetworkErrorWatchdog reset");
        ((c) this.f60653a.getNetworkContext()).A0().o(this.f60654b);
        ((c) this.f60653a.getNetworkContext()).h().o(this.f60655c);
        ((c) this.f60653a.getNetworkContext()).w().p(i0.h());
        this.f60661i = true;
    }
}
