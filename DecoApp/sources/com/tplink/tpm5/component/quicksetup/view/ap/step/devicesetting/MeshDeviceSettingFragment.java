package com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.FapDeviceLocationAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.LocationAnalysisBean;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.adapter.h0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.nb;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class MeshDeviceSettingFragment extends MeshOnboardingBaseFragment<nb, a> {

    /* renamed from: r  reason: collision with root package name */
    private QsNickNameBean f76770r;

    /* renamed from: s  reason: collision with root package name */
    private h0 f76771s;

    /* renamed from: t  reason: collision with root package name */
    private c f76772t;

    private void I1() {
        if (this.f77877q != null) {
            this.f77876p.b().setNickNameBean(this.f76770r);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
        Q1(this.f76770r.getNickname(), this.f76770r.getCustomNickname());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f76772t == null) {
            this.f76772t = new c();
        }
        if (!this.f76772t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicesetting/MeshDeviceSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            com.tplink.tpm5.component.quicksetup.bean.d dVar = (com.tplink.tpm5.component.quicksetup.bean.d) view.getTag();
            if (dVar.a() != R.string.location_custom) {
                this.f76770r.setNickname(dVar.b());
                this.f76770r.setCustomNickname((String) null);
            } else if (dVar.b() == null || dVar.b().isEmpty()) {
                P1(dVar);
                return;
            } else {
                this.f76770r.setNickname("custom");
                this.f76770r.setCustomNickname(dVar.b());
            }
            ((nb) this.f21616j).f83888b.setEnabled(true);
            ((nb) this.f21616j).f83888b.setAlpha(1.0f);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f76772t == null) {
            this.f76772t = new c();
        }
        if (!this.f76772t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicesetting/MeshDeviceSettingFragment", "lambda$initView$2", new Object[]{view}))) {
            P1((com.tplink.tpm5.component.quicksetup.bean.d) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f76772t == null) {
            this.f76772t = new c();
        }
        if (!this.f76772t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicesetting/MeshDeviceSettingFragment", "lambda$initView$3", new Object[]{view}))) {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view, List list) {
        this.f76771s.q(list, this.f76770r);
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).post(new c(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(String str) {
        this.f76770r.setNickname("custom");
        this.f76770r.setCustomNickname(str);
        this.f76771s.p(str);
        ((nb) this.f21616j).f83888b.setEnabled(true);
        ((nb) this.f21616j).f83888b.setAlpha(1.0f);
    }

    @NonNull
    public static MeshDeviceSettingFragment O1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshDeviceSettingFragment meshDeviceSettingFragment = new MeshDeviceSettingFragment();
        meshDeviceSettingFragment.setArguments(bundle);
        return meshDeviceSettingFragment;
    }

    private void P1(@NonNull com.tplink.tpm5.component.quicksetup.bean.d dVar) {
        MeshCustomLocationFragment B3 = MeshCustomLocationFragment.B3(dVar.b());
        B3.C3(new d(this));
        B3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }

    private void Q1(String str, String str2) {
        sk.c.k().v(a.b.f59268c, "ActionSetNickname", rd.b.a().z(new FapDeviceLocationAnalysisBean(new LocationAnalysisBean(this.f77876p.b().getRealDeviceModel(), this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getHardwareVer(), new LocationAnalysisBean.NicknameBean(str, str2)))));
    }

    /* access modifiers changed from: protected */
    /* renamed from: H1 */
    public nb q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return nb.d(layoutInflater, viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        postponeEnterTransition();
        this.f77875o.o0().j(getViewLifecycleOwner(), new e(this, view));
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return com.tplink.tpm5.component.quicksetup.viewmodel.common.a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f76770r = this.f77876p.b().getNickNameBean();
        this.f77875o.f1(this.f77873m.isOutdoor(), this.f77875o.A0() != null && this.f77875o.A0().isLocationCustomSupport());
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((nb) this.f21616j).f83893g.f22378b);
        ((nb) this.f21616j).f83893g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((nb) this.f21616j).f83893g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        h0 h0Var = new h0(new ArrayList(), this.f76770r);
        this.f76771s = h0Var;
        h0Var.n(new f(this));
        this.f76771s.m(new g(this));
        this.f76771s.setHasStableIds(true);
        ((nb) this.f21616j).f83890d.setAdapter(this.f76771s);
        ((nb) this.f21616j).f83890d.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((nb) this.f21616j).f83888b.setOnClickListener(new h(this));
        if (this.f76770r.getNickname() == null || this.f76770r.getNickname().isEmpty()) {
            ((nb) this.f21616j).f83888b.setEnabled(false);
            ((nb) this.f21616j).f83888b.setAlpha(0.4f);
        }
        T t10 = this.f21616j;
        g.x(((nb) t10).f83893g.f22378b, ((nb) t10).f83892f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
