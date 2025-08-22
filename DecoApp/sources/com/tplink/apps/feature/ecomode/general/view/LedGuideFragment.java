package com.tplink.apps.feature.ecomode.general.view;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import b7.b;
import com.tplink.apps.data.ecomode.general.model.LedControlBean;
import com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean;
import com.tplink.apps.data.ecomode.general.model.WifiScheduleBean;
import com.tplink.apps.data.ecomode.general.model.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import j7.w;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class LedGuideFragment extends u1<w> {
    private static final int A = 3;

    /* renamed from: u  reason: collision with root package name */
    private static final int f31117u = 5;

    /* renamed from: v  reason: collision with root package name */
    private static final int f31118v = 6;

    /* renamed from: w  reason: collision with root package name */
    private static final int f31119w = 7;

    /* renamed from: x  reason: collision with root package name */
    private static final int f31120x = 0;

    /* renamed from: y  reason: collision with root package name */
    private static final int f31121y = 1;

    /* renamed from: z  reason: collision with root package name */
    private static final int f31122z = 2;

    /* renamed from: o  reason: collision with root package name */
    private int f31123o = 5;

    /* renamed from: p  reason: collision with root package name */
    private EcoModeGeneralViewModel f31124p;

    /* renamed from: q  reason: collision with root package name */
    private LedControlBean f31125q;

    /* renamed from: r  reason: collision with root package name */
    ValueAnimator f31126r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f31127s = false;

    /* renamed from: t  reason: collision with root package name */
    private c f31128t;

    private void G1() {
        ValueAnimator valueAnimator = this.f31126r;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            this.f31126r.cancel();
        }
    }

    private void H1() {
        int i10;
        int i11;
        if (((w) this.f28066b).f33586h.getVisibility() == 0) {
            ((w) this.f28066b).f33586h.setVisibility(8);
        } else {
            ((w) this.f28066b).f33583e.setVisibility(8);
            ((w) this.f28066b).f33586h.setVisibility(0);
            if (this.f31125q.getTimeBegin() != null) {
                i11 = this.f31125q.getTimeBegin().intValue() / 60;
                i10 = this.f31125q.getTimeBegin().intValue() % 60;
            } else {
                i11 = 22;
                i10 = 0;
            }
            if (this.f31127s) {
                ((w) this.f28066b).f33586h.setTimeFor24(i11, i10, 0);
            } else if (i11 < 12) {
                ((w) this.f28066b).f33586h.setTimeFor12(i11, i10, 0, true);
            } else if (i11 == 12) {
                ((w) this.f28066b).f33586h.setTimeFor12(i11, i10, 0, false);
            } else {
                ((w) this.f28066b).f33586h.setTimeFor12(i11 - 12, i10, 0, false);
            }
        }
        ((w) this.f28066b).f33586h.setOnTimeSelectedListener(new w1(this));
    }

    private void I1() {
        int i10;
        int i11;
        if (((w) this.f28066b).f33583e.getVisibility() == 0) {
            ((w) this.f28066b).f33583e.setVisibility(8);
            ((w) this.f28066b).f33582d.K(false);
        } else {
            ((w) this.f28066b).f33586h.setVisibility(8);
            ((w) this.f28066b).f33583e.setVisibility(0);
            ((w) this.f28066b).f33582d.K(true);
            if (this.f31125q.getTimeEnd() != null) {
                i11 = this.f31125q.getTimeEnd().intValue() / 60;
                i10 = this.f31125q.getTimeEnd().intValue() % 60;
            } else {
                i11 = 7;
                i10 = 0;
            }
            if (this.f31127s) {
                ((w) this.f28066b).f33583e.setTimeFor24(i11, i10, 0);
            } else if (i11 < 12) {
                ((w) this.f28066b).f33583e.setTimeFor12(i11, i10, 0, true);
            } else {
                TPTimePickerView tPTimePickerView = ((w) this.f28066b).f33583e;
                if (i11 != 12) {
                    i11 -= 12;
                }
                tPTimePickerView.setTimeFor12(i11, i10, 0, false);
            }
        }
        ((w) this.f28066b).f33583e.setOnTimeSelectedListener(new a2(this));
    }

    private void J1() {
        if (this.f31123o == 7) {
            L1();
            return;
        }
        this.f31123o = 7;
        h2();
    }

    private void L1() {
        WifiScheduleBean wifiScheduleBean;
        EcoModeGeneralViewModel ecoModeGeneralViewModel;
        a aVar = new a();
        Boolean bool = Boolean.TRUE;
        aVar.m(bool);
        aVar.l(bool);
        PowerModeGeneralBean powerModeGeneralBean = new PowerModeGeneralBean();
        powerModeGeneralBean.setType(this.f31124p.B().getType());
        if (!"normal_power".equals(this.f31124p.B().getType())) {
            powerModeGeneralBean.setScheduleMode(this.f31124p.B().getScheduleMode());
            if ("custom".equals(this.f31124p.B().getScheduleMode())) {
                powerModeGeneralBean.setTimeBegin(this.f31124p.B().getTimeBegin());
                powerModeGeneralBean.setTimeEnd(this.f31124p.B().getTimeEnd());
            }
        }
        aVar.n(powerModeGeneralBean);
        LedControlBean ledControlBean = null;
        if (this.f31125q.getEnable() != null) {
            if (bool.equals(this.f31124p.C().getHasSetWifiSchedule())) {
                ecoModeGeneralViewModel = this.f31124p;
                wifiScheduleBean = ecoModeGeneralViewModel.C();
                ledControlBean = this.f31125q;
            } else {
                this.f31124p.q(aVar, (WifiScheduleBean) null, this.f31125q);
                b2(-1);
            }
        } else if (bool.equals(this.f31124p.C().getHasSetWifiSchedule())) {
            ecoModeGeneralViewModel = this.f31124p;
            wifiScheduleBean = ecoModeGeneralViewModel.C();
        } else {
            this.f31124p.q(aVar, (WifiScheduleBean) null, (LedControlBean) null);
            b2(-1);
        }
        ecoModeGeneralViewModel.q(aVar, wifiScheduleBean, ledControlBean);
        b2(-1);
    }

    private void M1() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(((w) this.f28066b).f33589k, "alpha", new float[]{0.0f, 1.0f, 0.0f});
        this.f31126r = ofFloat;
        ofFloat.setRepeatCount(-1);
        this.f31126r.setDuration(1800);
    }

    private void N1() {
        if ((getParentFragment() instanceof EcoGeneralGuideSheetFragment) && getParentFragment().isAdded()) {
            EcoGeneralGuideSheetFragment ecoGeneralGuideSheetFragment = (EcoGeneralGuideSheetFragment) getParentFragment();
            ecoGeneralGuideSheetFragment.G3(true);
            ecoGeneralGuideSheetFragment.L3(c.f.mp_svg_nav_arrow_start);
            ecoGeneralGuideSheetFragment.K3(c.k.talkback_back);
            ecoGeneralGuideSheetFragment.I3(c.k.common_skip);
        }
        this.f31127s = PlatformUtils.h(requireActivity());
        this.f31125q = new LedControlBean();
        ((w) this.f28066b).f33581c.setOnClickListener(new g2(this));
        ((w) this.f28066b).f33580b.setOnClickListener(new h2(this));
        ((w) this.f28066b).f33594p.setOnClickListener(new i2(this));
        ((w) this.f28066b).f33585g.setOnClickListener(new x1(this));
        ((w) this.f28066b).f33582d.setOnClickListener(new y1(this));
        ((w) this.f28066b).f33592n.setOnClickListener(new z1(this));
        ((w) this.f28066b).f33584f.setImageResource(this.f31124p.t().intValue());
        ((w) this.f28066b).f33589k.setImageResource(this.f31124p.s().intValue());
        M1();
        c2();
        h2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(boolean z10, int i10, int i11, int i12, boolean z11) {
        TPTwoLineItemView tPTwoLineItemView;
        String y10;
        int i13 = 1320;
        if (z10) {
            this.f31125q.setTimeBegin(Integer.valueOf((((w) this.f28066b).f33586h.getSelectedHour() * 60) + ((w) this.f28066b).f33586h.getSelectedMinute()));
            if (this.f31125q.getTimeBegin() != null) {
                i13 = this.f31125q.getTimeBegin().intValue();
            }
            tPTwoLineItemView = ((w) this.f28066b).f33585g;
            y10 = b.u(i13);
        } else {
            int selectedHour = ((w) this.f28066b).f33586h.getSelectedHour() % 12;
            if (!z11) {
                selectedHour += 12;
            }
            this.f31125q.setTimeBegin(Integer.valueOf((selectedHour * 60) + ((w) this.f28066b).f33586h.getSelectedMinute()));
            if (this.f31125q.getTimeBegin() != null) {
                i13 = this.f31125q.getTimeBegin().intValue();
            }
            tPTwoLineItemView = ((w) this.f28066b).f33585g;
            y10 = b.y(i13);
        }
        tPTwoLineItemView.setContentText(y10);
        g2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(boolean z10, int i10, int i11, int i12, boolean z11) {
        if (z10) {
            this.f31125q.setTimeEnd(Integer.valueOf((((w) this.f28066b).f33583e.getSelectedHour() * 60) + ((w) this.f28066b).f33583e.getSelectedMinute()));
        } else {
            int selectedHour = ((w) this.f28066b).f33583e.getSelectedHour() % 12;
            if (!z11) {
                selectedHour += 12;
            }
            this.f31125q.setTimeEnd(Integer.valueOf((selectedHour * 60) + ((w) this.f28066b).f33583e.getSelectedMinute()));
        }
        g2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f31128t == null) {
            this.f31128t = new sb.c();
        }
        if (!this.f31128t.b(d.b("com/tplink/apps/feature/ecomode/general/view/LedGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            d2(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f31128t == null) {
            this.f31128t = new sb.c();
        }
        if (!this.f31128t.b(d.b("com/tplink/apps/feature/ecomode/general/view/LedGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            d2(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f31128t == null) {
            this.f31128t = new sb.c();
        }
        if (!this.f31128t.b(d.b("com/tplink/apps/feature/ecomode/general/view/LedGuideFragment", "lambda$initView$3", new Object[]{view}))) {
            d2(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f31128t == null) {
            this.f31128t = new sb.c();
        }
        if (!this.f31128t.b(d.b("com/tplink/apps/feature/ecomode/general/view/LedGuideFragment", "lambda$initView$4", new Object[]{view}))) {
            H1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f31128t == null) {
            this.f31128t = new sb.c();
        }
        if (!this.f31128t.b(d.b("com/tplink/apps/feature/ecomode/general/view/LedGuideFragment", "lambda$initView$5", new Object[]{view}))) {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.f31128t == null) {
            this.f31128t = new sb.c();
        }
        if (!this.f31128t.b(d.b("com/tplink/apps/feature/ecomode/general/view/LedGuideFragment", "lambda$initView$6", new Object[]{view}))) {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W1() {
        return getString(((w) this.f28066b).f33583e.getVisibility() == 0 ? c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details : c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X1() {
        if (((w) this.f28066b).f33586h.getVisibility() == 0) {
            return g.s(((w) this.f28066b).f33585g.getTitle().getText().toString(), ((w) this.f28066b).f33585g.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_expanded));
        }
        return g.s(((w) this.f28066b).f33585g.getTitle().getText().toString(), ((w) this.f28066b).f33585g.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Y1() {
        return getString(((w) this.f28066b).f33586h.getVisibility() == 0 ? c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details : c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z1() {
        if (((w) this.f28066b).f33583e.getVisibility() == 0) {
            return g.s(((w) this.f28066b).f33582d.getTitle().getText().toString(), ((w) this.f28066b).f33582d.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_expanded));
        }
        return g.s(((w) this.f28066b).f33582d.getTitle().getText().toString(), ((w) this.f28066b).f33582d.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(Boolean bool) {
        b2(-1);
    }

    private void c2() {
        g.g(((w) this.f28066b).f33585g).r(new b2(this)).h(new c2(this));
        g.g(((w) this.f28066b).f33582d).r(new d2(this)).h(new e2(this));
    }

    private void d2(int i10) {
        LedControlBean ledControlBean;
        Boolean bool;
        if (this.f31125q == null) {
            this.f31125q = new LedControlBean();
        }
        if (i10 == 1) {
            ledControlBean = this.f31125q;
            bool = Boolean.FALSE;
            ledControlBean.setEnable(bool);
        } else if (i10 == 2) {
            ledControlBean = this.f31125q;
            bool = Boolean.TRUE;
            ledControlBean.setEnable(bool);
        } else if (i10 != 3) {
            this.f31125q.setEnable((Boolean) null);
        } else {
            LedControlBean ledControlBean2 = this.f31125q;
            Boolean bool2 = Boolean.TRUE;
            ledControlBean2.setEnable(bool2);
            this.f31125q.setEnableNightMode(bool2);
            if (this.f31125q.getTimeBegin() == null) {
                this.f31125q.setTimeBegin(1320);
            }
            if (this.f31125q.getTimeEnd() == null) {
                this.f31125q.setTimeEnd(420);
            }
            ((w) this.f28066b).f33585g.setContentText(this.f31127s ? b.u(this.f31125q.getTimeBegin().intValue()) : b.y(this.f31125q.getTimeBegin().intValue()));
            g2();
            this.f31123o = 6;
            h2();
        }
        this.f31125q.setEnableNightMode((Boolean) null);
        this.f31125q.setTimeBegin((Integer) null);
        this.f31125q.setTimeEnd((Integer) null);
        this.f31123o = 7;
        h2();
    }

    private void e2() {
        if (this.f31126r == null) {
            M1();
        }
        if (!this.f31126r.isStarted()) {
            this.f31126r.start();
        }
    }

    private void g2() {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        if (this.f31125q.getTimeBegin() != null && this.f31125q.getTimeEnd() != null) {
            if (this.f31125q.getTimeBegin().intValue() < this.f31125q.getTimeEnd().intValue()) {
                tPTwoLineItemView = ((w) this.f28066b).f33582d;
                str = this.f31127s ? b.u(this.f31125q.getTimeEnd().intValue()) : b.y(this.f31125q.getTimeEnd().intValue());
            } else {
                tPTwoLineItemView = ((w) this.f28066b).f33582d;
                Object[] objArr = new Object[2];
                objArr[0] = this.f31127s ? b.u(this.f31125q.getTimeEnd().intValue()) : b.y(this.f31125q.getTimeEnd().intValue());
                objArr[1] = "(" + getString(c.h.mp_ad_led_next_day) + ")";
                str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, objArr);
            }
            tPTwoLineItemView.setContentText(str);
        }
    }

    private void h2() {
        int i10 = this.f31123o;
        if (i10 != 5) {
            if (i10 != 6) {
                ((w) this.f28066b).f33596r.setText(c.h.mp_ad_eco_mode_is_ready);
                if ((getParentFragment() instanceof EcoGeneralGuideSheetFragment) && getParentFragment().isAdded()) {
                    ((EcoGeneralGuideSheetFragment) getParentFragment()).H3(true);
                }
                ((w) this.f28066b).f33592n.setText(c.k.common_apply);
                ((w) this.f28066b).f33595q.setVisibility(0);
                ((w) this.f28066b).f33592n.setVisibility(0);
                ((w) this.f28066b).f33590l.setVisibility(8);
                ((w) this.f28066b).f33593o.setVisibility(8);
            } else {
                ((w) this.f28066b).f33596r.setText(c.h.mp_ad_led_off_time);
                if ((getParentFragment() instanceof EcoGeneralGuideSheetFragment) && getParentFragment().isAdded()) {
                    ((EcoGeneralGuideSheetFragment) getParentFragment()).H3(true);
                }
                ((w) this.f28066b).f33592n.setText(c.k.common_next);
                ((w) this.f28066b).f33593o.setVisibility(0);
                ((w) this.f28066b).f33592n.setVisibility(0);
                ((w) this.f28066b).f33590l.setVisibility(8);
                ((w) this.f28066b).f33595q.setVisibility(8);
            }
            G1();
            return;
        }
        ((w) this.f28066b).f33596r.setText(c.h.mp_ad_eco_mode_turn_off_led_light);
        if ((getParentFragment() instanceof EcoGeneralGuideSheetFragment) && getParentFragment().isAdded()) {
            ((EcoGeneralGuideSheetFragment) getParentFragment()).H3(false);
        }
        ((w) this.f28066b).f33590l.setVisibility(0);
        ((w) this.f28066b).f33593o.setVisibility(8);
        ((w) this.f28066b).f33592n.setVisibility(8);
        ((w) this.f28066b).f33595q.setVisibility(8);
        e2();
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public w q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return w.d(layoutInflater, viewGroup, false);
    }

    public void K1() {
        d2(0);
    }

    public void b2(int i10) {
        G1();
        if (this.f31126r != null) {
            this.f31126r = null;
        }
        this.f31124p.W(i10);
    }

    public void f2() {
        int i10 = this.f31123o;
        if (i10 != 6) {
            if (i10 != 7) {
                b2(1);
                return;
            }
            LedControlBean ledControlBean = this.f31125q;
            if (!(ledControlBean == null || ledControlBean.getEnableNightMode() == null || !this.f31125q.getEnableNightMode().booleanValue())) {
                this.f31123o = 6;
                h2();
            }
        }
        this.f31123o = 5;
        h2();
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f31124p = (EcoModeGeneralViewModel) new w0(requireActivity()).a(EcoModeGeneralViewModel.class);
        N1();
        this.f31124p.w().j(requireParentFragment(), new f2(this));
    }

    public void onResume() {
        super.onResume();
        this.f31127s = PlatformUtils.h(requireActivity());
        h2();
    }
}
