package com.tplink.apps.feature.ecomode.general.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import b7.b;
import com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.talkback.e;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.widget.a;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import j7.d;
import sb.c;

@AndroidEntryPoint
public class EcoModeSelectTimeActivity extends t1<d> {
    private static final String Y = "power_mode_bean";
    private PowerModeGeneralBean S;
    private boolean W = false;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(boolean z10, int i10, int i11, int i12, boolean z11) {
        TPTwoLineItemView tPTwoLineItemView;
        String y10;
        int i13 = 1320;
        if (z10) {
            this.S.setTimeBegin(Integer.valueOf((((d) this.J).f33290c.getSelectedHour() * 60) + ((d) this.J).f33290c.getSelectedMinute()));
            if (this.S.getTimeBegin() != null) {
                i13 = this.S.getTimeBegin().intValue();
            }
            tPTwoLineItemView = ((d) this.J).f33291d;
            y10 = b.u(i13);
        } else {
            int selectedHour = ((d) this.J).f33290c.getSelectedHour() % 12;
            if (!z11) {
                selectedHour += 12;
            }
            this.S.setTimeBegin(Integer.valueOf((selectedHour * 60) + ((d) this.J).f33290c.getSelectedMinute()));
            if (this.S.getTimeBegin() != null) {
                i13 = this.S.getTimeBegin().intValue();
            }
            tPTwoLineItemView = ((d) this.J).f33291d;
            y10 = b.y(i13);
        }
        tPTwoLineItemView.setContentText(y10);
        L2();
        N2();
        if (e.c(this)) {
            ((d) this.J).getRoot().announceForAccessibility(((d) this.J).f33290c.getContentDescription());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(boolean z10, int i10, int i11, int i12, boolean z11) {
        if (z10) {
            this.S.setTimeEnd(Integer.valueOf((((d) this.J).f33297j.getSelectedHour() * 60) + ((d) this.J).f33297j.getSelectedMinute()));
        } else {
            int selectedHour = ((d) this.J).f33297j.getSelectedHour() % 12;
            if (!z11) {
                selectedHour += 12;
            }
            this.S.setTimeEnd(Integer.valueOf((selectedHour * 60) + ((d) this.J).f33297j.getSelectedMinute()));
        }
        L2();
        N2();
        if (e.c(this)) {
            ((d) this.J).getRoot().announceForAccessibility(((d) this.J).f33297j.getContentDescription());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(sb.d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeSelectTimeActivity", "lambda$initView$0", new Object[]{view}))) {
            M2("all_day");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(sb.d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeSelectTimeActivity", "lambda$initView$1", new Object[]{view}))) {
            M2("custom");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(sb.d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeSelectTimeActivity", "lambda$initView$2", new Object[]{view}))) {
            v2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(sb.d.b("com/tplink/apps/feature/ecomode/general/view/EcoModeSelectTimeActivity", "lambda$initView$3", new Object[]{view}))) {
            w2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String G2() {
        if (((d) this.J).f33290c.getVisibility() == 0) {
            return g.s(((d) this.J).f33291d.getTitle().getText().toString(), ((d) this.J).f33291d.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_expanded));
        }
        return g.s(((d) this.J).f33291d.getTitle().getText().toString(), ((d) this.J).f33291d.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H2() {
        return getString(((d) this.J).f33290c.getVisibility() == 0 ? c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details : c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I2() {
        if (((d) this.J).f33297j.getVisibility() == 0) {
            return g.s(((d) this.J).f33298k.getTitle().getText().toString(), ((d) this.J).f33298k.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_expanded));
        }
        return g.s(((d) this.J).f33298k.getTitle().getText().toString(), ((d) this.J).f33298k.getContent().getText().toString(), getString(c.h.mp_ad_eco_mode_accessibility_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J2() {
        return getString(((d) this.J).f33297j.getVisibility() == 0 ? c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details : c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details);
    }

    private void K2() {
        g.g(((d) this.J).f33291d).r(new f1(this)).h(new g1(this));
        g.g(((d) this.J).f33298k).r(new h1(this)).h(new i1(this));
    }

    private void L2() {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        if (this.S.getTimeBegin() != null && this.S.getTimeEnd() != null) {
            if (this.S.getTimeBegin().intValue() < this.S.getTimeEnd().intValue()) {
                tPTwoLineItemView = ((d) this.J).f33298k;
                str = this.W ? b.u(this.S.getTimeEnd().intValue()) : b.y(this.S.getTimeEnd().intValue());
            } else {
                tPTwoLineItemView = ((d) this.J).f33298k;
                Object[] objArr = new Object[2];
                objArr[0] = this.W ? b.u(this.S.getTimeEnd().intValue()) : b.y(this.S.getTimeEnd().intValue());
                objArr[1] = "(" + getString(c.h.mp_ad_led_next_day) + ")";
                str = String.format(a.f31077a, objArr);
            }
            tPTwoLineItemView.setContentText(str);
        }
    }

    private void M2(String str) {
        if (!str.equals(this.S.getScheduleMode())) {
            this.S.setScheduleMode(str);
            if ("custom".equals(str)) {
                if (this.S.getTimeBegin() == null) {
                    this.S.setTimeBegin(1320);
                }
                if (this.S.getTimeEnd() == null) {
                    this.S.setTimeEnd(420);
                }
            }
            O2();
        }
    }

    private void N2() {
        String str;
        TextView textView;
        String str2;
        String str3;
        if (this.S.getTimeBegin() != null && this.S.getTimeEnd() != null) {
            if (this.W) {
                textView = ((d) this.J).f33296i;
                int i10 = c.h.mp_ad_eco_mode_power_mode_period_tip;
                Object[] objArr = new Object[2];
                objArr[0] = b.u(this.S.getTimeBegin().intValue());
                if (this.S.getTimeBegin().intValue() < this.S.getTimeEnd().intValue()) {
                    str3 = b.u(this.S.getTimeEnd().intValue());
                } else {
                    str3 = String.format(a.f31077a, new Object[]{b.u(this.S.getTimeEnd().intValue()), "(" + getString(c.h.mp_ad_led_next_day) + ")"});
                }
                objArr[1] = str3;
                str = getString(i10, objArr);
            } else {
                textView = ((d) this.J).f33296i;
                int i11 = c.h.mp_ad_eco_mode_power_mode_period_tip;
                Object[] objArr2 = new Object[2];
                objArr2[0] = b.y(this.S.getTimeBegin().intValue());
                if (this.S.getTimeBegin().intValue() < this.S.getTimeEnd().intValue()) {
                    str2 = b.y(this.S.getTimeEnd().intValue());
                } else {
                    str2 = String.format(a.f31077a, new Object[]{b.y(this.S.getTimeEnd().intValue()), "(" + getString(c.h.mp_ad_led_next_day) + ")"});
                }
                objArr2[1] = str2;
                str = getString(i11, objArr2);
            }
            textView.setText(str);
        }
    }

    private void O2() {
        ((d) this.J).f33289b.setActionChecked("all_day".equals(this.S.getScheduleMode()));
        ((d) this.J).f33293f.setActionChecked("custom".equals(this.S.getScheduleMode()));
        if (!(this.S.getTimeBegin() == null || this.S.getTimeEnd() == null)) {
            ((d) this.J).f33291d.setContentText(this.W ? b.u(this.S.getTimeBegin().intValue()) : b.y(this.S.getTimeBegin().intValue()));
            L2();
            N2();
        }
        ((d) this.J).f33295h.setVisibility("custom".equals(this.S.getScheduleMode()) ? 0 : 8);
        ((d) this.J).f33290c.setVisibility(8);
        ((d) this.J).f33297j.setVisibility(8);
    }

    private void v2() {
        int i10;
        int i11;
        if (((d) this.J).f33290c.getVisibility() == 0) {
            ((d) this.J).f33290c.setVisibility(8);
        } else {
            ((d) this.J).f33297j.setVisibility(8);
            ((d) this.J).f33290c.setVisibility(0);
            if (this.S.getTimeBegin() != null) {
                i11 = this.S.getTimeBegin().intValue() / 60;
                i10 = this.S.getTimeBegin().intValue() % 60;
            } else {
                i11 = 22;
                i10 = 0;
            }
            if (this.W) {
                ((d) this.J).f33290c.setTimeFor24(i11, i10, 0);
            } else if (i11 < 12) {
                ((d) this.J).f33290c.setTimeFor12(i11, i10, 0, true);
            } else if (i11 == 12) {
                ((d) this.J).f33290c.setTimeFor12(i11, i10, 0, false);
            } else {
                ((d) this.J).f33290c.setTimeFor12(i11 - 12, i10, 0, false);
            }
        }
        ((d) this.J).f33290c.setOnTimeSelectedListener(new d1(this));
    }

    private void w2() {
        int i10;
        int i11;
        if (((d) this.J).f33297j.getVisibility() == 0) {
            ((d) this.J).f33297j.setVisibility(8);
            ((d) this.J).f33298k.K(false);
        } else {
            ((d) this.J).f33290c.setVisibility(8);
            ((d) this.J).f33297j.setVisibility(0);
            ((d) this.J).f33298k.K(true);
            if (this.S.getTimeEnd() != null) {
                i11 = this.S.getTimeEnd().intValue() / 60;
                i10 = this.S.getTimeEnd().intValue() % 60;
            } else {
                i11 = 22;
                i10 = 0;
            }
            if (this.W) {
                ((d) this.J).f33297j.setTimeFor24(i11, i10, 0);
            } else if (i11 < 12) {
                ((d) this.J).f33297j.setTimeFor12(i11, i10, 0, true);
            } else {
                TPTimePickerView tPTimePickerView = ((d) this.J).f33297j;
                if (i11 != 12) {
                    i11 -= 12;
                }
                tPTimePickerView.setTimeFor12(i11, i10, 0, false);
            }
        }
        ((d) this.J).f33297j.setOnTimeSelectedListener(new e1(this));
    }

    private void x2() {
        Intent intent = new Intent();
        intent.putExtra(Y, this.S);
        setResult(-1, intent);
        finish();
    }

    private void y2() {
        PowerModeGeneralBean powerModeGeneralBean = (PowerModeGeneralBean) getIntent().getSerializableExtra(Y);
        this.S = powerModeGeneralBean;
        if (powerModeGeneralBean == null) {
            PowerModeGeneralBean powerModeGeneralBean2 = new PowerModeGeneralBean();
            this.S = powerModeGeneralBean2;
            powerModeGeneralBean2.setType("low_power");
            this.S.setScheduleMode("all_day");
        }
    }

    private void z2() {
        setTitle(c.h.mp_ad_eco_mode_schedule);
        this.W = PlatformUtils.h(this);
        ((d) this.J).f33289b.getActionRadio().setClickable(false);
        ((d) this.J).f33289b.setOnClickListener(new j1(this));
        ((d) this.J).f33293f.getActionRadio().setClickable(false);
        ((d) this.J).f33293f.setOnClickListener(new k1(this));
        ((d) this.J).f33291d.setOnClickListener(new l1(this));
        ((d) this.J).f33298k.setOnClickListener(new m1(this));
        K2();
        O2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        y2();
        z2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_done, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_done) {
            return super.onOptionsItemSelected(menuItem);
        }
        x2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.W = PlatformUtils.h(this);
        O2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: u2 */
    public d t1(@Nullable Bundle bundle) {
        return d.c(getLayoutInflater());
    }
}
