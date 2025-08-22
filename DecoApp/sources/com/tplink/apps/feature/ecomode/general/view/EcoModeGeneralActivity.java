package com.tplink.apps.feature.ecomode.general.view;

import android.os.Bundle;
import android.text.SpannableString;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.ecomode.advanced.model.DurationBean;
import com.tplink.apps.data.ecomode.general.model.LedControlBean;
import com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean;
import com.tplink.apps.data.ecomode.general.model.WifiScheduleBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import j7.b;
import kotlin.d1;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class EcoModeGeneralActivity extends p1<b> {

    /* renamed from: i1  reason: collision with root package name */
    private static final String f31102i1 = "is_wifi_schedule_turned_off";
    private EcoModeGeneralViewModel S;
    private PowerModeGeneralBean W;
    private DurationBean X;
    private boolean Y = false;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private c f31103b1;

    private void E2() {
        this.Y = !this.Y;
        this.Z = true;
        ((b) this.J).f33267y.getActionLoading().setVisibility(0);
        this.S.Y(H2());
        if (!this.Y && this.S.J()) {
            TPSnackBar.p(((b) this.J).getRoot(), getString(c.h.mp_ad_eco_mode_is_off_dialog), new n());
        }
    }

    private void F2() {
        ((b) this.J).f33244b.setLoading(false);
        ((b) this.J).f33244b.setVisibility(8);
    }

    private SpannableString G2(int i10, int i11, int i12) {
        return a.H().n(this, i10, String.valueOf(i11), "sans-serif-medium", e7.c.d(this, 28), i12);
    }

    @NonNull
    private com.tplink.apps.data.ecomode.general.model.a H2() {
        PowerModeGeneralBean powerModeGeneralBean;
        com.tplink.apps.data.ecomode.general.model.a aVar = new com.tplink.apps.data.ecomode.general.model.a();
        aVar.m(Boolean.TRUE);
        aVar.l(Boolean.valueOf(this.Y));
        if (this.Y) {
            PowerModeGeneralBean powerModeGeneralBean2 = this.W;
            if (powerModeGeneralBean2 == null) {
                powerModeGeneralBean = new PowerModeGeneralBean();
            }
            if (powerModeGeneralBean.getType() == null) {
                powerModeGeneralBean.setType("normal_power");
            }
            aVar.n(powerModeGeneralBean);
        }
        return aVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0042  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String I2(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = -965653354(0xffffffffc6714c96, float:-15443.146)
            r2 = 1
            if (r0 == r1) goto L_0x0029
            r1 = -687751078(0xffffffffd701c05a, float:-1.42663144E14)
            if (r0 == r1) goto L_0x001f
            r1 = 491003821(0x1d441fad, float:2.595676E-21)
            if (r0 == r1) goto L_0x0015
            goto L_0x0033
        L_0x0015:
            java.lang.String r0 = "normal_power"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = 2
            goto L_0x0034
        L_0x001f:
            java.lang.String r0 = "low_power"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = r2
            goto L_0x0034
        L_0x0029:
            java.lang.String r0 = "super_low_power"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = 0
            goto L_0x0034
        L_0x0033:
            r4 = -1
        L_0x0034:
            if (r4 == 0) goto L_0x0042
            if (r4 == r2) goto L_0x003f
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_normal_mode
        L_0x003a:
            java.lang.String r4 = r3.getString(r4)
            return r4
        L_0x003f:
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_power_saving_mode
            goto L_0x003a
        L_0x0042:
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_super_power_saving_mode
            goto L_0x003a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.general.view.EcoModeGeneralActivity.I2(java.lang.String):java.lang.String");
    }

    private String J2(int i10, int i11) {
        StringBuilder sb2;
        if (PlatformUtils.h(this)) {
            sb2 = new StringBuilder(String.format("%s - %s", new Object[]{b7.b.u(i10), b7.b.u(i11)}));
        } else {
            sb2 = new StringBuilder(String.format("%s - %s", new Object[]{b7.b.y(i10), b7.b.y(i11)}));
        }
        if (i10 >= i11) {
            sb2.append(" (");
            sb2.append(getString(c.h.mp_ad_led_next_day));
            sb2.append(")");
        }
        return sb2.toString();
    }

    private void K2() {
        new EcoGeneralGuideSheetFragment().show(B0(), EcoGeneralGuideSheetFragment.class.getName());
        V1("CategoryEcoMode", "ActionClickGuidance");
    }

    private void L2() {
        setTitle(c.h.mp_ad_eco_mode_title);
        g registerForActivityResult = registerForActivityResult(new b.n(), new e(this));
        int i10 = 0;
        if (this.Z) {
            ((j7.b) this.J).f33250h.setVisibility(8);
            ((j7.b) this.J).f33255m.setVisibility(8);
            ((j7.b) this.J).f33254l.setVisibility(0);
            ((j7.b) this.J).f33256n.setVisibility(this.S.F() ? 0 : 8);
            ((j7.b) this.J).f33248f.setVisibility(8);
            ((j7.b) this.J).f33245c.setVisibility(8);
            ((j7.b) this.J).f33260r.K(this.S.K());
            ((j7.b) this.J).D.K(this.S.H());
            ((j7.b) this.J).D.setVisibility(this.S.K() ? 0 : 8);
            TPTwoLineItemView tPTwoLineItemView = ((j7.b) this.J).f33253k;
            if (!this.S.H()) {
                i10 = 8;
            }
            tPTwoLineItemView.setVisibility(i10);
        } else {
            ((j7.b) this.J).f33250h.setVisibility(0);
            TextView textView = ((j7.b) this.J).f33255m;
            if (!this.S.F()) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            ((j7.b) this.J).f33254l.setVisibility(8);
            ((j7.b) this.J).f33256n.setVisibility(8);
            ((j7.b) this.J).f33259q.setVisibility(8);
            ((j7.b) this.J).f33257o.setVisibility(8);
        }
        ((j7.b) this.J).f33264v.setOnClickListener(new o(this));
        ((j7.b) this.J).f33265w.setOnClickListener(new p(this));
        ((j7.b) this.J).f33260r.setOnClickListener(new q(this));
        ((j7.b) this.J).D.setOnClickListener(new r(this, registerForActivityResult));
        ((j7.b) this.J).f33253k.setOnClickListener(new s(this));
        ((j7.b) this.J).f33267y.setOnClickListener(new t(this));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 M2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 N2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null && activityResult.b().getBooleanExtra("is_wifi_schedule_turned_off", false)) {
            TPSnackBar.p(((j7.b) this.J).getRoot(), getString(c.h.mp_ad_wifi_schedule_turn_off_tip), new u());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.f31103b1 == null) {
            this.f31103b1 = new sb.c();
        }
        if (!this.f31103b1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGeneralActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.F()) {
                onPageReadOnly(((j7.b) this.J).getRoot());
            } else {
                K2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.f31103b1 == null) {
            this.f31103b1 = new sb.c();
        }
        if (!this.f31103b1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGeneralActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.S.F()) {
                onPageReadOnly(((j7.b) this.J).getRoot());
            } else {
                g3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.f31103b1 == null) {
            this.f31103b1 = new sb.c();
        }
        if (!this.f31103b1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGeneralActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.S.F()) {
                onPageReadOnly(((j7.b) this.J).getRoot());
            } else {
                K1(EcoModeSelectModeActivity.class);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(g gVar, View view) {
        if (this.f31103b1 == null) {
            this.f31103b1 = new sb.c();
        }
        if (!this.f31103b1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGeneralActivity", "lambda$initView$5", new Object[]{view}))) {
            if (this.S.F()) {
                onPageReadOnly(((j7.b) this.J).getRoot());
            } else {
                gVar.b(v1("tplink://modular.platform/feature/more/wifischedule", (Bundle) null, (Integer) null));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.f31103b1 == null) {
            this.f31103b1 = new sb.c();
        }
        if (!this.f31103b1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGeneralActivity", "lambda$initView$6", new Object[]{view}))) {
            if (this.S.F()) {
                onPageReadOnly(((j7.b) this.J).getRoot());
            } else {
                Q1("tplink://modular.platform/feature/more/led");
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f31103b1 == null) {
            this.f31103b1 = new sb.c();
        }
        if (!this.f31103b1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeGeneralActivity", "lambda$initView$7", new Object[]{view}))) {
            if (this.S.F()) {
                onPageReadOnly(((j7.b) this.J).getRoot());
            } else {
                E2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(Boolean bool) {
        if (bool != null && this.Z && ((j7.b) this.J).f33245c.getVisibility() != 0) {
            k3(this.S.A().f());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void W2(Void voidR) {
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 X2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(Boolean bool) {
        if (bool != null) {
            ((j7.b) this.J).f33267y.getActionLoading().setVisibility(8);
            if (!bool.booleanValue()) {
                TPSnackBar.p(((j7.b) this.J).getRoot(), getString(c.k.advanced_setting_failed), new v());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z2() {
        return com.tplink.design.util.accessibility.g.s(((j7.b) this.J).B.getText().toString(), ((j7.b) this.J).f33263u.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a3() {
        return getString(c.h.mp_ad_eco_mode_accessibility_reduced_power_label, new Object[]{getString(c.h.mp_ad_m6_advanced_led_enable_title), ((j7.b) this.J).f33246d.getText()});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b3() {
        return getString(c.h.mp_ad_eco_mode_accessibility_reduced_power_label, new Object[]{getString(c.h.mp_ad_m6_setting_setting_wifi), ((j7.b) this.J).E.getText()});
    }

    private SpannableString c3(int i10) {
        int i11;
        if (i10 < 60) {
            i11 = i10 == 1 ? c.h.mp_ad_eco_mode_min : c.h.mp_ad_eco_mode_mins;
        } else if (i10 < 1440) {
            i10 /= 60;
            i11 = i10 == 1 ? c.h.mp_ad_parent_control_hour_single : c.h.mp_ad_family_care_hour_plural;
        } else {
            i10 /= 1440;
            i11 = i10 == 1 ? c.h.mp_ad_home_care_day_unit : c.h.mp_ad_home_care_days_unit;
        }
        return G2(i11, i10, b.e.tpds_text_color_primary);
    }

    private SpannableString d3(int i10, int i11) {
        if (i10 < 60) {
            return G2(i10 == 1 ? c.h.mp_ad_eco_mode_min : c.h.mp_ad_eco_mode_mins, i10, i11);
        }
        int i12 = i10 / 60;
        return G2(i12 == 1 ? c.h.mp_ad_parent_control_hour_single : c.h.mp_ad_family_care_hour_plural, i12, i11);
    }

    private void e3() {
        new TPModalBottomSheet.Builder().A(c.f.mp_svg_nav_cross).x(c.k.common_close).p(c.k.common_done).f(c.f.mp_ad_sheet_eco_mode_help).L(B0(), "TPModalBottomSheet");
    }

    private void f3() {
        ((j7.b) this.J).f33244b.setLoading(true);
        ((j7.b) this.J).f33244b.setVisibility(0);
        ((j7.b) this.J).f33250h.setVisibility(8);
        ((j7.b) this.J).f33255m.setVisibility(8);
        ((j7.b) this.J).f33254l.setVisibility(8);
        ((j7.b) this.J).f33256n.setVisibility(8);
        ((j7.b) this.J).f33257o.setVisibility(8);
        ((j7.b) this.J).f33259q.setVisibility(8);
    }

    private void g3() {
        this.Y = true;
        this.Z = true;
        PowerModeGeneralBean powerModeGeneralBean = new PowerModeGeneralBean();
        this.W = powerModeGeneralBean;
        powerModeGeneralBean.setType("low_power");
        this.W.setScheduleMode("all_day");
        com.tplink.apps.data.ecomode.general.model.a aVar = new com.tplink.apps.data.ecomode.general.model.a();
        aVar.m(Boolean.valueOf(this.Z));
        aVar.l(Boolean.valueOf(this.Y));
        aVar.n(this.W);
        WifiScheduleBean wifiScheduleBean = new WifiScheduleBean();
        wifiScheduleBean.setEnable(Boolean.FALSE);
        this.S.r(aVar, wifiScheduleBean, (LedControlBean) null);
        V1("CategoryEcoMode", "ActionClickStart");
    }

    private void h3() {
        this.S.v().j(this, new f(this));
        this.S.A().j(this, new g(this));
        this.S.D().j(this, new h(this));
        this.S.w().j(this, new i(this));
        this.S.y().j(this, new j(this));
        this.S.x().j(this, new k());
        this.S.V();
    }

    /* access modifiers changed from: private */
    public void i3(com.tplink.apps.data.ecomode.general.model.a aVar) {
        int i10;
        int i11;
        if (aVar == null || aVar.j() == null) {
            f3();
            return;
        }
        F2();
        Boolean bool = Boolean.TRUE;
        this.Z = bool.equals(aVar.i());
        this.Y = bool.equals(aVar.h());
        if (aVar.j() != null) {
            this.W = aVar.j();
        }
        int i12 = 0;
        if (aVar.g() != null) {
            DurationBean g10 = aVar.g();
            this.X = g10;
            int intValue = g10.getEcoModeDuration() != null ? this.X.getEcoModeDuration().intValue() : 0;
            i11 = this.X.getWifiScheduleDuration() != null ? this.X.getWifiScheduleDuration().intValue() : 0;
            if (this.X.getLedControlDuration() != null) {
                i12 = this.X.getLedControlDuration().intValue();
            }
            int i13 = i12;
            i12 = intValue;
            i10 = i13;
        } else {
            i10 = 0;
            i11 = 0;
        }
        j3(i12, i11, i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x013c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j3(int r5, int r6, int r7) {
        /*
            r4 = this;
            boolean r0 = r4.Z
            r1 = 0
            r2 = 8
            if (r0 == 0) goto L_0x009d
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33250h
            r0.setVisibility(r2)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            android.widget.TextView r0 = r0.f33255m
            r0.setVisibility(r2)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33254l
            r0.setVisibility(r1)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            android.widget.TextView r0 = r0.f33256n
            com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel r3 = r4.S
            boolean r3 = r3.F()
            if (r3 == 0) goto L_0x0032
            r3 = r1
            goto L_0x0033
        L_0x0032:
            r3 = r2
        L_0x0033:
            r0.setVisibility(r3)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33260r
            com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel r3 = r4.S
            boolean r3 = r3.K()
            r0.K(r3)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.D
            com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel r3 = r4.S
            boolean r3 = r3.H()
            r0.K(r3)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.D
            com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel r3 = r4.S
            boolean r3 = r3.K()
            if (r3 == 0) goto L_0x0064
            r3 = r1
            goto L_0x0065
        L_0x0064:
            r3 = r2
        L_0x0065:
            r0.setVisibility(r3)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33253k
            com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel r3 = r4.S
            boolean r3 = r3.H()
            if (r3 == 0) goto L_0x0078
            r3 = r1
            goto L_0x0079
        L_0x0078:
            r3 = r2
        L_0x0079:
            r0.setVisibility(r3)
            boolean r0 = r4.Y
            if (r0 == 0) goto L_0x008a
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33259q
            r0.setVisibility(r1)
            goto L_0x00d5
        L_0x008a:
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33259q
            r0.setVisibility(r2)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33257o
            r0.setVisibility(r1)
            goto L_0x00de
        L_0x009d:
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33250h
            r0.setVisibility(r1)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            android.widget.TextView r0 = r0.f33255m
            com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel r3 = r4.S
            boolean r3 = r3.F()
            if (r3 == 0) goto L_0x00b6
            r3 = r1
            goto L_0x00b7
        L_0x00b6:
            r3 = r2
        L_0x00b7:
            r0.setVisibility(r3)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33254l
            r0.setVisibility(r2)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            android.widget.TextView r0 = r0.f33256n
            r0.setVisibility(r2)
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33259q
            r0.setVisibility(r2)
        L_0x00d5:
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f33257o
            r0.setVisibility(r2)
        L_0x00de:
            T r0 = r4.J
            j7.b r0 = (j7.b) r0
            android.widget.TextView r0 = r0.f33263u
            android.text.SpannableString r5 = r4.c3(r5)
            r0.setText(r5)
            T r5 = r4.J
            j7.b r5 = (j7.b) r5
            androidx.constraintlayout.helper.widget.Layer r5 = r5.f33262t
            com.tplink.design.util.accessibility.d r5 = com.tplink.design.util.accessibility.g.g(r5)
            com.tplink.apps.feature.ecomode.general.view.m r0 = new com.tplink.apps.feature.ecomode.general.view.m
            r0.<init>(r4)
            r5.r(r0)
            if (r6 <= 0) goto L_0x0108
            T r5 = r4.J
            j7.b r5 = (j7.b) r5
            com.tplink.design.card.TPConstraintCardView r5 = r5.f33248f
            r5.setVisibility(r1)
        L_0x0108:
            if (r7 <= 0) goto L_0x0113
            T r5 = r4.J
            j7.b r5 = (j7.b) r5
            com.tplink.design.card.TPConstraintCardView r5 = r5.f33245c
            r5.setVisibility(r1)
        L_0x0113:
            T r5 = r4.J
            j7.b r5 = (j7.b) r5
            com.tplink.design.list.TPSingleLineItemView r5 = r5.f33267y
            boolean r6 = r4.Y
            if (r6 == 0) goto L_0x0120
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_turn_off
            goto L_0x0122
        L_0x0120:
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_turn_on
        L_0x0122:
            r5.setTitleText((int) r6)
            T r5 = r4.J
            j7.b r5 = (j7.b) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f33260r
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r6 = r4.W
            if (r6 == 0) goto L_0x013c
            java.lang.String r6 = r6.getType()
            if (r6 == 0) goto L_0x013c
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r6 = r4.W
            java.lang.String r6 = r6.getType()
            goto L_0x013e
        L_0x013c:
            java.lang.String r6 = "normal_power"
        L_0x013e:
            java.lang.String r6 = r4.I2(r6)
            r5.setContentText((java.lang.String) r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.general.view.EcoModeGeneralActivity.j3(int, int, int):void");
    }

    /* access modifiers changed from: private */
    public void k3(LedControlBean ledControlBean) {
        if (ledControlBean == null) {
            ledControlBean = null;
        }
        DurationBean durationBean = this.X;
        l3(ledControlBean, (durationBean == null || durationBean.getLedControlDuration() == null) ? 0 : this.X.getLedControlDuration().intValue());
    }

    private void l3(LedControlBean ledControlBean, int i10) {
        int i11;
        TPConstraintCardView tPConstraintCardView;
        int i12;
        TextView textView;
        if (i10 > 0 || Boolean.FALSE.equals(this.S.I())) {
            tPConstraintCardView = ((j7.b) this.J).f33245c;
            i11 = 0;
        } else {
            tPConstraintCardView = ((j7.b) this.J).f33245c;
            i11 = 8;
        }
        tPConstraintCardView.setVisibility(i11);
        if (ledControlBean == null || ledControlBean.getEnable() == null || Boolean.FALSE.equals(ledControlBean.getEnable())) {
            ((j7.b) this.J).f33253k.setContentText(c.k.common_off);
        } else if (ledControlBean.getEnableNightMode() == null || !ledControlBean.getEnableNightMode().booleanValue()) {
            ((j7.b) this.J).f33253k.setContentText(c.k.common_off);
            ((j7.b) this.J).f33245c.setCardBackgroundColor(ContextCompat.getColor(this, b.e.tpds_color_background));
            TextView textView2 = ((j7.b) this.J).f33246d;
            int i13 = b.e.tpds_color_text_color_secondary;
            textView2.setText(d3(i10, i13));
            textView = ((j7.b) this.J).f33246d;
            i12 = ContextCompat.getColor(this, i13);
            textView.setTextColor(i12);
            com.tplink.design.util.accessibility.g.g(((j7.b) this.J).f33245c).r(new l(this));
        } else {
            ((j7.b) this.J).f33253k.setContentText(J2((ledControlBean.getTimeBegin() == null || ledControlBean.getTimeBegin().intValue() < 0) ? 1320 : ledControlBean.getTimeBegin().intValue(), (ledControlBean.getTimeEnd() == null || ledControlBean.getTimeEnd().intValue() < 0) ? 420 : ledControlBean.getTimeEnd().intValue()));
        }
        ((j7.b) this.J).f33245c.setCardBackgroundColor(ContextCompat.getColor(this, c.b.mp_ad_color_eco_light_green_background));
        ((j7.b) this.J).f33246d.setText(d3(i10, C1(b.c.colorOnSuccessContainer)));
        textView = ((j7.b) this.J).f33246d;
        i12 = ContextCompat.getColor(this, b.e.tpds_text_color_primary);
        textView.setTextColor(i12);
        com.tplink.design.util.accessibility.g.g(((j7.b) this.J).f33245c).r(new l(this));
    }

    /* access modifiers changed from: private */
    public void m3(WifiScheduleBean wifiScheduleBean) {
        if (wifiScheduleBean == null) {
            wifiScheduleBean = null;
        }
        DurationBean durationBean = this.X;
        n3(wifiScheduleBean, (durationBean == null || durationBean.getWifiScheduleDuration() == null) ? 0 : this.X.getWifiScheduleDuration().intValue());
    }

    private void n3(WifiScheduleBean wifiScheduleBean, int i10) {
        int i11;
        TextView textView;
        int i12 = 0;
        if (i10 > 0 || (wifiScheduleBean != null && Boolean.TRUE.equals(wifiScheduleBean.getHasSetWifiSchedule()))) {
            ((j7.b) this.J).f33248f.setVisibility(0);
        } else {
            ((j7.b) this.J).f33248f.setVisibility(8);
        }
        if (wifiScheduleBean == null || !Boolean.TRUE.equals(wifiScheduleBean.getEnable())) {
            ((j7.b) this.J).D.setContentText(c.k.common_off);
            ((j7.b) this.J).f33248f.setCardBackgroundColor(ContextCompat.getColor(this, b.e.tpds_color_card_sheet_background));
            TextView textView2 = ((j7.b) this.J).E;
            int i13 = b.e.tpds_color_text_color_secondary;
            textView2.setText(d3(i10, i13));
            textView = ((j7.b) this.J).E;
            i11 = ContextCompat.getColor(this, i13);
        } else {
            if (wifiScheduleBean.getTimeBegin() != null && wifiScheduleBean.getTimeBegin().intValue() >= 0) {
                i12 = wifiScheduleBean.getTimeBegin().intValue();
            }
            ((j7.b) this.J).D.setContentText(J2(i12, (wifiScheduleBean.getTimeEnd() == null || wifiScheduleBean.getTimeEnd().intValue() < 0) ? 420 : wifiScheduleBean.getTimeEnd().intValue()));
            ((j7.b) this.J).f33248f.setCardBackgroundColor(ContextCompat.getColor(this, c.b.mp_ad_color_eco_light_green_background));
            ((j7.b) this.J).E.setText(d3(i10, C1(b.c.colorOnSuccessContainer)));
            textView = ((j7.b) this.J).E;
            i11 = ContextCompat.getColor(this, b.e.tpds_color_text_color_primary);
        }
        textView.setTextColor(i11);
        com.tplink.design.util.accessibility.g.g(((j7.b) this.J).f33248f).r(new w(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D2 */
    public j7.b t1(@Nullable Bundle bundle) {
        return j7.b.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (EcoModeGeneralViewModel) new w0(this).a(EcoModeGeneralViewModel.class);
        L2();
        h3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_help, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.menu_item_help) {
            return super.onOptionsItemSelected(menuItem);
        }
        e3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.S.z();
    }
}
