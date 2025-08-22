package com.tplink.apps.feature.ecomode.general.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralCardViewModel;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import j7.p;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class EcoModeGeneralCardFragment extends q1<p> {

    /* renamed from: q  reason: collision with root package name */
    private static final String f31104q = "com.tplink.apps.feature.ecomode.general.view.EcoModeGeneralCardFragment";

    /* renamed from: o  reason: collision with root package name */
    private EcoModeGeneralCardViewModel f31105o;

    /* renamed from: p  reason: collision with root package name */
    private c f31106p;

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        if (this.f31106p == null) {
            this.f31106p = new c();
        }
        if (!this.f31106p.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGeneralCardFragment", "lambda$initView$1", new Object[]{view}))) {
            x1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f31106p == null) {
            this.f31106p = new c();
        }
        if (!this.f31106p.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGeneralCardFragment", "lambda$initView$2", new Object[]{view}))) {
            x1();
        }
    }

    private void C1() {
        f0 u10 = getParentFragmentManager().u();
        Fragment s02 = getParentFragmentManager().s0(f31104q);
        if (s02 != null) {
            u10.B(s02);
        }
        u10.r();
    }

    /* access modifiers changed from: private */
    public void D1(String str) {
        TPUnderlineButton tPUnderlineButton;
        int i10;
        TextView textView;
        int i11;
        if (str != null) {
            if ("band24_off".equals(str)) {
                ((p) this.f28066b).f33481d.setText(c.h.mp_ad_wifi_schedule_dashboard_title);
                ((p) this.f28066b).f33483f.setVisibility(0);
                textView = ((p) this.f28066b).f33483f;
                i11 = c.h.mp_ad_wifi_schedule_dashboard_note;
            } else if ("band24_on".equals(str)) {
                ((p) this.f28066b).f33481d.setText(c.h.mp_ad_wifi_schedule_dashboard_24_on_title);
                ((p) this.f28066b).f33483f.setVisibility(0);
                textView = ((p) this.f28066b).f33483f;
                i11 = c.h.mp_ad_wifi_schedule_dashboard_24_on_note;
            } else {
                ((p) this.f28066b).f33481d.setText(c.h.mp_ad_eco_mode_dashboard_tip);
                ((p) this.f28066b).f33483f.setVisibility(8);
                tPUnderlineButton = ((p) this.f28066b).f33482e;
                i10 = c.h.mp_ad_eco_mode_turn_off;
                tPUnderlineButton.setText(i10);
            }
            textView.setText(i11);
            tPUnderlineButton = ((p) this.f28066b).f33482e;
            i10 = c.h.mp_ad_wifi_schedule_turn_off;
            tPUnderlineButton.setText(i10);
        }
    }

    private void x1() {
        O0(EcoModeGeneralActivity.class);
        Y0("CategoryNetwork", "ActionClick", "ecoMode");
    }

    private void y1() {
        ((p) this.f28066b).f33480c.setOnClickListener(new z(this));
        ((p) this.f28066b).f33482e.setOnClickListener(new a0(this));
        if (g.q(((p) this.f28066b).getRoot().getContext())) {
            ((p) this.f28066b).getRoot().setClickable(false);
            g.g(((p) this.f28066b).f33482e).g();
            return;
        }
        ((p) this.f28066b).getRoot().setOnClickListener(new b0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(View view) {
        if (this.f31106p == null) {
            this.f31106p = new sb.c();
        }
        if (!this.f31106p.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGeneralCardFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f31105o.h(false);
            C1();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f31105o = (EcoModeGeneralCardViewModel) new w0(requireActivity()).a(EcoModeGeneralCardViewModel.class);
        y1();
        this.f31105o.g().j(getViewLifecycleOwner(), new y(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: w1 */
    public p q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p.d(layoutInflater, viewGroup, false);
    }
}
