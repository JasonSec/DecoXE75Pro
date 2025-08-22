package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.setfap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.v;
import gk.fb;
import java.util.List;
import sb.c;
import sb.d;

public class MeshFastSwitchReplaceErrorFragment extends MeshOnboardingBaseFragment<fb, v> {

    /* renamed from: r  reason: collision with root package name */
    private DiscoveredDeviceAliasBean f78178r;

    /* renamed from: s  reason: collision with root package name */
    private c f78179s;

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f78179s == null) {
            this.f78179s = new c();
        }
        if (!this.f78179s.b(d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/setfap/MeshFastSwitchReplaceErrorFragment", "lambda$initView$0", new Object[]{view})) && this.f77877q != null) {
            this.f77876p.b().setDeviceAliasList((List<DiscoveredDeviceAliasBean>) null);
            this.f77876p.b().setNewFap((DiscoveredDeviceAliasBean) null);
            this.f77877q.Z(this.f77876p);
            b bVar = new b();
            bVar.l(bVar.m() - 4, OnboardingStep.FAST_SWITCH_RESTART);
            this.f77877q.G(bVar);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f78179s == null) {
            this.f78179s = new c();
        }
        if (!this.f78179s.b(d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/setfap/MeshFastSwitchReplaceErrorFragment", "lambda$initView$1", new Object[]{view}))) {
            p();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I1() {
        return g.s((String) ((fb) this.f21616j).f81863e.getText(), (String) ((fb) this.f21616j).f81862d.getText());
    }

    @NonNull
    public static MeshFastSwitchReplaceErrorFragment J1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchReplaceErrorFragment meshFastSwitchReplaceErrorFragment = new MeshFastSwitchReplaceErrorFragment();
        meshFastSwitchReplaceErrorFragment.setArguments(bundle);
        return meshFastSwitchReplaceErrorFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public fb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return fb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.T0;
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f78178r = this.f77876p.b().getNewFap();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((fb) this.f21616j).f81871m.f22378b);
        ((fb) this.f21616j).f81871m.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((fb) this.f21616j).f81871m.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((fb) this.f21616j).f81870l.setText(R.string.fast_switch_cannot_replace_title);
        ((fb) this.f21616j).f81860b.setText(R.string.fast_switch_cannot_replace_description);
        ((fb) this.f21616j).f81861c.setImageResource(OnboardingDeviceModel.fromModelOrDefault(this.f78178r.getDeviceModel()).getCategoryImageResource(this.f78178r.getDeviceColor()));
        ((fb) this.f21616j).f81863e.setText(this.f78178r.getDeviceModel());
        ((fb) this.f21616j).f81862d.setText(getString(R.string.message_new_device_content_mac, this.f78178r.getMac()));
        ((fb) this.f21616j).f81864f.setVisibility(8);
        ((fb) this.f21616j).f81869k.setVisibility(8);
        ((fb) this.f21616j).f81866h.setVisibility(8);
        ((fb) this.f21616j).f81867i.setText(R.string.fast_switch_change_another_deco);
        ((fb) this.f21616j).f81867i.setOnClickListener(new m(this));
        ((fb) this.f21616j).f81865g.setVisibility(0);
        ((fb) this.f21616j).f81865g.setOnClickListener(new n(this));
        g.g(((fb) this.f21616j).f81868j).r(new o(this));
        T t10 = this.f21616j;
        g.x(((fb) t10).f81871m.f22378b, ((fb) t10).f81870l);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
