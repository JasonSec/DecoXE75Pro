package com.tplink.apps.feature.ecomode.general.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean;
import com.tplink.apps.data.ecomode.general.model.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import j7.c;
import kotlin.d1;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@AndroidEntryPoint
public class EcoModeSelectModeActivity extends s1<c> {

    /* renamed from: v1  reason: collision with root package name */
    private static final String f31114v1 = "power_mode_bean";
    private EcoModeGeneralViewModel S;
    private MenuItem W;
    private PowerModeGeneralBean X;
    private boolean Y;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private final g<Intent> f31115b1 = w2();

    /* renamed from: i1  reason: collision with root package name */
    private sb.c f31116i1;

    private void A2() {
        setTitle(c.h.mp_ad_eco_mode_power_mode);
        if (this.X == null) {
            M2((a) null);
        }
        ((j7.c) this.J).f33277d.getActionRadio().setClickable(false);
        ((j7.c) this.J).f33277d.setOnClickListener(new x0(this));
        ((j7.c) this.J).f33282i.getActionRadio().setClickable(false);
        ((j7.c) this.J).f33282i.setOnClickListener(new y0(this));
        ((j7.c) this.J).f33283j.getActionRadio().setClickable(false);
        ((j7.c) this.J).f33283j.setOnClickListener(new z0(this));
        ((j7.c) this.J).f33280g.setOnClickListener(new a1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            z2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f31116i1 == null) {
            this.f31116i1 = new sb.c();
        }
        if (!this.f31116i1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeSelectModeActivity", "lambda$initView$0", new Object[]{view}))) {
            N2("normal_power");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f31116i1 == null) {
            this.f31116i1 = new sb.c();
        }
        if (!this.f31116i1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeSelectModeActivity", "lambda$initView$1", new Object[]{view}))) {
            N2("low_power");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f31116i1 == null) {
            this.f31116i1 = new sb.c();
        }
        if (!this.f31116i1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeSelectModeActivity", "lambda$initView$2", new Object[]{view}))) {
            N2("super_low_power");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f31116i1 == null) {
            this.f31116i1 = new sb.c();
        }
        if (!this.f31116i1.b(d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeSelectModeActivity", "lambda$initView$3", new Object[]{view}))) {
            y2(this.X);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 G2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(Boolean bool) {
        if (bool != null) {
            J2(true);
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setActionView((View) null);
            }
            if (!bool.booleanValue()) {
                K2(getString(c.k.advanced_setting_failed), ((j7.c) this.J).getRoot());
                MenuItem menuItem2 = this.W;
                if (menuItem2 != null) {
                    menuItem2.setEnabled(true);
                    return;
                }
                return;
            }
            this.Z = false;
            finish();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void I2(Void voidR) {
    }

    private void J2(boolean z10) {
        ((j7.c) this.J).f33277d.setEnabled(z10);
        ((j7.c) this.J).f33282i.setEnabled(z10);
        ((j7.c) this.J).f33283j.setEnabled(z10);
        ((j7.c) this.J).f33280g.setEnabled(z10);
    }

    private void K2(CharSequence charSequence, View view) {
        TPSnackBar.p(view, charSequence, new b1());
    }

    private void L2() {
        this.S.v().j(this, new t0(this));
        this.S.w().j(this, new u0(this));
        this.S.x().j(this, new v0());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004d, code lost:
        if (r4.X.getScheduleMode() == null) goto L_0x005d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void M2(com.tplink.apps.data.ecomode.general.model.a r5) {
        /*
            r4 = this;
            boolean r0 = r4.Z
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            java.lang.String r0 = "all_day"
            java.lang.String r1 = "low_power"
            if (r5 == 0) goto L_0x0050
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.Boolean r3 = r5.h()
            boolean r2 = r2.equals(r3)
            r4.Y = r2
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r5 = r5.j()
            java.io.Serializable r5 = com.tplink.libtputility.serialize.a.a(r5)
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r5 = (com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean) r5
            r4.X = r5
            if (r5 != 0) goto L_0x002c
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r5 = new com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean
            r5.<init>()
            r4.X = r5
        L_0x002c:
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r5 = r4.X
            java.lang.String r5 = r5.getType()
            if (r5 != 0) goto L_0x0039
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r5 = r4.X
            r5.setType(r1)
        L_0x0039:
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r5 = r4.X
            java.lang.String r5 = r5.getType()
            java.lang.String r1 = "normal_power"
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L_0x0062
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r5 = r4.X
            java.lang.String r5 = r5.getScheduleMode()
            if (r5 != 0) goto L_0x0062
            goto L_0x005d
        L_0x0050:
            r5 = 1
            r4.Y = r5
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r5 = new com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean
            r5.<init>()
            r4.X = r5
            r5.setType(r1)
        L_0x005d:
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r5 = r4.X
            r5.setScheduleMode(r0)
        L_0x0062:
            r4.O2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.general.view.EcoModeSelectModeActivity.M2(com.tplink.apps.data.ecomode.general.model.a):void");
    }

    private void N2(String str) {
        if (!str.equals(this.X.getType())) {
            this.Z = true;
            this.X.setType(str);
            if (!"normal_power".equals(str) && this.X.getScheduleMode() == null) {
                this.X.setScheduleMode("all_day");
            }
            O2();
            v2();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void O2() {
        /*
            r8 = this;
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r0 = r8.X
            java.lang.String r0 = r0.getType()
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            T r0 = r8.J
            j7.c r0 = (j7.c) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33277d
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r1 = r8.X
            java.lang.String r1 = r1.getType()
            java.lang.String r2 = "normal_power"
            boolean r1 = r2.equals(r1)
            r0.setActionChecked(r1)
            T r0 = r8.J
            j7.c r0 = (j7.c) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33282i
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r1 = r8.X
            java.lang.String r1 = r1.getType()
            java.lang.String r3 = "low_power"
            boolean r1 = r3.equals(r1)
            r0.setActionChecked(r1)
            T r0 = r8.J
            j7.c r0 = (j7.c) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33283j
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r1 = r8.X
            java.lang.String r1 = r1.getType()
            java.lang.String r4 = "super_low_power"
            boolean r1 = r4.equals(r1)
            r0.setActionChecked(r1)
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r0 = r8.X
            java.lang.String r0 = r0.getType()
            int r1 = r0.hashCode()
            r5 = -965653354(0xffffffffc6714c96, float:-15443.146)
            r6 = 0
            r7 = 1
            if (r1 == r5) goto L_0x0074
            r5 = -687751078(0xffffffffd701c05a, float:-1.42663144E14)
            if (r1 == r5) goto L_0x006c
            r3 = 491003821(0x1d441fad, float:2.595676E-21)
            if (r1 == r3) goto L_0x0064
            goto L_0x007c
        L_0x0064:
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x007c
            r0 = r6
            goto L_0x007d
        L_0x006c:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007c
            r0 = 2
            goto L_0x007d
        L_0x0074:
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x007c
            r0 = r7
            goto L_0x007d
        L_0x007c:
            r0 = -1
        L_0x007d:
            if (r0 == 0) goto L_0x0093
            if (r0 == r7) goto L_0x008a
            T r0 = r8.J
            j7.c r0 = (j7.c) r0
            android.widget.TextView r0 = r0.f33276c
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_low_power_saving_mode_tip
            goto L_0x009b
        L_0x008a:
            T r0 = r8.J
            j7.c r0 = (j7.c) r0
            android.widget.TextView r0 = r0.f33276c
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_super_low_power_saving_mode_tip
            goto L_0x009b
        L_0x0093:
            T r0 = r8.J
            j7.c r0 = (j7.c) r0
            android.widget.TextView r0 = r0.f33276c
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_normal_mode_tip
        L_0x009b:
            r0.setText(r1)
            T r0 = r8.J
            j7.c r0 = (j7.c) r0
            com.tplink.design.text.TPTextView r0 = r0.f33281h
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r1 = r8.X
            java.lang.String r1 = r1.getType()
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x00b3
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_super_power_saving_mode
            goto L_0x00b5
        L_0x00b3:
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_power_saving_mode
        L_0x00b5:
            r0.setText(r1)
            T r0 = r8.J
            j7.c r0 = (j7.c) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33280g
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r1 = r8.X
            java.lang.String r1 = r1.getScheduleMode()
            java.lang.String r3 = "custom"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x00d3
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r1 = r8.X
            java.lang.String r1 = r8.x2(r1)
            goto L_0x00d9
        L_0x00d3:
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_always_on
            java.lang.String r1 = r8.getString(r1)
        L_0x00d9:
            r0.setContentText((java.lang.String) r1)
            T r0 = r8.J
            j7.c r0 = (j7.c) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33279f
            com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean r1 = r8.X
            java.lang.String r1 = r1.getType()
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x00f0
            r6 = 8
        L_0x00f0:
            r0.setVisibility(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.general.view.EcoModeSelectModeActivity.O2():void");
    }

    private void u2() {
        a aVar = new a();
        aVar.m(Boolean.TRUE);
        aVar.l(Boolean.valueOf(this.Y));
        if (this.Y) {
            PowerModeGeneralBean powerModeGeneralBean = new PowerModeGeneralBean();
            powerModeGeneralBean.setType(this.X.getType());
            if (!"normal_power".equals(this.X.getType())) {
                powerModeGeneralBean.setScheduleMode(this.X.getScheduleMode());
                if ("custom".equals(this.X.getScheduleMode())) {
                    powerModeGeneralBean.setTimeBegin(this.X.getTimeBegin());
                    powerModeGeneralBean.setTimeEnd(this.X.getTimeEnd());
                }
            }
            aVar.n(powerModeGeneralBean);
        }
        this.S.Y(aVar);
        J2(false);
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        }
    }

    private void v2() {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    private g<Intent> w2() {
        return registerForActivityResult(new b.n(), new w0(this));
    }

    private String x2(PowerModeGeneralBean powerModeGeneralBean) {
        String str;
        StringBuilder sb2;
        int intValue = powerModeGeneralBean.getTimeBegin() != null ? powerModeGeneralBean.getTimeBegin().intValue() : 1320;
        int intValue2 = powerModeGeneralBean.getTimeEnd() != null ? powerModeGeneralBean.getTimeEnd().intValue() : 420;
        if (PlatformUtils.h(this)) {
            sb2 = new StringBuilder();
            sb2.append(b7.b.u(intValue));
            sb2.append(" - ");
            str = b7.b.u(intValue2);
        } else {
            sb2 = new StringBuilder();
            sb2.append(b7.b.y(intValue));
            sb2.append(" - ");
            str = b7.b.y(intValue2);
        }
        sb2.append(str);
        String sb3 = sb2.toString();
        if (intValue < intValue2) {
            return sb3;
        }
        return sb3 + " (" + getString(c.h.mp_ad_led_next_day) + ")";
    }

    private void y2(PowerModeGeneralBean powerModeGeneralBean) {
        Intent intent = new Intent(this, EcoModeSelectTimeActivity.class);
        intent.putExtra(f31114v1, powerModeGeneralBean);
        this.f31115b1.b(intent);
    }

    private void z2(Intent intent) {
        PowerModeGeneralBean powerModeGeneralBean = (PowerModeGeneralBean) com.tplink.libtputility.serialize.a.a((PowerModeGeneralBean) intent.getSerializableExtra(f31114v1));
        this.X = powerModeGeneralBean;
        ((j7.c) this.J).f33280g.setContentText("custom".equals(powerModeGeneralBean.getScheduleMode()) ? x2(this.X) : getString(c.h.mp_ad_eco_always_on));
        v2();
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        EcoModeGeneralViewModel ecoModeGeneralViewModel = this.S;
        return ecoModeGeneralViewModel != null ? ecoModeGeneralViewModel.E(this.X) : super.O1();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (EcoModeGeneralViewModel) new w0(this).a(EcoModeGeneralViewModel.class);
        A2();
        L2();
    }

    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.W = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        u2();
        return true;
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: t2 */
    public j7.c t1(@androidx.annotation.Nullable Bundle bundle) {
        return j7.c.c(getLayoutInflater());
    }
}
