package com.tplink.tpm5.component.quicksetup.view.re.step.mountguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.jd;
import gk.vn;
import sb.c;

public class OutdoorWiredGuideFragment extends MeshOnboardingBaseFragment<jd, a> {

    /* renamed from: s  reason: collision with root package name */
    private static c f78349s;

    /* renamed from: r  reason: collision with root package name */
    private c f78350r;

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f78350r == null) {
            this.f78350r = new c();
        }
        if (!this.f78350r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/mountguide/OutdoorWiredGuideFragment", "lambda$initView$0", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f78350r == null) {
            this.f78350r = new c();
        }
        if (!this.f78350r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/mountguide/OutdoorWiredGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            M1();
            sk.c.k().u(a.b.f59313s0, a.C0470a.f59107d5);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void J1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f78349s == null) {
            f78349s = new c();
        }
        if (!f78349s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/mountguide/OutdoorWiredGuideFragment", "lambda$showConnectWirelessFragment$2", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void K1(TPModalBottomSheet tPModalBottomSheet, View view) {
        vn a10 = vn.a(view);
        a10.f86006b.setOnClickListener(new d(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f86009e);
    }

    @NonNull
    public static OutdoorWiredGuideFragment L1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        OutdoorWiredGuideFragment outdoorWiredGuideFragment = new OutdoorWiredGuideFragment();
        outdoorWiredGuideFragment.setArguments(bundle);
        return outdoorWiredGuideFragment;
    }

    private void M1() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).f(R.layout.sheet_connect_wireless).A(R.drawable.svg_wireless_wifi).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).z(false).g(new a()).L(getChildFragmentManager(), "");
    }

    /* access modifiers changed from: protected */
    /* renamed from: G1 */
    public jd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return jd.d(getLayoutInflater(), viewGroup, false);
    }

    public boolean m() {
        B1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((jd) this.f21616j).f82932g.f22378b);
        ((jd) this.f21616j).f82929d.setText(getString(R.string.mount_device_wired_guide_tip_2));
        ((jd) this.f21616j).f82929d.append("\n");
        ((jd) this.f21616j).f82929d.append(getString(R.string.mount_device_wired_guide_tip_3));
        ((jd) this.f21616j).f82927b.setOnClickListener(new b(this));
        ((jd) this.f21616j).f82928c.setOnClickListener(new c(this));
        T t10 = this.f21616j;
        g.x(((jd) t10).f82932g.f22378b, ((jd) t10).f82931f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
