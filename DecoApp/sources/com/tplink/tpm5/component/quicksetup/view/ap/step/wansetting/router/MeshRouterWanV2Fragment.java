package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp.MeshRouterWanIspSettingFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import gk.ka;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class MeshRouterWanV2Fragment extends MeshOnboardingBaseFragment<ka, v> {

    /* renamed from: r  reason: collision with root package name */
    private MeshInfoBean f77487r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f77488s = false;

    /* renamed from: t  reason: collision with root package name */
    private final List<DslIspProfileBean> f77489t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    private c f77490u;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r3 = r2.f77487r;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean F1(@androidx.annotation.NonNull com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r3) {
        /*
            r2 = this;
            java.lang.String r0 = "dynamic_ip"
            java.lang.String r3 = r3.getDialType()
            boolean r3 = r0.equals(r3)
            r0 = 0
            if (r3 == 0) goto L_0x001a
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r3 = r2.f77487r
            if (r3 == 0) goto L_0x001a
            int r3 = r3.getTipType()
            r1 = 50
            if (r3 != r1) goto L_0x001a
            r0 = 1
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV2Fragment.F1(com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean):boolean");
    }

    private boolean G1() {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        if (wanBean == null) {
            return false;
        }
        if (!"dynamic_ip".equals(wanBean.getDialType()) || F1(wanBean)) {
            return ((v) this.f77872l).Z();
        }
        return false;
    }

    private boolean H1() {
        return OnboardingStep.WAN_DIAL_STATUS_DETECT.equals(this.f77876p.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f77490u == null) {
            this.f77490u = new c();
        }
        if (!this.f77490u.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshRouterWanV2Fragment", "lambda$initView$1", new Object[]{view}))) {
            m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        p1();
    }

    @NonNull
    public static MeshRouterWanV2Fragment K1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshRouterWanV2Fragment meshRouterWanV2Fragment = new MeshRouterWanV2Fragment();
        meshRouterWanV2Fragment.setArguments(bundle);
        return meshRouterWanV2Fragment;
    }

    private void L1(@NonNull Fragment fragment) {
        String canonicalName = fragment.getClass().getCanonicalName();
        f0 u10 = getChildFragmentManager().u();
        Fragment s02 = getChildFragmentManager().s0(canonicalName);
        if (s02 == null || !s02.isAdded() || !s02.isVisible()) {
            u10.D(R.id.wan_setting_content, fragment, canonicalName);
            u10.r();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public ka q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ka.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        if (H1()) {
            new x2.b(requireActivity()).m(R.string.parent_control_discard_change_message).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new p1(this)).O();
            return true;
        }
        p();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77487r = this.f77876p.b().getMeshInfoBean();
        this.f77488s = G1();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        Fragment fragment;
        j1(((ka) this.f21616j).f83176b.f22378b);
        ((ka) this.f21616j).f83176b.f22378b.setNavigationIcon(H1() ? R.drawable.mp_svg_nav_arrow_start : R.drawable.mp_svg_nav_cross);
        ((ka) this.f21616j).f83176b.f22378b.setNavigationContentDescription(H1() ? R.string.talkback_back : R.string.talkback_close);
        ((ka) this.f21616j).f83176b.f22378b.setNavigationOnClickListener(new o1(this));
        if (this.f77488s) {
            this.f77489t.clear();
            this.f77489t.addAll(((v) this.f77872l).Q());
            fragment = MeshRouterWanIspSettingFragment.X1(getArguments(), this.f77489t);
        } else {
            fragment = MeshRouterWanSettingFragment.X2(getArguments());
        }
        L1(fragment);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
