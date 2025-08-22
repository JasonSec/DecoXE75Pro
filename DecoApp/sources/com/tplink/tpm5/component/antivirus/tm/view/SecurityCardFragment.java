package com.tplink.tpm5.component.antivirus.tm.view;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.HistoryInfoBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingModulesStatusBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.SettingInfoResult;
import com.tplink.tpm5.component.antivirus.tm.viewmodel.k;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.scaffold.view.CardViewFragment;
import gk.bd;
import java.util.List;
import sb.c;
import sb.d;

public class SecurityCardFragment extends CardViewFragment<bd> {

    /* renamed from: m  reason: collision with root package name */
    private k f59966m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f59967n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f59968o;

    /* renamed from: p  reason: collision with root package name */
    private c f59969p;

    private void A1() {
        View.OnClickListener onClickListener;
        View view;
        if (g.q(requireContext())) {
            view = ((bd) this.f74768l).f80749b;
            onClickListener = new a(this);
        } else {
            view = ((bd) this.f74768l).f80757j;
            onClickListener = new b(this);
        }
        view.setOnClickListener(onClickListener);
        ((bd) this.f74768l).f80762o.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f59969p == null) {
            this.f59969p = new c();
        }
        if (!this.f59969p.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityCardFragment", "lambda$initAntivirusView$2", new Object[]{view}))) {
            sk.c.k().v("CategoryNetwork", "ActionClick", this.f59966m.w() ? a.c.G4 : a.c.N3);
            O0(SecurityDetailActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f59969p == null) {
            this.f59969p = new c();
        }
        if (!this.f59969p.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityCardFragment", "lambda$initAntivirusView$3", new Object[]{view}))) {
            sk.c.k().v("CategoryNetwork", "ActionClick", this.f59966m.w() ? a.c.G4 : a.c.N3);
            O0(SecurityDetailActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(View view) {
        if (this.f59969p == null) {
            this.f59969p = new c();
        }
        if (!this.f59969p.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityCardFragment", "lambda$initAntivirusView$4", new Object[]{view}))) {
            this.f59966m.H(true, true, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(Boolean bool) {
        if (bool != null) {
            ((bd) this.f74768l).f80762o.O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String F1() {
        return g.s(((bd) this.f74768l).f80761n.getText().toString(), ((bd) this.f74768l).f80760m.getText().toString(), ((bd) this.f74768l).f80755h.getText().toString(), ((bd) this.f74768l).f80754g.getText().toString(), ((bd) this.f74768l).f80753f.getText().toString(), ((bd) this.f74768l).f80752e.getText().toString(), ((bd) this.f74768l).f80751d.getText().toString(), ((bd) this.f74768l).f80750c.getText().toString());
    }

    /* access modifiers changed from: private */
    public void G1(List<HistoryInfoBean> list) {
        boolean z10 = list == null || list.isEmpty();
        this.f59968o = z10;
        if (z10) {
            ((bd) this.f74768l).f80763p.setVisibility(8);
            if (this.f59967n) {
                ((bd) this.f74768l).f80758k.setVisibility(0);
            } else {
                ((bd) this.f74768l).f80758k.setVisibility(8);
            }
        } else {
            if (!this.f59967n) {
                ((bd) this.f74768l).f80763p.setVisibility(0);
            }
            ((bd) this.f74768l).f80758k.setVisibility(0);
            I1(list);
        }
    }

    /* access modifiers changed from: private */
    public void H1(SettingInfoResult settingInfoResult) {
        SettingModulesStatusBean modulesStatus;
        if (settingInfoResult != null && (modulesStatus = settingInfoResult.getModulesStatus()) != null) {
            EnumTMPSecurityModuleStatus maliciousSitesBlocking = modulesStatus.getMaliciousSitesBlocking();
            EnumTMPSecurityModuleStatus intrusionPreventionSystem = modulesStatus.getIntrusionPreventionSystem();
            EnumTMPSecurityModuleStatus infectedDevicePreventionBlocking = modulesStatus.getInfectedDevicePreventionBlocking();
            EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus = EnumTMPSecurityModuleStatus.ENABLE;
            boolean equals = maliciousSitesBlocking.equals(enumTMPSecurityModuleStatus);
            boolean equals2 = intrusionPreventionSystem.equals(enumTMPSecurityModuleStatus);
            boolean equals3 = infectedDevicePreventionBlocking.equals(enumTMPSecurityModuleStatus);
            ((bd) this.f74768l).f80755h.setEnabled(equals);
            ((bd) this.f74768l).f80754g.setEnabled(equals);
            TextView textView = ((bd) this.f74768l).f80754g;
            int i10 = R.string.common_enabled;
            textView.setText(equals ? R.string.common_enabled : R.string.common_disabled);
            ((bd) this.f74768l).f80755h.setCompoundDrawablesRelativeWithIntrinsicBounds(equals ? R.mipmap.ic_card_malicious_content_nor : R.mipmap.ic_card_malicious_content_dis, 0, 0, 0);
            ((bd) this.f74768l).f80753f.setEnabled(equals2);
            ((bd) this.f74768l).f80752e.setEnabled(equals2);
            ((bd) this.f74768l).f80752e.setText(equals2 ? R.string.common_enabled : R.string.common_disabled);
            ((bd) this.f74768l).f80753f.setCompoundDrawablesRelativeWithIntrinsicBounds(equals2 ? R.mipmap.ic_card_intrusion_prevention_nor : R.mipmap.ic_card_intrusion_prevention_dis, 0, 0, 0);
            ((bd) this.f74768l).f80751d.setEnabled(equals3);
            ((bd) this.f74768l).f80750c.setEnabled(equals3);
            TextView textView2 = ((bd) this.f74768l).f80750c;
            if (!equals3) {
                i10 = R.string.common_disabled;
            }
            textView2.setText(i10);
            ((bd) this.f74768l).f80751d.setCompoundDrawablesRelativeWithIntrinsicBounds(equals3 ? R.mipmap.ic_card_infected_devices_nor : R.mipmap.ic_card_infected_devices_dis, 0, 0, 0);
            boolean z10 = !equals && !equals2 && !equals3;
            this.f59967n = z10;
            if (z10) {
                ((bd) this.f74768l).f80760m.setText(R.string.network_security_at_risk);
                ((bd) this.f74768l).f80760m.setTextColor(ContextCompat.getColor(requireContext(), R.color.tpds_gray_dark));
                ((bd) this.f74768l).f80760m.setTextColorResourceHighContrast(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), R.color.security_card_text_color)));
                ((bd) this.f74768l).f80760m.setBackgroundResource(R.mipmap.ic_security_at_risk_bg);
                ((bd) this.f74768l).f80762o.setVisibility(0);
                ((bd) this.f74768l).f80756i.setVisibility(0);
                ((bd) this.f74768l).f80758k.setVisibility(0);
                ((bd) this.f74768l).f80759l.setVisibility(0);
                ((bd) this.f74768l).f80763p.setVisibility(8);
                return;
            }
            ((bd) this.f74768l).f80760m.setTextColor(ContextCompat.getColor(requireContext(), R.color.security_protect_days_enable));
            ((bd) this.f74768l).f80760m.setText(com.tplink.tpm5.util.spannable.d.H().k(getContext(), R.string.home_care_days_unit, String.valueOf(settingInfoResult.getProtectedDays()), "sans-serif-medium", (int) (AccessibilityManager.f58274a.g() * 28.0f)));
            ((bd) this.f74768l).f80760m.setTextColorResourceHighContrast(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), R.color.security_protect_days_enable_high_contrast)));
            ((bd) this.f74768l).f80760m.setBackgroundResource(R.mipmap.ic_security_protect_bg);
            if (this.f59968o) {
                ((bd) this.f74768l).f80758k.setVisibility(8);
            } else {
                ((bd) this.f74768l).f80758k.setVisibility(0);
            }
            ((bd) this.f74768l).f80759l.setVisibility(8);
            ((bd) this.f74768l).f80762o.setVisibility(8);
            ((bd) this.f74768l).f80756i.setVisibility(8);
        }
    }

    private void I1(List<HistoryInfoBean> list) {
        ((bd) this.f74768l).f80763p.removeAllViews();
        int min = Math.min(list.size(), 20);
        for (int i10 = 0; i10 < min; i10++) {
            View inflate = getLayoutInflater().inflate(R.layout.layout_security_message, ((bd) this.f74768l).f80763p, false);
            ((TextView) inflate.findViewById(R.id.message_tv)).setText(this.f59966m.o(list.get(i10)));
            ((bd) this.f74768l).f80763p.addView(inflate);
        }
        if (min > 1) {
            ((bd) this.f74768l).f80763p.setFlipInterval(3000);
            ((bd) this.f74768l).f80763p.startFlipping();
        }
    }

    private void z1() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.H(((bd) this.f74768l).getRoot());
        cVar.L(((bd) this.f74768l).f80755h.getId(), 7, ((bd) this.f74768l).getRoot().getId(), 7, com.tplink.libtputility.platform.a.b(requireContext(), 16.0f));
        cVar.L(((bd) this.f74768l).f80754g.getId(), 3, ((bd) this.f74768l).f80755h.getId(), 4, 0);
        cVar.L(((bd) this.f74768l).f80754g.getId(), 6, ((bd) this.f74768l).f80755h.getId(), 6, com.tplink.libtputility.platform.a.b(requireContext(), 24.0f));
        cVar.L(((bd) this.f74768l).f80754g.getId(), 4, ((bd) this.f74768l).f80753f.getId(), 3, com.tplink.libtputility.platform.a.b(requireContext(), 20.0f));
        cVar.L(((bd) this.f74768l).f80753f.getId(), 3, ((bd) this.f74768l).f80754g.getId(), 4, com.tplink.libtputility.platform.a.b(requireContext(), 20.0f));
        cVar.L(((bd) this.f74768l).f80753f.getId(), 7, ((bd) this.f74768l).getRoot().getId(), 7, com.tplink.libtputility.platform.a.b(requireContext(), 16.0f));
        cVar.L(((bd) this.f74768l).f80752e.getId(), 6, ((bd) this.f74768l).f80753f.getId(), 6, com.tplink.libtputility.platform.a.b(requireContext(), 24.0f));
        cVar.L(((bd) this.f74768l).f80752e.getId(), 3, ((bd) this.f74768l).f80753f.getId(), 4, 0);
        cVar.L(((bd) this.f74768l).f80752e.getId(), 4, ((bd) this.f74768l).f80751d.getId(), 3, com.tplink.libtputility.platform.a.b(requireContext(), 20.0f));
        cVar.L(((bd) this.f74768l).f80751d.getId(), 7, ((bd) this.f74768l).getRoot().getId(), 7, com.tplink.libtputility.platform.a.b(requireContext(), 16.0f));
        cVar.K(((bd) this.f74768l).f80751d.getId(), 3, ((bd) this.f74768l).f80752e.getId(), 4);
        cVar.L(((bd) this.f74768l).f80750c.getId(), 3, ((bd) this.f74768l).f80751d.getId(), 4, 0);
        cVar.L(((bd) this.f74768l).f80750c.getId(), 6, ((bd) this.f74768l).f80751d.getId(), 6, com.tplink.libtputility.platform.a.b(requireContext(), 24.0f));
        cVar.L(((bd) this.f74768l).f80758k.getId(), 3, ((bd) this.f74768l).f80750c.getId(), 4, com.tplink.libtputility.platform.a.b(requireContext(), 16.0f));
        cVar.f1(((bd) this.f74768l).f80754g.getId(), 0.0f);
        cVar.f1(((bd) this.f74768l).f80752e.getId(), 0.0f);
        cVar.f1(((bd) this.f74768l).f80750c.getId(), 0.0f);
        cVar.r(((bd) this.f74768l).getRoot());
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        this.f59966m.v();
        this.f59966m.r();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f59966m = (k) new w0((a1) this, (w0.b) new i((Fragment) this)).a(k.class);
        A1();
        this.f59966m.p().j(getViewLifecycleOwner(), new d(this));
        this.f59966m.u().j(getViewLifecycleOwner(), new e(this));
        this.f59966m.s().j(getViewLifecycleOwner(), new f(this));
        g.g(((bd) this.f74768l).f80749b).g().r(new g(this));
        if (g.E(requireContext())) {
            z1();
        }
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.f59966m.t(0);
    }

    /* access modifiers changed from: protected */
    /* renamed from: y1 */
    public bd o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return bd.d(layoutInflater, viewGroup, true);
    }
}
