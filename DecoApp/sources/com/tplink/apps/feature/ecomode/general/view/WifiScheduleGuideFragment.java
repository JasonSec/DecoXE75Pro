package com.tplink.apps.feature.ecomode.general.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import b7.b;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.widget.a;
import com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import j7.y;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class WifiScheduleGuideFragment extends v1<y> {

    /* renamed from: s  reason: collision with root package name */
    private static final int f31129s = 3;

    /* renamed from: t  reason: collision with root package name */
    private static final int f31130t = 4;

    /* renamed from: o  reason: collision with root package name */
    private EcoModeGeneralViewModel f31131o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f31132p = false;

    /* renamed from: q  reason: collision with root package name */
    private int f31133q = 3;

    /* renamed from: r  reason: collision with root package name */
    private c f31134r;

    private void H1() {
        if (((y) this.f28066b).f33618b.getVisibility() == 0) {
            ((y) this.f28066b).f33618b.setVisibility(8);
        } else {
            ((y) this.f28066b).f33625i.setVisibility(8);
            ((y) this.f28066b).f33618b.setVisibility(0);
            int intValue = this.f31131o.C().getTimeBegin().intValue() / 60;
            int intValue2 = this.f31131o.C().getTimeBegin().intValue() % 60;
            if (this.f31132p) {
                ((y) this.f28066b).f33618b.setTimeFor24(intValue, intValue2, 0);
            } else if (intValue < 12) {
                ((y) this.f28066b).f33618b.setTimeFor12(intValue, intValue2, 0, true);
            } else if (intValue == 12) {
                ((y) this.f28066b).f33618b.setTimeFor12(intValue, intValue2, 0, false);
            } else {
                ((y) this.f28066b).f33618b.setTimeFor12(intValue - 12, intValue2, 0, false);
            }
        }
        ((y) this.f28066b).f33618b.setOnTimeSelectedListener(new l2(this));
    }

    private void I1() {
        if (((y) this.f28066b).f33625i.getVisibility() == 0) {
            ((y) this.f28066b).f33625i.setVisibility(8);
            ((y) this.f28066b).f33626j.K(false);
        } else {
            ((y) this.f28066b).f33618b.setVisibility(8);
            ((y) this.f28066b).f33625i.setVisibility(0);
            ((y) this.f28066b).f33626j.K(true);
            int intValue = this.f31131o.C().getTimeEnd().intValue() / 60;
            int intValue2 = this.f31131o.C().getTimeEnd().intValue() % 60;
            if (this.f31132p) {
                ((y) this.f28066b).f33625i.setTimeFor24(intValue, intValue2, 0);
            } else if (intValue < 12) {
                ((y) this.f28066b).f33625i.setTimeFor12(intValue, intValue2, 0, true);
            } else {
                TPTimePickerView tPTimePickerView = ((y) this.f28066b).f33625i;
                if (intValue != 12) {
                    intValue -= 12;
                }
                tPTimePickerView.setTimeFor12(intValue, intValue2, 0, false);
            }
        }
        ((y) this.f28066b).f33625i.setOnTimeSelectedListener(new o2(this));
    }

    private void K1(boolean z10) {
        this.f31131o.C().setHasSetWifiSchedule(Boolean.valueOf(z10));
        this.f31131o.C().setEnable(Boolean.valueOf(z10));
        if (this.f31131o.C().getEnableBand24() == null) {
            this.f31131o.C().setEnableBand24(Boolean.FALSE);
        }
        this.f31131o.W(2);
    }

    private void L1() {
        if ((getParentFragment() instanceof EcoGeneralGuideSheetFragment) && getParentFragment().isAdded()) {
            EcoGeneralGuideSheetFragment ecoGeneralGuideSheetFragment = (EcoGeneralGuideSheetFragment) getParentFragment();
            ecoGeneralGuideSheetFragment.L3(c.f.mp_svg_nav_arrow_start);
            ecoGeneralGuideSheetFragment.K3(c.k.talkback_back);
            ecoGeneralGuideSheetFragment.G3(true);
        }
        ((y) this.f28066b).f33634r.setOnClickListener(new s2(this));
        ((y) this.f28066b).f33633q.setOnClickListener(new t2(this));
        ((y) this.f28066b).f33619c.setOnClickListener(new u2(this));
        ((y) this.f28066b).f33626j.setOnClickListener(new v2(this));
        ((y) this.f28066b).f33621e.setOnClickListener(new w2(this));
        this.f31131o.C().setEnableBand24(Boolean.valueOf(this.f31131o.G()));
        ((y) this.f28066b).f33628l.setActionChecked(this.f31131o.G());
        ((y) this.f28066b).f33628l.setActionCheckedChangeListener(new x2(this));
        a2();
        g2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(boolean z10, int i10, int i11, int i12, boolean z11) {
        TPTwoLineItemView tPTwoLineItemView;
        String y10;
        if (z10) {
            this.f31131o.C().setTimeBegin(Integer.valueOf((((y) this.f28066b).f33618b.getSelectedHour() * 60) + ((y) this.f28066b).f33618b.getSelectedMinute()));
            tPTwoLineItemView = ((y) this.f28066b).f33619c;
            y10 = b.u(this.f31131o.C().getTimeBegin().intValue());
        } else {
            int selectedHour = ((y) this.f28066b).f33618b.getSelectedHour() % 12;
            if (!z11) {
                selectedHour += 12;
            }
            this.f31131o.C().setTimeBegin(Integer.valueOf((selectedHour * 60) + ((y) this.f28066b).f33618b.getSelectedMinute()));
            tPTwoLineItemView = ((y) this.f28066b).f33619c;
            y10 = b.y(this.f31131o.C().getTimeBegin().intValue());
        }
        tPTwoLineItemView.setContentText(y10);
        e2();
        f2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(boolean z10, int i10, int i11, int i12, boolean z11) {
        if (z10) {
            this.f31131o.C().setTimeEnd(Integer.valueOf((((y) this.f28066b).f33625i.getSelectedHour() * 60) + ((y) this.f28066b).f33625i.getSelectedMinute()));
        } else {
            int selectedHour = ((y) this.f28066b).f33625i.getSelectedHour() % 12;
            if (!z11) {
                selectedHour += 12;
            }
            this.f31131o.C().setTimeEnd(Integer.valueOf((selectedHour * 60) + ((y) this.f28066b).f33625i.getSelectedMinute()));
        }
        e2();
        f2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f31134r == null) {
            this.f31134r = new sb.c();
        }
        if (!this.f31134r.b(d.b("com/tplink/apps/feature/ecomode/general/view/WifiScheduleGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            b2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        if (this.f31134r == null) {
            this.f31134r = new sb.c();
        }
        if (!this.f31134r.b(d.b("com/tplink/apps/feature/ecomode/general/view/WifiScheduleGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            K1(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f31134r == null) {
            this.f31134r = new sb.c();
        }
        if (!this.f31134r.b(d.b("com/tplink/apps/feature/ecomode/general/view/WifiScheduleGuideFragment", "lambda$initView$3", new Object[]{view}))) {
            H1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f31134r == null) {
            this.f31134r = new sb.c();
        }
        if (!this.f31134r.b(d.b("com/tplink/apps/feature/ecomode/general/view/WifiScheduleGuideFragment", "lambda$initView$4", new Object[]{view}))) {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f31134r == null) {
            this.f31134r = new sb.c();
        }
        if (!this.f31134r.b(d.b("com/tplink/apps/feature/ecomode/general/view/WifiScheduleGuideFragment", "lambda$initView$5", new Object[]{view}))) {
            c2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.f31131o.C().setEnableBand24(Boolean.valueOf(z10));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String U1() {
        return getString(((y) this.f28066b).f33625i.getVisibility() == 0 ? c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details : c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String V1() {
        if (((y) this.f28066b).f33618b.getVisibility() == 0) {
            return g.s(((y) this.f28066b).f33619c.getTitle().getText().toString(), ((y) this.f28066b).f33619c.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_expanded));
        }
        return g.s(((y) this.f28066b).f33619c.getTitle().getText().toString(), ((y) this.f28066b).f33619c.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W1() {
        return getString(((y) this.f28066b).f33618b.getVisibility() == 0 ? c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details : c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X1() {
        if (((y) this.f28066b).f33625i.getVisibility() == 0) {
            return g.s(((y) this.f28066b).f33626j.getTitle().getText().toString(), ((y) this.f28066b).f33626j.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_expanded));
        }
        return g.s(((y) this.f28066b).f33626j.getTitle().getText().toString(), ((y) this.f28066b).f33626j.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(DialogInterface dialogInterface, int i10) {
        K1(true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(Boolean bool) {
        this.f31131o.W(0);
    }

    private void a2() {
        g.g(((y) this.f28066b).f33619c).r(new k2(this)).h(new p2(this));
        g.g(((y) this.f28066b).f33626j).r(new q2(this)).h(new r2(this));
    }

    private void b2() {
        this.f31133q = 4;
        if (this.f31131o.C().getEnableBand24() == null) {
            this.f31131o.C().setEnableBand24(Boolean.FALSE);
        }
        if (this.f31131o.C().getTimeBegin() == null) {
            this.f31131o.C().setTimeBegin(0);
        }
        if (this.f31131o.C().getTimeEnd() == null) {
            this.f31131o.C().setTimeEnd(420);
        }
        ((y) this.f28066b).f33619c.setContentText(this.f31132p ? b.u(this.f31131o.C().getTimeBegin().intValue()) : b.y(this.f31131o.C().getTimeBegin().intValue()));
        e2();
        f2();
        g2();
    }

    private void c2() {
        x2.b bVar = new x2.b(requireContext());
        if (!((y) this.f28066b).f33628l.I()) {
            bVar.m(c.h.mp_ad_wifi_schedule_turn_on_tip).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_continue_anyway, new n2(this)).O();
        } else {
            K1(true);
        }
    }

    private void e2() {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        if (this.f31131o.C().getTimeBegin().intValue() < this.f31131o.C().getTimeEnd().intValue()) {
            tPTwoLineItemView = ((y) this.f28066b).f33626j;
            str = this.f31132p ? b.u(this.f31131o.C().getTimeEnd().intValue()) : b.y(this.f31131o.C().getTimeEnd().intValue());
        } else {
            tPTwoLineItemView = ((y) this.f28066b).f33626j;
            Object[] objArr = new Object[2];
            objArr[0] = this.f31132p ? b.u(this.f31131o.C().getTimeEnd().intValue()) : b.y(this.f31131o.C().getTimeEnd().intValue());
            objArr[1] = "(" + getString(c.h.mp_ad_led_next_day) + ")";
            str = String.format(a.f31077a, objArr);
        }
        tPTwoLineItemView.setContentText(str);
    }

    private void f2() {
        String str;
        TextView textView;
        String str2;
        String str3;
        if (this.f31132p) {
            textView = ((y) this.f28066b).f33627k;
            int i10 = c.h.mp_ad_wifi_schedule_tip;
            Object[] objArr = new Object[2];
            objArr[0] = b.u(this.f31131o.C().getTimeBegin().intValue());
            if (this.f31131o.C().getTimeBegin().intValue() < this.f31131o.C().getTimeEnd().intValue()) {
                str3 = b.u(this.f31131o.C().getTimeEnd().intValue());
            } else {
                str3 = String.format(a.f31077a, new Object[]{b.u(this.f31131o.C().getTimeEnd().intValue()), "(" + getString(c.h.mp_ad_led_next_day) + ")"});
            }
            objArr[1] = str3;
            str = getString(i10, objArr);
        } else {
            textView = ((y) this.f28066b).f33627k;
            int i11 = c.h.mp_ad_wifi_schedule_tip;
            Object[] objArr2 = new Object[2];
            objArr2[0] = b.y(this.f31131o.C().getTimeBegin().intValue());
            if (this.f31131o.C().getTimeBegin().intValue() < this.f31131o.C().getTimeEnd().intValue()) {
                str2 = b.y(this.f31131o.C().getTimeEnd().intValue());
            } else {
                str2 = String.format(a.f31077a, new Object[]{b.y(this.f31131o.C().getTimeEnd().intValue()), "(" + getString(c.h.mp_ad_led_next_day) + ")"});
            }
            objArr2[1] = str2;
            str = getString(i11, objArr2);
        }
        textView.setText(str);
    }

    private void g2() {
        if (this.f31133q == 3) {
            if ((getParentFragment() instanceof EcoGeneralGuideSheetFragment) && getParentFragment().isAdded()) {
                EcoGeneralGuideSheetFragment ecoGeneralGuideSheetFragment = (EcoGeneralGuideSheetFragment) getParentFragment();
                ecoGeneralGuideSheetFragment.H3(false);
                ecoGeneralGuideSheetFragment.G3(true);
                ecoGeneralGuideSheetFragment.L3(c.f.mp_svg_nav_arrow_start);
                ecoGeneralGuideSheetFragment.K3(c.k.talkback_back);
                ecoGeneralGuideSheetFragment.I3(c.k.common_skip);
            }
            ((y) this.f28066b).f33624h.setText(c.h.mp_ad_wifi_schedule_turn_off_when_idle);
            ((y) this.f28066b).f33620d.setVisibility(0);
            ((y) this.f28066b).f33622f.setVisibility(8);
            return;
        }
        if ((getParentFragment() instanceof EcoGeneralGuideSheetFragment) && getParentFragment().isAdded()) {
            EcoGeneralGuideSheetFragment ecoGeneralGuideSheetFragment2 = (EcoGeneralGuideSheetFragment) getParentFragment();
            ecoGeneralGuideSheetFragment2.H3(true);
            ecoGeneralGuideSheetFragment2.L3(c.f.mp_svg_nav_arrow_start);
            ecoGeneralGuideSheetFragment2.K3(c.k.talkback_back);
            ecoGeneralGuideSheetFragment2.J3((String) null);
        }
        ((y) this.f28066b).f33624h.setText(c.h.mp_ad_wifi_schedule_off_time);
        ((y) this.f28066b).f33620d.setVisibility(8);
        ((y) this.f28066b).f33622f.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    /* renamed from: G1 */
    public y q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return y.d(layoutInflater, viewGroup, false);
    }

    public void J1() {
        K1(false);
    }

    public void d2() {
        int i10 = this.f31133q;
        if (i10 != 3) {
            if (i10 == 4) {
                this.f31133q = 3;
            }
            g2();
            return;
        }
        this.f31131o.W(0);
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f31131o = (EcoModeGeneralViewModel) new w0(requireActivity()).a(EcoModeGeneralViewModel.class);
        L1();
        this.f31131o.w().j(requireParentFragment(), new m2(this));
    }

    public void onResume() {
        super.onResume();
        this.f31132p = PlatformUtils.h(requireActivity());
        g2();
    }
}
