package com.tplink.apps.feature.ecomode.general.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.w0;
import b7.b;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.libtputility.platform.a;
import dagger.hilt.android.AndroidEntryPoint;
import j7.q;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class EcoModeGuideFragment extends r1<q> {

    /* renamed from: s  reason: collision with root package name */
    private static final int f31107s = 0;

    /* renamed from: t  reason: collision with root package name */
    private static final int f31108t = 1;

    /* renamed from: u  reason: collision with root package name */
    private static final int f31109u = 2;

    /* renamed from: o  reason: collision with root package name */
    private EcoModeGeneralViewModel f31110o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f31111p = false;

    /* renamed from: q  reason: collision with root package name */
    private int f31112q = 0;

    /* renamed from: r  reason: collision with root package name */
    private c f31113r;

    private void I1() {
        int i10;
        int i11;
        if (((q) this.f28066b).f33486c.getVisibility() == 0) {
            ((q) this.f28066b).f33486c.setVisibility(8);
        } else {
            ((q) this.f28066b).f33501r.setVisibility(8);
            ((q) this.f28066b).f33486c.setVisibility(0);
            if (this.f31110o.B().getTimeBegin() != null) {
                i11 = this.f31110o.B().getTimeBegin().intValue() / 60;
                i10 = this.f31110o.B().getTimeBegin().intValue() % 60;
            } else {
                i11 = 22;
                i10 = 0;
            }
            if (this.f31111p) {
                ((q) this.f28066b).f33486c.setTimeFor24(i11, i10, 0);
            } else if (i11 < 12) {
                ((q) this.f28066b).f33486c.setTimeFor12(i11, i10, 0, true);
            } else if (i11 == 12) {
                ((q) this.f28066b).f33486c.setTimeFor12(i11, i10, 0, false);
            } else {
                ((q) this.f28066b).f33486c.setTimeFor12(i11 - 12, i10, 0, false);
            }
        }
        ((q) this.f28066b).f33486c.setOnTimeSelectedListener(new h0(this));
    }

    private void J1() {
        int i10;
        int i11;
        if (((q) this.f28066b).f33501r.getVisibility() == 0) {
            ((q) this.f28066b).f33501r.setVisibility(8);
            ((q) this.f28066b).f33502s.K(false);
        } else {
            ((q) this.f28066b).f33486c.setVisibility(8);
            ((q) this.f28066b).f33501r.setVisibility(0);
            ((q) this.f28066b).f33502s.K(true);
            if (this.f31110o.B().getTimeEnd() != null) {
                i11 = this.f31110o.B().getTimeEnd().intValue() / 60;
                i10 = this.f31110o.B().getTimeEnd().intValue() % 60;
            } else {
                i11 = 7;
                i10 = 0;
            }
            if (this.f31111p) {
                ((q) this.f28066b).f33501r.setTimeFor24(i11, i10, 0);
            } else if (i11 < 12) {
                ((q) this.f28066b).f33501r.setTimeFor12(i11, i10, 0, true);
            } else {
                TPTimePickerView tPTimePickerView = ((q) this.f28066b).f33501r;
                if (i11 != 12) {
                    i11 -= 12;
                }
                tPTimePickerView.setTimeFor12(i11, i10, 0, false);
            }
        }
        ((q) this.f28066b).f33501r.setOnTimeSelectedListener(new d0(this));
    }

    private void K1() {
        this.f31110o.W(1);
    }

    private void L1() {
        if ((getParentFragment() instanceof EcoGeneralGuideSheetFragment) && getParentFragment().isAdded()) {
            ((EcoGeneralGuideSheetFragment) getParentFragment()).G3(false);
        }
        this.f31111p = PlatformUtils.h(requireActivity());
        ((q) this.f28066b).f33495l.setContentText(getString(c.h.mp_ad_common_str_with_parenthesis, getString(c.h.mp_ad_common_recommended)));
        ((q) this.f28066b).f33490g.getContent().setSingleLine(false);
        ((q) this.f28066b).f33495l.getDetail().setSingleLine(false);
        ((q) this.f28066b).f33496m.getContent().setSingleLine(false);
        d2(((q) this.f28066b).f33490g);
        c2(((q) this.f28066b).f33495l);
        d2(((q) this.f28066b).f33496m);
        ((q) this.f28066b).f33490g.setOnClickListener(new j0(this));
        ((q) this.f28066b).f33495l.setOnClickListener(new k0(this));
        ((q) this.f28066b).f33496m.setOnClickListener(new l0(this));
        ((q) this.f28066b).f33485b.setOnClickListener(new m0(this));
        ((q) this.f28066b).f33493j.setOnClickListener(new n0(this));
        ((q) this.f28066b).f33487d.setOnClickListener(new o0(this));
        ((q) this.f28066b).f33502s.setOnClickListener(new p0(this));
        ((q) this.f28066b).f33489f.setOnClickListener(new q0(this));
        b2();
        j2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(boolean z10, int i10, int i11, int i12, boolean z11) {
        TPTwoLineItemView tPTwoLineItemView;
        String y10;
        Integer num = 1320;
        if (z10) {
            this.f31110o.B().setTimeBegin(Integer.valueOf((((q) this.f28066b).f33486c.getSelectedHour() * 60) + ((q) this.f28066b).f33486c.getSelectedMinute()));
            Integer timeBegin = this.f31110o.B().getTimeBegin();
            if (timeBegin != null) {
                num = timeBegin;
            }
            tPTwoLineItemView = ((q) this.f28066b).f33487d;
            y10 = b.u(num.intValue());
        } else {
            int selectedHour = ((q) this.f28066b).f33486c.getSelectedHour() % 12;
            if (!z11) {
                selectedHour += 12;
            }
            this.f31110o.B().setTimeBegin(Integer.valueOf((selectedHour * 60) + ((q) this.f28066b).f33486c.getSelectedMinute()));
            Integer timeBegin2 = this.f31110o.B().getTimeBegin();
            if (timeBegin2 != null) {
                num = timeBegin2;
            }
            tPTwoLineItemView = ((q) this.f28066b).f33487d;
            y10 = b.y(num.intValue());
        }
        tPTwoLineItemView.setContentText(y10);
        h2();
        i2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(boolean z10, int i10, int i11, int i12, boolean z11) {
        if (z10) {
            this.f31110o.B().setTimeEnd(Integer.valueOf((((q) this.f28066b).f33501r.getSelectedHour() * 60) + ((q) this.f28066b).f33501r.getSelectedMinute()));
        } else {
            int selectedHour = ((q) this.f28066b).f33501r.getSelectedHour() % 12;
            if (!z11) {
                selectedHour += 12;
            }
            this.f31110o.B().setTimeEnd(Integer.valueOf((selectedHour * 60) + ((q) this.f28066b).f33501r.getSelectedMinute()));
        }
        h2();
        i2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f31113r == null) {
            this.f31113r = new sb.c();
        }
        if (!this.f31113r.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            e2("normal_power");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        if (this.f31113r == null) {
            this.f31113r = new sb.c();
        }
        if (!this.f31113r.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            e2("low_power");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f31113r == null) {
            this.f31113r = new sb.c();
        }
        if (!this.f31113r.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGuideFragment", "lambda$initView$3", new Object[]{view}))) {
            e2("super_low_power");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f31113r == null) {
            this.f31113r = new sb.c();
        }
        if (!this.f31113r.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGuideFragment", "lambda$initView$4", new Object[]{view}))) {
            f2("all_day");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f31113r == null) {
            this.f31113r = new sb.c();
        }
        if (!this.f31113r.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGuideFragment", "lambda$initView$5", new Object[]{view}))) {
            f2("custom");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f31113r == null) {
            this.f31113r = new sb.c();
        }
        if (!this.f31113r.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGuideFragment", "lambda$initView$6", new Object[]{view}))) {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f31113r == null) {
            this.f31113r = new sb.c();
        }
        if (!this.f31113r.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGuideFragment", "lambda$initView$7", new Object[]{view}))) {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.f31113r == null) {
            this.f31113r = new sb.c();
        }
        if (!this.f31113r.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGuideFragment", "lambda$initView$8", new Object[]{view}))) {
            K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W1() {
        return getString(((q) this.f28066b).f33486c.getVisibility() == 0 ? c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details : c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X1() {
        if (((q) this.f28066b).f33501r.getVisibility() == 0) {
            return g.s(((q) this.f28066b).f33502s.getTitle().getText().toString(), ((q) this.f28066b).f33502s.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_expanded));
        }
        return g.s(((q) this.f28066b).f33502s.getTitle().getText().toString(), ((q) this.f28066b).f33502s.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Y1() {
        return getString(((q) this.f28066b).f33501r.getVisibility() == 0 ? c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details : c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z1() {
        if (((q) this.f28066b).f33486c.getVisibility() == 0) {
            return g.s(((q) this.f28066b).f33487d.getTitle().getText().toString(), ((q) this.f28066b).f33487d.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_expanded));
        }
        return g.s(((q) this.f28066b).f33487d.getTitle().getText().toString(), ((q) this.f28066b).f33487d.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(Boolean bool) {
        this.f31110o.W(-1);
    }

    private void b2() {
        g.g(((q) this.f28066b).f33487d).r(new r0(this)).h(new e0(this));
        g.g(((q) this.f28066b).f33502s).r(new f0(this)).h(new g0(this));
    }

    private void c2(TPThreeLineItemView tPThreeLineItemView) {
        Context context = tPThreeLineItemView.getContext();
        ConstraintLayout.b bVar = (ConstraintLayout.b) tPThreeLineItemView.getLayoutParams();
        bVar.height = -2;
        tPThreeLineItemView.setLayoutParams(bVar);
        ((ConstraintLayout.b) tPThreeLineItemView.getTitle().getLayoutParams()).topMargin = a.b(context, 10.0f);
        ((ConstraintLayout.b) tPThreeLineItemView.getDetail().getLayoutParams()).bottomMargin = a.b(context, 10.0f);
    }

    private void d2(TPTwoLineItemView tPTwoLineItemView) {
        Context context = tPTwoLineItemView.getContext();
        ConstraintLayout.b bVar = (ConstraintLayout.b) tPTwoLineItemView.getLayoutParams();
        bVar.height = -2;
        tPTwoLineItemView.setLayoutParams(bVar);
        ((ConstraintLayout.b) tPTwoLineItemView.getTitle().getLayoutParams()).topMargin = a.b(context, 10.0f);
        ((ConstraintLayout.b) tPTwoLineItemView.getContent().getLayoutParams()).bottomMargin = a.b(context, 10.0f);
    }

    private void e2(String str) {
        this.f31110o.B().setType(str);
        if ("normal_power".equals(str)) {
            K1();
            return;
        }
        this.f31112q = 1;
        j2();
    }

    private void f2(String str) {
        this.f31110o.B().setScheduleMode(str);
        if ("all_day".equals(str)) {
            K1();
            return;
        }
        this.f31112q = 2;
        if (this.f31110o.B().getTimeBegin() == null) {
            this.f31110o.B().setTimeBegin(1320);
        }
        if (this.f31110o.B().getTimeEnd() == null) {
            this.f31110o.B().setTimeEnd(420);
        }
        ((q) this.f28066b).f33487d.setContentText(this.f31111p ? b.u(this.f31110o.B().getTimeBegin().intValue()) : b.y(this.f31110o.B().getTimeBegin().intValue()));
        h2();
        i2();
        j2();
    }

    private void h2() {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        if (this.f31110o.B().getTimeBegin() != null && this.f31110o.B().getTimeEnd() != null) {
            if (this.f31110o.B().getTimeBegin().intValue() < this.f31110o.B().getTimeEnd().intValue()) {
                tPTwoLineItemView = ((q) this.f28066b).f33502s;
                str = this.f31111p ? b.u(this.f31110o.B().getTimeEnd().intValue()) : b.y(this.f31110o.B().getTimeEnd().intValue());
            } else {
                tPTwoLineItemView = ((q) this.f28066b).f33502s;
                Object[] objArr = new Object[2];
                objArr[0] = this.f31111p ? b.u(this.f31110o.B().getTimeEnd().intValue()) : b.y(this.f31110o.B().getTimeEnd().intValue());
                objArr[1] = "(" + getString(c.h.mp_ad_led_next_day) + ")";
                str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, objArr);
            }
            tPTwoLineItemView.setContentText(str);
        }
    }

    private void i2() {
        String str;
        TextView textView;
        String str2;
        String str3;
        if (this.f31110o.B().getTimeBegin() != null && this.f31110o.B().getTimeEnd() != null) {
            if (this.f31111p) {
                textView = ((q) this.f28066b).f33494k;
                int i10 = c.h.mp_ad_eco_mode_power_mode_period_tip;
                Object[] objArr = new Object[2];
                objArr[0] = b.u(this.f31110o.B().getTimeBegin().intValue());
                if (this.f31110o.B().getTimeBegin().intValue() < this.f31110o.B().getTimeEnd().intValue()) {
                    str3 = b.u(this.f31110o.B().getTimeEnd().intValue());
                } else {
                    str3 = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{b.u(this.f31110o.B().getTimeEnd().intValue()), "(" + getString(c.h.mp_ad_led_next_day) + ")"});
                }
                objArr[1] = str3;
                str = getString(i10, objArr);
            } else {
                textView = ((q) this.f28066b).f33494k;
                int i11 = c.h.mp_ad_eco_mode_power_mode_period_tip;
                Object[] objArr2 = new Object[2];
                objArr2[0] = b.y(this.f31110o.B().getTimeBegin().intValue());
                if (this.f31110o.B().getTimeBegin().intValue() < this.f31110o.B().getTimeEnd().intValue()) {
                    str2 = b.y(this.f31110o.B().getTimeEnd().intValue());
                } else {
                    str2 = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{b.y(this.f31110o.B().getTimeEnd().intValue()), "(" + getString(c.h.mp_ad_led_next_day) + ")"});
                }
                objArr2[1] = str2;
                str = getString(i11, objArr2);
            }
            textView.setText(str);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j2() {
        /*
            r6 = this;
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            boolean r0 = r0 instanceof com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment
            r1 = 1
            if (r0 == 0) goto L_0x0020
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            boolean r0 = r0.isAdded()
            if (r0 == 0) goto L_0x0020
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment r0 = (com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment) r0
            r0.H3(r1)
            r2 = 0
            r0.J3(r2)
        L_0x0020:
            int r0 = r6.f31112q
            r2 = 2
            if (r0 == 0) goto L_0x006a
            if (r0 == r1) goto L_0x002a
            if (r0 == r2) goto L_0x002a
            goto L_0x0097
        L_0x002a:
            T r0 = r6.f28066b
            j7.q r0 = (j7.q) r0
            com.tplink.design.text.TPTextView r0 = r0.f33500q
            com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel r3 = r6.f31110o
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r3 = r3.B()
            java.lang.String r3 = r3.getType()
            java.lang.String r4 = "super_low_power"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0045
            int r3 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_super_power_saving_mode_schedule
            goto L_0x0047
        L_0x0045:
            int r3 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_power_saving_mode_schedule
        L_0x0047:
            r0.setText(r3)
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            boolean r0 = r0 instanceof com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment
            if (r0 == 0) goto L_0x0097
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            boolean r0 = r0.isAdded()
            if (r0 == 0) goto L_0x0097
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment r0 = (com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment) r0
            int r3 = com.tplink.apps.design.c.f.mp_svg_nav_arrow_start
            r0.L3(r3)
            int r3 = com.tplink.apps.design.c.k.talkback_back
            goto L_0x0094
        L_0x006a:
            T r0 = r6.f28066b
            j7.q r0 = (j7.q) r0
            com.tplink.design.text.TPTextView r0 = r0.f33500q
            int r3 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_choose_a_power_mode
            r0.setText(r3)
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            boolean r0 = r0 instanceof com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment
            if (r0 == 0) goto L_0x0097
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            boolean r0 = r0.isAdded()
            if (r0 == 0) goto L_0x0097
            androidx.fragment.app.Fragment r0 = r6.getParentFragment()
            com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment r0 = (com.tplink.apps.feature.ecomode.general.view.EcoGeneralGuideSheetFragment) r0
            int r3 = com.tplink.apps.design.c.f.mp_svg_nav_cross
            r0.L3(r3)
            int r3 = com.tplink.apps.design.c.k.common_close
        L_0x0094:
            r0.K3(r3)
        L_0x0097:
            T r0 = r6.f28066b
            j7.q r0 = (j7.q) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33488e
            int r3 = r6.f31112q
            r4 = 0
            r5 = 8
            if (r3 != 0) goto L_0x00a6
            r3 = r4
            goto L_0x00a7
        L_0x00a6:
            r3 = r5
        L_0x00a7:
            r0.setVisibility(r3)
            T r0 = r6.f28066b
            j7.q r0 = (j7.q) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33498o
            int r3 = r6.f31112q
            if (r3 != r1) goto L_0x00b6
            r1 = r4
            goto L_0x00b7
        L_0x00b6:
            r1 = r5
        L_0x00b7:
            r0.setVisibility(r1)
            T r0 = r6.f28066b
            j7.q r0 = (j7.q) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33492i
            int r1 = r6.f31112q
            if (r1 != r2) goto L_0x00c5
            goto L_0x00c6
        L_0x00c5:
            r4 = r5
        L_0x00c6:
            r0.setVisibility(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.general.view.EcoModeGuideFragment.j2():void");
    }

    /* access modifiers changed from: protected */
    /* renamed from: H1 */
    public q q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return q.d(layoutInflater, viewGroup, false);
    }

    public void g2() {
        int i10 = this.f31112q - 1;
        this.f31112q = i10;
        if (i10 < 0) {
            this.f31110o.W(-1);
        } else {
            j2();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f31110o = (EcoModeGeneralViewModel) new w0(requireActivity()).a(EcoModeGeneralViewModel.class);
        L1();
        this.f31110o.w().j(getViewLifecycleOwner(), new i0(this));
    }

    public void onResume() {
        super.onResume();
        this.f31111p = PlatformUtils.h(requireActivity());
        j2();
    }
}
