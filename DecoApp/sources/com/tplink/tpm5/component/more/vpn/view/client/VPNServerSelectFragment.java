package com.tplink.tpm5.component.more.vpn.view.client;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.button.MaterialButton;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ThirdPartyVpnAnalysisBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.config.L2tpVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.OpenVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.PptpVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyLoginBaseFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.n;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login.IpVanishLoginFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login.NordVpnLoginFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login.PureVpnLoginFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login.SurfSharkLoginFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartySubscribeActivity;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import gk.tt;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u001a\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u001a\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/tt;", "Lkotlin/d1;", "L3", "R3", "M3", "G3", "", "vendors", "V3", "U3", "T3", "vpnType", "F3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "C3", "q3", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "V1", "Lkotlin/p;", "E3", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "viewModel", "", "b2", "Z", "fromSubscribePage", "<init>", "()V", "i2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class VPNServerSelectFragment extends BaseMvvmModalSheet<tt> {
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public static final a f69505i2 = new a((u) null);
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private static final String f69506v2 = "EXTRA_FROM_SUBSCRIBE";

    /* renamed from: w2  reason: collision with root package name */
    private static final float f69507w2 = 40.0f;

    /* renamed from: x2  reason: collision with root package name */
    private static c f69508x2;
    @NotNull
    private final p V1 = r.a(new VPNServerSelectFragment$viewModel$2(this));

    /* renamed from: b2  reason: collision with root package name */
    private boolean f69509b2;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment$a;", "", "", "fromSubscribe", "Lcom/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment;", "a", "", "EXTRA_FROM_SUBSCRIBE", "Ljava/lang/String;", "", "ICON_MAX_SIZE", "F", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final VPNServerSelectFragment a(boolean z10) {
            VPNServerSelectFragment vPNServerSelectFragment = new VPNServerSelectFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(VPNServerSelectFragment.f69506v2, z10);
            vPNServerSelectFragment.setArguments(bundle);
            return vPNServerSelectFragment;
        }
    }

    /* access modifiers changed from: private */
    public static final void D3(VPNServerSelectFragment vPNServerSelectFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(vPNServerSelectFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        TPTopBar W0 = vPNServerSelectFragment.W0();
        MaterialButton startOptionView = W0 != null ? W0.getStartOptionView() : null;
        if (startOptionView != null) {
            startOptionView.setVisibility(8);
        }
        ((tt) vPNServerSelectFragment.Y2()).f85578r.setText(R.string.vpn_client_select_service);
        vPNServerSelectFragment.U3();
    }

    private final VPNClientViewModel E3() {
        return (VPNClientViewModel) this.V1.getValue();
    }

    private final void F3(String str, String str2) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtra(ThirdPartySubscribeActivity.f69807x1, str);
            intent.putExtra(ThirdPartySubscribeActivity.f69808y1, str2);
            d1 d1Var = d1.f92397a;
            activity.setResult(-1, intent);
            activity.finish();
        }
    }

    private final void G3() {
        ((tt) Y2()).f85580t.setOnClickListener(new c0(this));
        ((tt) Y2()).f85571k.setOnClickListener(new d0(this));
        ((tt) Y2()).f85573m.setOnClickListener(new e0(this));
        ((tt) Y2()).f85567g.setOnClickListener(new f0(this));
    }

    /* access modifiers changed from: private */
    public static final void H3(VPNServerSelectFragment vPNServerSelectFragment, View view) {
        VPNServerSelectFragment vPNServerSelectFragment2 = vPNServerSelectFragment;
        if (f69508x2 == null) {
            f69508x2 = new c();
        }
        if (!f69508x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment", "initCustomVpnView$lambda$6", new Object[]{view}))) {
            f0.p(vPNServerSelectFragment2, "this$0");
            if (vPNServerSelectFragment2.f69509b2) {
                vPNServerSelectFragment2.F3("custom", "wireguardvpn");
            } else {
                WireGuardFragment.a aVar = WireGuardFragment.f69542ad;
                ServerSettingBean serverSettingBean = r2;
                ServerSettingBean serverSettingBean2 = new ServerSettingBean((String) null, "wireguardvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null);
                WireGuardFragment a10 = aVar.a(serverSettingBean, "");
                FragmentManager parentFragmentManager = vPNServerSelectFragment.getParentFragmentManager();
                f0.o(parentFragmentManager, "parentFragmentManager");
                a10.show(parentFragmentManager, WireGuardFragment.class.getName());
            }
            vPNServerSelectFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void I3(VPNServerSelectFragment vPNServerSelectFragment, View view) {
        VPNServerSelectFragment vPNServerSelectFragment2 = vPNServerSelectFragment;
        if (f69508x2 == null) {
            f69508x2 = new c();
        }
        if (!f69508x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment", "initCustomVpnView$lambda$7", new Object[]{view}))) {
            f0.p(vPNServerSelectFragment2, "this$0");
            if (vPNServerSelectFragment2.f69509b2) {
                vPNServerSelectFragment2.F3("custom", "openvpn");
            } else {
                OpenVpnFragment.a aVar = OpenVpnFragment.S7;
                ServerSettingBean serverSettingBean = r2;
                ServerSettingBean serverSettingBean2 = new ServerSettingBean((String) null, "openvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null);
                OpenVpnFragment a10 = aVar.a(serverSettingBean, "");
                FragmentManager parentFragmentManager = vPNServerSelectFragment.getParentFragmentManager();
                f0.o(parentFragmentManager, "parentFragmentManager");
                a10.show(parentFragmentManager, OpenVpnFragment.class.getName());
            }
            vPNServerSelectFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void J3(VPNServerSelectFragment vPNServerSelectFragment, View view) {
        VPNServerSelectFragment vPNServerSelectFragment2 = vPNServerSelectFragment;
        if (f69508x2 == null) {
            f69508x2 = new c();
        }
        if (!f69508x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment", "initCustomVpnView$lambda$8", new Object[]{view}))) {
            f0.p(vPNServerSelectFragment2, "this$0");
            if (vPNServerSelectFragment2.f69509b2) {
                vPNServerSelectFragment2.F3("custom", "pptpvpn");
            } else {
                PptpVpnFragment.a aVar = PptpVpnFragment.G6;
                ServerSettingBean serverSettingBean = r2;
                ServerSettingBean serverSettingBean2 = new ServerSettingBean((String) null, "pptpvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null);
                PptpVpnFragment a10 = aVar.a(serverSettingBean, "");
                FragmentManager parentFragmentManager = vPNServerSelectFragment.getParentFragmentManager();
                f0.o(parentFragmentManager, "parentFragmentManager");
                a10.show(parentFragmentManager, PptpVpnFragment.class.getName());
            }
            vPNServerSelectFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void K3(VPNServerSelectFragment vPNServerSelectFragment, View view) {
        VPNServerSelectFragment vPNServerSelectFragment2 = vPNServerSelectFragment;
        if (f69508x2 == null) {
            f69508x2 = new c();
        }
        if (!f69508x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment", "initCustomVpnView$lambda$9", new Object[]{view}))) {
            f0.p(vPNServerSelectFragment2, "this$0");
            if (vPNServerSelectFragment2.f69509b2) {
                vPNServerSelectFragment2.F3("custom", "l2tpvpn");
            } else {
                L2tpVpnFragment.a aVar = L2tpVpnFragment.G6;
                ServerSettingBean serverSettingBean = r2;
                ServerSettingBean serverSettingBean2 = new ServerSettingBean((String) null, "l2tpvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217725, (u) null);
                L2tpVpnFragment a10 = aVar.a(serverSettingBean, "");
                FragmentManager parentFragmentManager = vPNServerSelectFragment.getParentFragmentManager();
                f0.o(parentFragmentManager, "parentFragmentManager");
                a10.show(parentFragmentManager, L2tpVpnFragment.class.getName());
            }
            vPNServerSelectFragment.dismiss();
        }
    }

    private final void L3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f69509b2 = arguments.getBoolean(f69506v2, false);
        }
    }

    private final void M3() {
        ((tt) Y2()).f85569i.setOnClickListener(new x(this));
        ((tt) Y2()).f85577q.setOnClickListener(new y(this));
        ((tt) Y2()).f85565e.setOnClickListener(new z(this));
        ((tt) Y2()).f85575o.getStartIcon().setMaxWidth(com.tplink.libtputility.platform.a.b(getContext(), 40.0f));
        ((tt) Y2()).f85575o.getStartIcon().setMaxHeight(com.tplink.libtputility.platform.a.b(getContext(), 40.0f));
        ((tt) Y2()).f85575o.setOnClickListener(new a0(this));
    }

    /* access modifiers changed from: private */
    public static final void N3(VPNServerSelectFragment vPNServerSelectFragment, View view) {
        if (f69508x2 == null) {
            f69508x2 = new c();
        }
        if (!f69508x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment", "initThirdPartyView$lambda$2", new Object[]{view}))) {
            f0.p(vPNServerSelectFragment, "this$0");
            if (vPNServerSelectFragment.f69509b2) {
                vPNServerSelectFragment.F3("nordvpn", (String) null);
            } else {
                ThirdPartyLoginBaseFragment b10 = n.b(n.f69721a, "nordvpn", false, false, 6, (Object) null);
                if (b10 != null) {
                    FragmentManager parentFragmentManager = vPNServerSelectFragment.getParentFragmentManager();
                    f0.o(parentFragmentManager, "parentFragmentManager");
                    b10.show(parentFragmentManager, NordVpnLoginFragment.class.getName());
                }
            }
            vPNServerSelectFragment.dismiss();
            vPNServerSelectFragment.V3("nordvpn");
        }
    }

    /* access modifiers changed from: private */
    public static final void O3(VPNServerSelectFragment vPNServerSelectFragment, View view) {
        if (f69508x2 == null) {
            f69508x2 = new c();
        }
        if (!f69508x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment", "initThirdPartyView$lambda$3", new Object[]{view}))) {
            f0.p(vPNServerSelectFragment, "this$0");
            if (vPNServerSelectFragment.f69509b2) {
                vPNServerSelectFragment.F3("surfshark", (String) null);
            } else {
                ThirdPartyLoginBaseFragment b10 = n.b(n.f69721a, "surfshark", false, false, 6, (Object) null);
                if (b10 != null) {
                    FragmentManager parentFragmentManager = vPNServerSelectFragment.getParentFragmentManager();
                    f0.o(parentFragmentManager, "parentFragmentManager");
                    b10.show(parentFragmentManager, SurfSharkLoginFragment.class.getName());
                }
            }
            vPNServerSelectFragment.dismiss();
            vPNServerSelectFragment.V3("surfshark");
        }
    }

    /* access modifiers changed from: private */
    public static final void P3(VPNServerSelectFragment vPNServerSelectFragment, View view) {
        if (f69508x2 == null) {
            f69508x2 = new c();
        }
        if (!f69508x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment", "initThirdPartyView$lambda$4", new Object[]{view}))) {
            f0.p(vPNServerSelectFragment, "this$0");
            if (vPNServerSelectFragment.f69509b2) {
                vPNServerSelectFragment.F3("ipvanish", (String) null);
            } else {
                ThirdPartyLoginBaseFragment b10 = n.b(n.f69721a, "ipvanish", false, false, 6, (Object) null);
                if (b10 != null) {
                    FragmentManager parentFragmentManager = vPNServerSelectFragment.getParentFragmentManager();
                    f0.o(parentFragmentManager, "parentFragmentManager");
                    b10.show(parentFragmentManager, IpVanishLoginFragment.class.getName());
                }
            }
            vPNServerSelectFragment.dismiss();
            vPNServerSelectFragment.V3("ipvanish");
        }
    }

    /* access modifiers changed from: private */
    public static final void Q3(VPNServerSelectFragment vPNServerSelectFragment, View view) {
        if (f69508x2 == null) {
            f69508x2 = new c();
        }
        if (!f69508x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment", "initThirdPartyView$lambda$5", new Object[]{view}))) {
            f0.p(vPNServerSelectFragment, "this$0");
            if (vPNServerSelectFragment.f69509b2) {
                vPNServerSelectFragment.F3("purevpn", (String) null);
            } else {
                ThirdPartyLoginBaseFragment b10 = n.b(n.f69721a, "purevpn", false, false, 6, (Object) null);
                if (b10 != null) {
                    FragmentManager parentFragmentManager = vPNServerSelectFragment.getParentFragmentManager();
                    f0.o(parentFragmentManager, "parentFragmentManager");
                    b10.show(parentFragmentManager, PureVpnLoginFragment.class.getName());
                }
            }
            vPNServerSelectFragment.dismiss();
            vPNServerSelectFragment.V3("purevpn");
        }
    }

    private final void R3() {
        M3();
        ((tt) Y2()).f85563c.setOnClickListener(new b0(this));
        G3();
        U3();
        TextView textView = ((tt) Y2()).f85578r;
        f0.o(textView, "viewBinding.title");
        g.g(textView).t();
        g.x(W0(), ((tt) Y2()).f85578r);
    }

    /* access modifiers changed from: private */
    public static final void S3(VPNServerSelectFragment vPNServerSelectFragment, View view) {
        if (f69508x2 == null) {
            f69508x2 = new c();
        }
        if (!f69508x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/VPNServerSelectFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(vPNServerSelectFragment, "this$0");
            vPNServerSelectFragment.u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
            vPNServerSelectFragment.q2(Integer.valueOf(R.string.talkback_back));
            ((tt) vPNServerSelectFragment.Y2()).f85578r.setText(R.string.vpn_client_customize_type);
            vPNServerSelectFragment.T3();
            vPNServerSelectFragment.V3("custom");
        }
    }

    private final void T3() {
        int i10 = 8;
        ((tt) Y2()).f85568h.setVisibility(8);
        ((tt) Y2()).f85576p.setVisibility(8);
        ((tt) Y2()).f85564d.setVisibility(8);
        ((tt) Y2()).f85574n.setVisibility(8);
        ((tt) Y2()).f85562b.setVisibility(8);
        ((tt) Y2()).f85579s.setVisibility(E3().B0() ? 0 : 8);
        ((tt) Y2()).f85570j.setVisibility(E3().z0() ? 0 : 8);
        ((tt) Y2()).f85572l.setVisibility(E3().A0() ? 0 : 8);
        TPConstraintCardView tPConstraintCardView = ((tt) Y2()).f85566f;
        if (E3().y0()) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        TextView textView = ((tt) Y2()).f85578r;
        f0.o(textView, "viewBinding.title");
        g.b(textView);
    }

    private final void U3() {
        ((tt) Y2()).f85568h.setVisibility(0);
        ((tt) Y2()).f85576p.setVisibility(0);
        ((tt) Y2()).f85564d.setVisibility(0);
        ((tt) Y2()).f85574n.setVisibility(0);
        ((tt) Y2()).f85562b.setVisibility(0);
        ((tt) Y2()).f85579s.setVisibility(8);
        ((tt) Y2()).f85570j.setVisibility(8);
        ((tt) Y2()).f85572l.setVisibility(8);
        ((tt) Y2()).f85566f.setVisibility(8);
        TextView textView = ((tt) Y2()).f85578r;
        f0.o(textView, "viewBinding.title");
        g.b(textView);
    }

    private final void V3(String str) {
        sk.c.k().v(a.b.Q0, a.C0470a.K1, new ThirdPartyVpnAnalysisBean(str).toString());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C3 */
    public tt G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        tt a10 = tt.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_vpn_server_select));
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.common_close));
        b2(new w(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        L3();
        R3();
    }
}
