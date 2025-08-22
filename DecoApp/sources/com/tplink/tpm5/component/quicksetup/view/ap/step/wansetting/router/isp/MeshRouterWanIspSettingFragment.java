package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp;

import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslIspChooseFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanSettingFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import gk.ia;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import sb.c;

public class MeshRouterWanIspSettingFragment extends MeshOnboardingBaseFragment<ia, v> {

    /* renamed from: v  reason: collision with root package name */
    public static final String f77567v = "isp_profile_list";

    /* renamed from: r  reason: collision with root package name */
    private final List<DslIspProfileBean> f77568r = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public DslIspProfileBean f77569s;

    /* renamed from: t  reason: collision with root package name */
    private d f77570t;

    /* renamed from: u  reason: collision with root package name */
    private c f77571u;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return MeshRouterWanSettingFragment.X2(MeshRouterWanIspSettingFragment.this.getArguments());
        }

        public int getItemCount() {
            return 1;
        }
    }

    class b extends FragmentStateAdapter {
        b(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            Bundle arguments;
            DslIspProfileBean I1;
            String str;
            if (i10 != 1) {
                arguments = MeshRouterWanIspSettingFragment.this.getArguments();
                I1 = MeshRouterWanIspSettingFragment.this.f77569s;
                str = MeshRouterWanIspDetailFragment.B;
            } else {
                arguments = MeshRouterWanIspSettingFragment.this.getArguments();
                I1 = MeshRouterWanIspSettingFragment.this.f77569s;
                str = MeshRouterWanIspDetailFragment.A;
            }
            return MeshRouterWanIspDetailFragment.z2(arguments, I1, str);
        }

        public int getItemCount() {
            return 2;
        }
    }

    private void K1() {
        MeshDslIspChooseFragment C3 = MeshDslIspChooseFragment.C3((String) null, this.f77569s, this.f77568r, true);
        C3.D3(new q(this));
        C3.show(getChildFragmentManager(), MeshDslIspChooseFragment.class.getName());
    }

    private void L1() {
        g.g(((ia) this.f28066b).f82637b).g();
        g.b(((ia) this.f28066b).f82641f);
    }

    private void M1() {
        ((ia) this.f28066b).f82643h.setAdapter(new a(this));
        ((ia) this.f28066b).f82643h.setCurrentItem(0, true);
        ((ia) this.f28066b).f82642g.setVisibility(8);
        d dVar = this.f77570t;
        if (dVar != null && dVar.c()) {
            this.f77570t.b();
        }
    }

    private void N1() {
        ((ia) this.f28066b).f82642g.setVisibility(8);
        ((ia) this.f28066b).f82643h.setVisibility(8);
        ((ia) this.f28066b).f82639d.setEnabled(false);
        ((ia) this.f28066b).f82638c.setContentText((int) R.string.onboarding_wan_isp_profile_empty);
    }

    private void O1() {
        if (this.f77569s == null) {
            N1();
            return;
        }
        ((ia) this.f28066b).f82642g.setVisibility(0);
        ((ia) this.f28066b).f82643h.setVisibility(0);
        ((ia) this.f28066b).f82638c.setContentText("isp".equals(this.f77569s.getType()) ? this.f77569s.getIspName() : getString(R.string.mp_ad_eco_mode_custom_content));
        if ("isp".equals(this.f77569s.getType())) {
            ((ia) this.f28066b).f82639d.setVisibility(0);
            P1();
            return;
        }
        ((ia) this.f28066b).f82639d.setVisibility(8);
        M1();
    }

    private void P1() {
        ((ia) this.f28066b).f82643h.setAdapter(new b(this));
        ((ia) this.f28066b).f82643h.setCurrentItem(0, true);
        ((ia) this.f28066b).f82642g.setVisibility(0);
        T t10 = this.f28066b;
        d dVar = new d(((ia) t10).f82642g, ((ia) t10).f82643h, new n());
        this.f77570t = dVar;
        dVar.a();
    }

    private boolean Q1() {
        return OnboardingStep.WAN_DIAL_STATUS_DETECT.equals(this.f77876p.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(DslIspProfileBean dslIspProfileBean) {
        if (this.f77569s == null || !Objects.equals(dslIspProfileBean.getType(), this.f77569s.getType()) || !Objects.equals(dslIspProfileBean.getIspName(), this.f77569s.getIspName())) {
            this.f77569s = dslIspProfileBean;
            ((v) this.f77872l).G0(dslIspProfileBean);
            O1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f77571u == null) {
            this.f77571u = new c();
        }
        if (!this.f77571u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshRouterWanIspSettingFragment", "lambda$initView$2", new Object[]{view}))) {
            K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f77571u == null) {
            this.f77571u = new c();
        }
        if (!this.f77571u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshRouterWanIspSettingFragment", "lambda$initView$3", new Object[]{view}))) {
            Y1();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void U1(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 1 ? R.string.advanced_ipv4 : R.string.advanced_ipv6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(Pair pair) {
        Boolean bool = Boolean.FALSE;
        boolean z10 = true;
        boolean z11 = !bool.equals(pair.first);
        boolean z12 = !bool.equals(pair.second);
        Button button = ((ia) this.f28066b).f82639d;
        if (!z11 || !z12) {
            z10 = false;
        }
        button.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(DslIspProfileBean dslIspProfileBean) {
        if (this.f77569s == null || !Objects.equals(dslIspProfileBean.getType(), this.f77569s.getType()) || !Objects.equals(dslIspProfileBean.getIspName(), this.f77569s.getIspName())) {
            this.f77569s = dslIspProfileBean;
            O1();
        }
    }

    @NonNull
    public static MeshRouterWanIspSettingFragment X1(Bundle bundle, List<DslIspProfileBean> list) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putParcelableArrayList(f77567v, (ArrayList) list);
        MeshRouterWanIspSettingFragment meshRouterWanIspSettingFragment = new MeshRouterWanIspSettingFragment();
        meshRouterWanIspSettingFragment.setArguments(bundle);
        return meshRouterWanIspSettingFragment;
    }

    private void Y1() {
        this.f77876p.b().setVlanBean(((v) this.f77872l).F());
        this.f77876p.b().setMacCloneBean(((v) this.f77872l).E());
        QsWanBean D = ((v) this.f77872l).D();
        if (D != null) {
            D.setIpv6(((v) this.f77872l).N());
        }
        this.f77876p.b().setWanBean(D);
        QsIspBean qsIspBean = new QsIspBean();
        qsIspBean.setType("isp");
        qsIspBean.setCountry(RegionCode.DE.getRegionCode());
        qsIspBean.setName(this.f77569s.getIspName());
        this.f77876p.b().setWanIspBean(qsIspBean);
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            if (Q1()) {
                this.f77875o.i3(true);
                this.f77877q.d();
                return;
            }
            this.f77877q.l();
        }
    }

    private void Z1() {
        int i10;
        TextView textView;
        if (this.f77876p.b().getMeshInfoBean() != null) {
            int tipType = this.f77876p.b().getMeshInfoBean().getTipType();
            if (tipType == 50) {
                textView = ((ia) this.f21616j).f82640e;
                i10 = R.string.quicksetup_ip_setting_unknown;
            } else if (tipType != 51) {
                textView = ((ia) this.f21616j).f82640e;
                i10 = R.string.quicksetup_ip_setting_we_need;
            } else {
                textView = ((ia) this.f21616j).f82640e;
                i10 = R.string.quicksetup_ip_setting_password_error;
            }
            textView.setText(getString(i10));
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: J1 */
    public ia q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ia.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        return false;
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ArrayList parcelableArrayList;
        DslIspProfileBean f10 = ((v) this.f77872l).P().f();
        if (f10 != null) {
            this.f77569s = f10;
        }
        Bundle arguments = getArguments();
        if (arguments != null && (parcelableArrayList = arguments.getParcelableArrayList(f77567v)) != null) {
            this.f77568r.addAll(parcelableArrayList);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((ia) this.f28066b).f82637b.setOnClickListener(new l(this));
        ((ia) this.f28066b).f82639d.setOnClickListener(new m(this));
        O1();
        Z1();
        L1();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((v) this.f77872l).O().j(this, new o(this));
        ((v) this.f77872l).P().j(getViewLifecycleOwner(), new p(this));
    }
}
