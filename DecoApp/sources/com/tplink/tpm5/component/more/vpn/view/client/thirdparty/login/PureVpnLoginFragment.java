package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import b.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ThirdPartyVpnAnalysisBean;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyLoginBaseFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartyWebViewActivity;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import gk.zs;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\b\u0010\u0004\u001a\u00020\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\b\u0010\u0007\u001a\u00020\u0002H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0014R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/PureVpnLoginFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyLoginBaseFragment;", "Lkotlin/d1;", "R3", "S3", "", "T3", "d4", "Q3", "", "J3", "G3", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "V2", "Landroidx/activity/result/g;", "mPureLoginLauncher", "<init>", "()V", "w3", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class PureVpnLoginFragment extends ThirdPartyLoginBaseFragment {
    @NotNull
    public static final String E3 = "PURE_VPN_CODE";
    private static c M3;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f69751w3 = new a((u) null);
    @Nullable
    private g<Intent> V2;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/PureVpnLoginFragment$a;", "", "", "vendors", "", "expired", "subscribed", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/PureVpnLoginFragment;", "a", "PURE_VPN_CODE", "Ljava/lang/String;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ PureVpnLoginFragment b(a aVar, String str, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = true;
            }
            return aVar.a(str, z10, z11);
        }

        @NotNull
        public final PureVpnLoginFragment a(@NotNull String str, boolean z10, boolean z11) {
            f0.p(str, "vendors");
            PureVpnLoginFragment pureVpnLoginFragment = new PureVpnLoginFragment();
            Bundle bundle = new Bundle();
            ThirdPartyLoginBaseFragment.a aVar = ThirdPartyLoginBaseFragment.f69694w2;
            bundle.putString(ThirdPartyLoginBaseFragment.K3(), str);
            bundle.putBoolean(ThirdPartyLoginBaseFragment.I3(), z10);
            bundle.putBoolean(ThirdPartyLoginBaseFragment.F3(), z11);
            pureVpnLoginFragment.setArguments(bundle);
            return pureVpnLoginFragment;
        }
    }

    /* access modifiers changed from: private */
    public static final void n4(PureVpnLoginFragment pureVpnLoginFragment, ActivityResult activityResult) {
        Intent b10;
        String stringExtra;
        f0.p(pureVpnLoginFragment, "this$0");
        if (activityResult != null && (b10 = activityResult.b()) != null && (stringExtra = b10.getStringExtra(E3)) != null) {
            pureVpnLoginFragment.M3().Q3(stringExtra);
        }
    }

    /* access modifiers changed from: private */
    public static final void o4(PureVpnLoginFragment pureVpnLoginFragment, View view) {
        if (M3 == null) {
            M3 = new c();
        }
        if (!M3.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/PureVpnLoginFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(pureVpnLoginFragment, "this$0");
            pureVpnLoginFragment.M3().M4();
            if (!(pureVpnLoginFragment.getActivity() == null || pureVpnLoginFragment.V2 == null)) {
                Intent intent = new Intent(pureVpnLoginFragment.getActivity(), ThirdPartyWebViewActivity.class);
                intent.putExtra("url", pureVpnLoginFragment.M3().F3());
                g<Intent> gVar = pureVpnLoginFragment.V2;
                if (gVar != null) {
                    gVar.b(intent);
                }
            }
            sk.c.k().v(a.b.Q0, a.C0470a.F4, new ThirdPartyVpnAnalysisBean("purevpn", Boolean.TRUE).toString());
        }
    }

    /* access modifiers changed from: private */
    public static final void p4(PureVpnLoginFragment pureVpnLoginFragment, View view) {
        if (M3 == null) {
            M3 = new c();
        }
        if (!M3.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/login/PureVpnLoginFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(pureVpnLoginFragment, "this$0");
            pureVpnLoginFragment.N3(ThirdPartyVPNClientViewModel.f70100y2);
            sk.c.k().v(a.b.Q0, a.C0470a.F4, new ThirdPartyVpnAnalysisBean("nordvpn", Boolean.FALSE).toString());
        }
    }

    /* access modifiers changed from: private */
    public static final void q4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String G3() {
        return ThirdPartyVPNClientViewModel.O2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String J3() {
        return ThirdPartyVPNClientViewModel.V2;
    }

    /* access modifiers changed from: protected */
    public void Q3() {
        z3();
    }

    /* access modifiers changed from: protected */
    public void R3() {
        super.R3();
        this.V2 = registerForActivityResult(new b.n(), new m(this));
    }

    /* access modifiers changed from: protected */
    public void S3() {
        String str;
        ((zs) Y2()).f86970q.setImageResource(R.drawable.svg_purevpn_logo);
        ((zs) Y2()).f86965l.setVisibility(0);
        ((zs) Y2()).f86965l.setText(B3(R.string.vpn_client_pure_vpn));
        ((zs) Y2()).f86965l.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        ((zs) Y2()).f86956c.setText(getString(R.string.vpn_client_have_third_party_account, getString(R.string.vpn_client_pure_vpn)));
        ((zs) Y2()).f86956c.setOnClickListener(new n(this));
        ((zs) Y2()).f86957d.setText(getString(R.string.vpn_client_no_account, getString(R.string.vpn_client_pure_vpn)));
        ((zs) Y2()).f86957d.setOnClickListener(new o(this));
        if (E3()) {
            str = getString(R.string.vpn_client_edit_vpn, getString(R.string.vpn_client_pure_vpn));
        } else {
            str = getString(R.string.vpn_client_setup_third_party_vpn, getString(R.string.vpn_client_pure_vpn));
        }
        D2(str);
        c4();
    }

    /* access modifiers changed from: protected */
    public boolean T3() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void d4() {
        M3().M3().j(getViewLifecycleOwner(), new p(new PureVpnLoginFragment$subscribeToViewModel$1(this)));
    }
}
