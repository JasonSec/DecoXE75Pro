package com.tplink.apps.feature.smart.management.client.view;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.data.iot.client.model.EnumIotLightColorMode;
import com.tplink.apps.data.iot.client.model.base.IotLightBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.widget.ColorPresetView;
import com.tplink.apps.feature.smart.iot.client.widget.ColorTemperatureView;
import com.tplink.apps.feature.smart.iot.client.widget.TPCircleColorView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.widget.LightBrightnessController;
import com.tplink.design.card.TPConstraintCardView;
import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import v8.f0;
import v8.g;
import v8.v0;
import v8.x0;
import v8.y0;
import v8.z0;

@AndroidEntryPoint
public class SmartLightActivity extends i implements View.OnClickListener {

    /* renamed from: ad  reason: collision with root package name */
    private static final Integer f40185ad = 3380479;

    /* renamed from: dc  reason: collision with root package name */
    private static final int f40186dc = 800;

    /* renamed from: ed  reason: collision with root package name */
    private static final Integer f40187ed = 1950463;

    /* renamed from: fd  reason: collision with root package name */
    private static final Integer f40188fd = 16770157;

    /* renamed from: gd  reason: collision with root package name */
    private static final Integer f40189gd = 16741272;

    /* renamed from: hd  reason: collision with root package name */
    private static final int f40190hd = 6500;

    /* renamed from: id  reason: collision with root package name */
    private static final int f40191id = 2700;

    /* renamed from: pc  reason: collision with root package name */
    private static final int f40192pc = 16777215;
    private boolean E3;
    /* access modifiers changed from: private */
    public int E4 = 0;
    /* access modifiers changed from: private */
    public boolean G5 = false;
    private int G6;
    /* access modifiers changed from: private */
    public int M3 = 0;
    private boolean M4;
    private int M5;
    private int O2 = 16777215;
    private int P7;
    private EnumIotLightColorMode P9;
    private int S4 = 0;
    /* access modifiers changed from: private */
    public EnumIotLightColorMode S7;
    /* access modifiers changed from: private */
    public x0 V1;
    /* access modifiers changed from: private */
    public int V2 = 1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public z0 f40193b2;

    /* renamed from: cc  reason: collision with root package name */
    private sb.c f40194cc;

    /* renamed from: i2  reason: collision with root package name */
    private y0 f40195i2;

    /* renamed from: sa  reason: collision with root package name */
    private io.reactivex.disposables.b f40196sa;

    /* renamed from: v2  reason: collision with root package name */
    private IotLightBean f40197v2;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f40198w2;
    /* access modifiers changed from: private */

    /* renamed from: w3  reason: collision with root package name */
    public int f40199w3 = 4600;

    /* renamed from: x1  reason: collision with root package name */
    private f0 f40200x1;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f40201x2;

    /* renamed from: y1  reason: collision with root package name */
    private v0 f40202y1;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f40203y2;

    class a implements TabLayout.d {
        a() {
        }

        public void C(TabLayout.g gVar) {
            int unused = SmartLightActivity.this.E4 = gVar.k();
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(TabLayout.g gVar) {
            SmartLightActivity smartLightActivity = SmartLightActivity.this;
            boolean unused = smartLightActivity.G5 = !smartLightActivity.G5 || SmartLightActivity.this.G5;
            int unused2 = SmartLightActivity.this.M3 = gVar.k();
            SmartLightActivity.this.l4(gVar.k());
        }
    }

    class b implements LightBrightnessController.b {
        b() {
        }

        public void a() {
            if (SmartLightActivity.this.W.e0()) {
                SmartLightActivity.this.V1.f52561j.setBrightness(SmartLightActivity.this.V2, true);
                SmartLightActivity smartLightActivity = SmartLightActivity.this;
                smartLightActivity.onPageReadOnly(((g) smartLightActivity.J).getRoot());
            }
        }

        public void b() {
        }

        public void c(int i10) {
            if (!SmartLightActivity.this.W.e0()) {
                int unused = SmartLightActivity.this.V2 = i10;
                SmartLightActivity.this.V1.f52560i.setText(SmartLightActivity.this.getString(c.k.common_percent_format, new Object[]{Integer.valueOf(i10)}));
                SmartLightActivity.this.d4(i10);
            }
        }
    }

    class c implements ColorTemperatureView.b {
        c() {
        }

        public void a() {
            if (SmartLightActivity.this.W.e0()) {
                SmartLightActivity.this.f40193b2.f52590f.setColorTemp(SmartLightActivity.this.f40199w3);
            }
        }

        public void b(int i10, boolean z10) {
            if (z10) {
                if (!SmartLightActivity.this.W.e0()) {
                    EnumIotLightColorMode unused = SmartLightActivity.this.S7 = EnumIotLightColorMode.TEMPERATURE;
                } else {
                    return;
                }
            }
            int unused2 = SmartLightActivity.this.f40199w3 = i10;
            SmartLightActivity.this.f40193b2.f52593i.setText(SmartLightActivity.this.getString(c.h.mp_iot_common_color_temp_format, new Object[]{Integer.valueOf(i10)}));
        }
    }

    class d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f40207a;

        d(int i10) {
            this.f40207a = i10;
        }

        public void onGlobalLayout() {
            ((g) SmartLightActivity.this.J).getRoot().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            SmartLightActivity.this.W3(((float) ((g) SmartLightActivity.this.J).getRoot().getHeight()) / 2.0f, this.f40207a);
        }
    }

    public SmartLightActivity() {
        EnumIotLightColorMode enumIotLightColorMode = EnumIotLightColorMode.UNKONWN;
        this.S7 = enumIotLightColorMode;
        this.P9 = enumIotLightColorMode;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(boolean z10) {
        if (z10 && this.W.e0()) {
            this.f40195i2.f52571c.setColor(this.O2);
            onPageReadOnly(((g) this.J).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(int i10, boolean z10) {
        if (z10) {
            if (!this.W.e0()) {
                this.O2 = i10;
                this.S7 = EnumIotLightColorMode.COLOR;
            } else {
                return;
            }
        }
        r3(i10);
        if (this.S7 == EnumIotLightColorMode.TEMPERATURE) {
            i10 = 16777215;
        }
        X3(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(Long l10) throws Exception {
        if (z2() && this.E3) {
            EnumIotLightColorMode enumIotLightColorMode = this.P9;
            EnumIotLightColorMode enumIotLightColorMode2 = this.S7;
            if (enumIotLightColorMode != enumIotLightColorMode2) {
                EnumIotLightColorMode enumIotLightColorMode3 = EnumIotLightColorMode.COLOR;
                if (enumIotLightColorMode3 == enumIotLightColorMode2) {
                    int i10 = this.O2;
                    this.M5 = i10;
                    L3(enumIotLightColorMode3, i10, -1);
                } else {
                    EnumIotLightColorMode enumIotLightColorMode4 = EnumIotLightColorMode.TEMPERATURE;
                    if (enumIotLightColorMode4 == enumIotLightColorMode2) {
                        int i11 = this.f40199w3;
                        this.G6 = i11;
                        L3(enumIotLightColorMode4, -1, i11);
                    }
                }
            }
            int i12 = this.V2;
            if (i12 != this.P7) {
                this.P7 = i12;
                M3(i12);
            }
            int i13 = this.G6;
            int i14 = this.f40199w3;
            if (i13 != i14 && EnumIotLightColorMode.TEMPERATURE == this.S7) {
                this.G6 = i14;
                O3(i14);
            }
            int i15 = this.O2;
            if (i15 != this.M5 && EnumIotLightColorMode.COLOR == this.S7) {
                this.M5 = i15;
                N3(i15);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(Void voidR) {
        this.f40193b2.getRoot().setEnabled(true);
        this.f40195i2.getRoot().setEnabled(true);
        this.V1.getRoot().setEnabled(true);
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(Boolean bool) {
        if (Boolean.FALSE.equals(bool)) {
            this.M4 = true;
        }
        this.f40193b2.getRoot().setEnabled(true);
        this.f40195i2.getRoot().setEnabled(true);
        this.V1.getRoot().setEnabled(true);
        E2();
    }

    private void J3() {
        this.V1.f52558g.setColorSelect(false);
        this.V1.f52556e.setColorSelect(false);
        this.V1.f52554c.setColorSelect(false);
        this.V1.f52559h.setColorSelect(false);
        this.V1.f52557f.setColorSelect(false);
        this.f40195i2.f52574f.setColorSelect(false);
        this.f40195i2.f52572d.setColorSelect(false);
        this.f40195i2.f52570b.setColorSelect(false);
        this.f40195i2.f52575g.setColorSelect(false);
        this.f40195i2.f52573e.setColorSelect(false);
    }

    private void K3() {
        this.V1.getRoot().setVisibility(8);
        this.f40193b2.getRoot().setVisibility(8);
        this.f40195i2.getRoot().setVisibility(8);
    }

    private void L3(EnumIotLightColorMode enumIotLightColorMode, int i10, int i11) {
        EnumIotLightColorMode enumIotLightColorMode2;
        EnumIotLightColorMode enumIotLightColorMode3;
        IotLightBean iotLightBean = this.f40197v2;
        if (iotLightBean != null && this.f40203y2 && enumIotLightColorMode == (enumIotLightColorMode3 = EnumIotLightColorMode.COLOR)) {
            iotLightBean.setColor(i10);
            this.f40197v2.setColorMode(enumIotLightColorMode3);
            this.W.J0(this.f40197v2);
        }
        IotLightBean iotLightBean2 = this.f40197v2;
        if (iotLightBean2 != null && this.f40201x2 && enumIotLightColorMode == (enumIotLightColorMode2 = EnumIotLightColorMode.TEMPERATURE)) {
            iotLightBean2.setColor_temperature(i11);
            this.f40197v2.setColorMode(enumIotLightColorMode2);
            this.W.J0(this.f40197v2);
        }
    }

    private void M3(int i10) {
        IotLightBean iotLightBean = this.f40197v2;
        if (iotLightBean != null && this.f40198w2) {
            iotLightBean.setDiming_degree(i10);
            this.W.I0(this.f40197v2);
        }
    }

    private void N3(int i10) {
        IotLightBean iotLightBean = this.f40197v2;
        if (iotLightBean != null && this.f40203y2) {
            iotLightBean.setColor(i10);
            this.f40197v2.setColorMode(EnumIotLightColorMode.COLOR);
            this.W.I0(this.f40197v2);
        }
    }

    private void O3(int i10) {
        IotLightBean iotLightBean = this.f40197v2;
        if (iotLightBean != null && this.f40201x2) {
            iotLightBean.setColor_temperature(i10);
            this.f40197v2.setColorMode(EnumIotLightColorMode.TEMPERATURE);
            this.W.I0(this.f40197v2);
        }
    }

    private void P3(int i10) {
        ConstraintLayout constraintLayout;
        this.f40200x1.f52199o.setVisibility(0);
        if (i10 == 0) {
            constraintLayout = this.V1.getRoot();
        } else if (i10 == 1) {
            constraintLayout = this.f40193b2.getRoot();
        } else if (i10 == 2) {
            constraintLayout = this.f40195i2.getRoot();
        } else {
            return;
        }
        constraintLayout.setVisibility(0);
    }

    private void Q3() {
        int color = this.f40197v2.getColor() > 0 ? this.f40197v2.getColor() : 16777215;
        this.M5 = color;
        this.O2 = color;
        this.f40195i2.f52571c.setColor(color);
    }

    private void R3(int i10) {
        int i11;
        TPCircleColorView tPCircleColorView;
        Integer num;
        if (this.W.e0()) {
            onPageReadOnly(((g) this.J).getRoot());
            return;
        }
        J3();
        this.S7 = EnumIotLightColorMode.COLOR;
        if (i10 != 0) {
            if (i10 == 1) {
                num = f40185ad;
            } else if (i10 == 2) {
                num = f40187ed;
            } else if (i10 == 3) {
                num = f40188fd;
            } else if (i10 == 4) {
                num = f40189gd;
            } else {
                return;
            }
            this.O2 = num.intValue();
            tPCircleColorView = this.f40195i2.f52571c;
            i11 = num.intValue();
        } else {
            i11 = 16777215;
            this.O2 = 16777215;
            tPCircleColorView = this.f40195i2.f52571c;
        }
        tPCircleColorView.setColor(i11);
    }

    private void S3() {
        int color_temp_max = this.f40197v2.getColor_temp_max() > 0 ? this.f40197v2.getColor_temp_max() : 6500;
        int color_temp_min = this.f40197v2.getColor_temp_min() > 0 ? this.f40197v2.getColor_temp_min() : 2700;
        int color_temperature = this.f40197v2.getColor_temperature() > 0 ? this.f40197v2.getColor_temperature() : color_temp_min;
        this.G6 = color_temperature;
        this.f40199w3 = color_temperature;
        this.f40193b2.f52590f.setColorTempRange(color_temp_min, color_temp_max);
        this.f40193b2.f52590f.setColorTemp(this.f40199w3);
        this.f40193b2.f52593i.setText(getString(c.h.mp_iot_common_color_temp_format, new Object[]{Integer.valueOf(this.f40199w3)}));
    }

    private void T3(TabLayout tabLayout, String str, boolean z10) {
        TabLayout.g I = tabLayout.I();
        I.u(c.f.mp_iot_layout_smart_light_tab);
        if (I.g() != null) {
            ((TextView) I.g().findViewById(c.e.light_setting_tap_tv)).setText(str);
        }
        tabLayout.l(I, z10);
    }

    private void U3() {
        TPConstraintCardView tPConstraintCardView;
        String str;
        int i10;
        int i11;
        StringBuilder sb2;
        boolean z10 = true;
        int i12 = 0;
        boolean z11 = this.f40197v2.isEnergyUsageSupport() || this.f40197v2.isTimeUsageSupport();
        if (!this.f40197v2.isEnergyUsageSupport() || !this.f40197v2.isTimeUsageSupport()) {
            z10 = false;
        }
        this.f40202y1.f52528p.setVisibility(z11 ? 0 : 8);
        this.f40202y1.I.setVisibility(z10 ? 0 : 8);
        this.f40202y1.f52538z.setVisibility(z10 ? 0 : 8);
        this.f40202y1.f52529q.setVisibility(z10 ? 0 : 8);
        this.f40202y1.f52523k.setVisibility(z10 ? 8 : 0);
        this.f40202y1.f52519g.setVisibility(z10 ? 8 : 0);
        TPConstraintCardView tPConstraintCardView2 = this.f40202y1.f52515c;
        if (z10) {
            i12 = 8;
        }
        tPConstraintCardView2.setVisibility(i12);
        if (!this.f40197v2.isEnergyUsageSupport() || !this.f40197v2.isTimeUsageSupport()) {
            if (this.f40197v2.isEnergyUsageSupport()) {
                TextView textView = this.f40202y1.f52524l;
                i10 = c.h.mp_iot_sub_page_iot_switch_usage_energy;
                textView.setText(i10);
                this.f40202y1.f52520h.setText(i10);
                this.f40202y1.f52516d.setText(i10);
                TextView textView2 = this.f40202y1.f52526n;
                int i13 = c.h.mp_iot_sub_page_iot_switch_usage_energy_unit;
                textView2.setText(i13);
                this.f40202y1.f52522j.setText(i13);
                this.f40202y1.f52518f.setText(i13);
                this.W.R0(this.f40202y1.f52525m, this.f40197v2.getEnergy_usage_today());
                this.W.R0(this.f40202y1.f52521i, this.f40197v2.getEnergy_usage_past7());
                this.W.R0(this.f40202y1.f52517e, this.f40197v2.getEnergy_usage_past30());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f40202y1.W.getText());
                sb3.append(", ");
                sb3.append(getString(i10));
                sb3.append(kl.a.f87086c);
                sb3.append(this.f40202y1.f52525m.getText());
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                i11 = c.h.mp_iot_kwh_unit;
                sb3.append(getString(i11));
                this.f40202y1.f52523k.setContentDescription(sb3.toString());
                this.f40202y1.f52519g.setContentDescription(this.f40202y1.H.getText() + ", " + getString(i10) + kl.a.f87086c + this.f40202y1.f52521i.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i11));
                sb2 = new StringBuilder();
            } else {
                if (this.f40197v2.isTimeUsageSupport()) {
                    TextView textView3 = this.f40202y1.f52524l;
                    i10 = c.h.mp_iot_smart_device_runtime;
                    textView3.setText(i10);
                    this.f40202y1.f52520h.setText(i10);
                    this.f40202y1.f52516d.setText(i10);
                    TextView textView4 = this.f40202y1.f52526n;
                    int i14 = c.k.parent_control_time_limit_dail_time_hour;
                    textView4.setText(i14);
                    this.f40202y1.f52522j.setText(i14);
                    this.f40202y1.f52518f.setText(i14);
                    this.W.T0(this.f40202y1.f52525m, this.f40197v2.getTime_usage_today());
                    this.W.T0(this.f40202y1.f52521i, this.f40197v2.getTime_usage_past7());
                    this.W.T0(this.f40202y1.f52517e, this.f40197v2.getTime_usage_past30());
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(this.f40202y1.W.getText());
                    sb4.append(", ");
                    sb4.append(getString(i10));
                    sb4.append(kl.a.f87086c);
                    sb4.append(this.f40202y1.f52525m.getText());
                    sb4.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    i11 = c.k.common_hours;
                    sb4.append(getString(i11));
                    this.f40202y1.f52523k.setContentDescription(sb4.toString());
                    this.f40202y1.f52519g.setContentDescription(this.f40202y1.H.getText() + ", " + getString(i10) + kl.a.f87086c + this.f40202y1.f52521i.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i11));
                    sb2 = new StringBuilder();
                }
                V3();
            }
            sb2.append(this.f40202y1.f52537y.getText());
            sb2.append(", ");
            sb2.append(getString(i10));
            sb2.append(kl.a.f87086c);
            sb2.append(this.f40202y1.f52517e.getText());
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(getString(i11));
            str = sb2.toString();
            tPConstraintCardView = this.f40202y1.f52515c;
        } else {
            this.W.T0(this.f40202y1.Q, this.f40197v2.getTime_usage_today());
            this.W.R0(this.f40202y1.L, this.f40197v2.getEnergy_usage_today());
            this.W.T0(this.f40202y1.F, this.f40197v2.getTime_usage_past7());
            this.W.R0(this.f40202y1.C, this.f40197v2.getEnergy_usage_past7());
            this.W.T0(this.f40202y1.f52535w, this.f40197v2.getTime_usage_past30());
            this.W.R0(this.f40202y1.f52532t, this.f40197v2.getEnergy_usage_past30());
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.f40202y1.W.getText());
            sb5.append(", ");
            sb5.append(this.f40202y1.P.getText());
            sb5.append(kl.a.f87086c);
            sb5.append(this.f40202y1.Q.getText());
            sb5.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i15 = c.k.common_hours;
            sb5.append(getString(i15));
            sb5.append(this.f40202y1.K.getText());
            sb5.append(kl.a.f87086c);
            sb5.append(this.f40202y1.L.getText());
            sb5.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i16 = c.h.mp_iot_kwh_unit;
            sb5.append(getString(i16));
            this.f40202y1.I.setContentDescription(sb5.toString());
            this.f40202y1.f52538z.setContentDescription(this.f40202y1.H.getText() + ", " + this.f40202y1.E.getText() + kl.a.f87086c + this.f40202y1.F.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i15) + this.f40202y1.B.getText() + kl.a.f87086c + this.f40202y1.C.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i16));
            str = this.f40202y1.f52537y.getText() + ", " + this.f40202y1.f52534v.getText() + kl.a.f87086c + this.f40202y1.f52535w.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i15) + this.f40202y1.f52531s.getText() + kl.a.f87086c + this.f40202y1.f52532t.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i16);
            tPConstraintCardView = this.f40202y1.f52529q;
        }
        tPConstraintCardView.setContentDescription(str);
        V3();
    }

    private void V3() {
        this.f40202y1.f52528p.setSelected(!this.E3);
        this.f40202y1.X.setSelected(!this.E3);
        TextViewCompat.v(this.f40202y1.X, this.E3 ? PorterDuff.Mode.SRC_IN : null);
        this.f40202y1.W.setSelected(!this.E3);
        this.f40202y1.I.setSelected(!this.E3);
        this.f40202y1.P.setSelected(!this.E3);
        this.f40202y1.Q.setSelected(!this.E3);
        this.f40202y1.S.setSelected(!this.E3);
        this.f40202y1.K.setSelected(!this.E3);
        this.f40202y1.L.setSelected(!this.E3);
        this.f40202y1.M.setSelected(!this.E3);
        this.f40202y1.f52523k.setSelected(!this.E3);
        this.f40202y1.f52524l.setSelected(!this.E3);
        this.f40202y1.f52525m.setSelected(!this.E3);
        this.f40202y1.f52526n.setSelected(!this.E3);
        this.f40202y1.H.setSelected(!this.E3);
        this.f40202y1.f52538z.setSelected(!this.E3);
        this.f40202y1.E.setSelected(!this.E3);
        this.f40202y1.F.setSelected(!this.E3);
        this.f40202y1.G.setSelected(!this.E3);
        this.f40202y1.B.setSelected(!this.E3);
        this.f40202y1.C.setSelected(!this.E3);
        this.f40202y1.D.setSelected(!this.E3);
        this.f40202y1.f52519g.setSelected(!this.E3);
        this.f40202y1.f52520h.setSelected(!this.E3);
        this.f40202y1.f52521i.setSelected(!this.E3);
        this.f40202y1.f52522j.setSelected(!this.E3);
        this.f40202y1.f52537y.setSelected(!this.E3);
        this.f40202y1.f52529q.setSelected(!this.E3);
        this.f40202y1.f52534v.setSelected(!this.E3);
        this.f40202y1.f52535w.setSelected(!this.E3);
        this.f40202y1.f52536x.setSelected(!this.E3);
        this.f40202y1.f52531s.setSelected(!this.E3);
        this.f40202y1.f52532t.setSelected(!this.E3);
        this.f40202y1.f52533u.setSelected(!this.E3);
        this.f40202y1.f52515c.setSelected(!this.E3);
        this.f40202y1.f52516d.setSelected(!this.E3);
        this.f40202y1.f52517e.setSelected(!this.E3);
        this.f40202y1.f52518f.setSelected(!this.E3);
    }

    /* access modifiers changed from: private */
    public void W3(float f10, int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        int i11 = (i10 | -16777216) & 16777215;
        gradientDrawable.setColors(new int[]{Integer.MIN_VALUE | i11, i11 | 251658240});
        gradientDrawable.setGradientCenter(0.5f, 0.5f);
        gradientDrawable.setGradientRadius(f10);
        ((g) this.J).getRoot().setBackground(gradientDrawable);
    }

    private void X3(int i10) {
        if (this.E3) {
            float height = ((float) ((g) this.J).getRoot().getHeight()) / 2.0f;
            if (height == 0.0f) {
                ((g) this.J).getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new d(i10));
            } else {
                W3(height, i10);
            }
        }
    }

    private void Y3() {
        if (!z2() || !this.E3) {
            a4();
        } else {
            b4();
        }
    }

    private void Z3() {
        int diming_degree = this.f40197v2.getDiming_degree();
        if (diming_degree <= 0) {
            diming_degree = 1;
        } else if (diming_degree > 100) {
            diming_degree = 100;
        }
        this.P7 = diming_degree;
        this.V2 = diming_degree;
        this.V1.f52561j.setEnabled(true);
        this.V1.f52561j.setBrightness(diming_degree, true);
        int i10 = 0;
        this.V1.f52560i.setText(getString(c.k.common_percent_format, new Object[]{Integer.valueOf(diming_degree)}));
        d4(diming_degree);
        ConstraintLayout constraintLayout = this.V1.f52555d;
        if (!this.f40203y2) {
            i10 = 8;
        }
        constraintLayout.setVisibility(i10);
    }

    private void a4() {
        G2(true);
        J2();
        ((g) this.J).f52218g.setActivated(true);
        ((g) this.J).f52223l.setActivated(true);
        ((g) this.J).f52216e.setVisibility(8);
        ((g) this.J).getRoot().setBackgroundResource(c.g.mp_iot_ill_smart_bulb_off_bg);
        ((g) this.J).f52221j.getRoot().setActivated(true);
        ((g) this.J).f52221j.f52158c.setActivated(true);
        D2();
    }

    private void b4() {
        G2(false);
        J2();
        ((g) this.J).f52218g.setActivated(false);
        ((g) this.J).f52223l.setActivated(false);
        ((g) this.J).getRoot().setBackground((Drawable) null);
        ((g) this.J).f52216e.setVisibility(0);
        ((g) this.J).f52221j.getRoot().setActivated(false);
        ((g) this.J).f52221j.f52158c.setActivated(false);
        n2();
    }

    private void c4() {
        this.S4 = 0;
        if (!this.G5) {
            this.f40200x1.f52199o.L();
        }
        if (this.f40197v2.isBrightnessControlSupport()) {
            this.f40198w2 = true;
            Z3();
            this.S4++;
        }
        if (this.f40197v2.isColorTemperatureControlSupport()) {
            this.f40201x2 = true;
            S3();
            this.S4++;
        }
        if (this.f40197v2.isChangeColorSupport()) {
            this.f40203y2 = true;
            Q3();
            this.S4++;
        }
        if (!this.G5) {
            f4();
        }
    }

    /* access modifiers changed from: private */
    public void d4(int i10) {
        ((g) this.J).f52216e.setAlpha((float) ((((double) (100 - i10)) * 1.0d) / 100.0d));
    }

    private void e4() {
        this.f40200x1.f52199o.setVisibility(8);
        if (this.f40198w2) {
            this.V1.getRoot().setVisibility(0);
        }
        if (this.f40201x2) {
            this.f40193b2.getRoot().setVisibility(0);
        }
        if (this.f40203y2) {
            this.f40195i2.getRoot().setVisibility(0);
        }
    }

    private void f4() {
        int i10 = this.M4 ? this.E4 : this.M3;
        int i11 = this.S4;
        boolean z10 = true;
        if (i11 == 1) {
            if (this.f40198w2) {
                T3(this.f40200x1.f52199o, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_brightness), true);
            }
            if (this.f40201x2) {
                T3(this.f40200x1.f52199o, getString(c.h.mp_iot_onboarding_led_guide_white), true);
            }
            if (this.f40203y2) {
                T3(this.f40200x1.f52199o, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_color), true);
            }
        } else if (i11 == 2) {
            if (!this.f40198w2) {
                T3(this.f40200x1.f52199o, getString(c.h.mp_iot_onboarding_led_guide_white), i10 == 0);
                T3(this.f40200x1.f52199o, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_color), i10 == 1);
            }
            if (!this.f40201x2) {
                T3(this.f40200x1.f52199o, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_brightness), i10 == 0);
                T3(this.f40200x1.f52199o, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_color), i10 == 1);
            }
            if (!this.f40203y2) {
                T3(this.f40200x1.f52199o, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_brightness), i10 == 0);
                TabLayout tabLayout = this.f40200x1.f52199o;
                String string = getString(c.h.mp_iot_onboarding_led_guide_white);
                if (i10 != 1) {
                    z10 = false;
                }
                T3(tabLayout, string, z10);
            }
        } else if (i11 == 3) {
            T3(this.f40200x1.f52199o, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_brightness), i10 == 0);
            T3(this.f40200x1.f52199o, getString(c.h.mp_iot_onboarding_led_guide_white), i10 == 1);
            TabLayout tabLayout2 = this.f40200x1.f52199o;
            String string2 = getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_color);
            if (i10 != 2) {
                z10 = false;
            }
            T3(tabLayout2, string2, z10);
        }
        this.M4 = false;
    }

    private void g4(int i10) {
        ConstraintLayout constraintLayout;
        this.f40200x1.f52199o.setVisibility(0);
        if (i10 == 0) {
            if (!this.f40198w2) {
                this.f40193b2.getRoot().setVisibility(0);
            }
            if (!this.f40201x2 || !this.f40203y2) {
                constraintLayout = this.V1.getRoot();
            } else {
                return;
            }
        } else if (i10 == 1) {
            if (!this.f40198w2 || !this.f40201x2) {
                this.f40195i2.getRoot().setVisibility(0);
            }
            if (!this.f40203y2) {
                constraintLayout = this.f40193b2.getRoot();
            } else {
                return;
            }
        } else {
            return;
        }
        constraintLayout.setVisibility(0);
    }

    private void h4() {
        this.f40200x1.f52199o.h(new a());
        this.V1.f52561j.setOnBrightnessChangeListener(new b());
        this.f40195i2.f52571c.setOnTouchCancelListener(new y1(this));
        this.f40195i2.f52571c.setOnColorListener(new z1(this));
        this.f40193b2.f52590f.setOnColorTemperatureListener(new c());
        this.f40200x1.f52193i.setOnClickListener(this);
        this.f40200x1.f52189e.setOnClickListener(this);
        this.f40195i2.f52574f.setOnClickListener(this);
        this.f40195i2.f52572d.setOnClickListener(this);
        this.f40195i2.f52570b.setOnClickListener(this);
        this.f40195i2.f52575g.setOnClickListener(this);
        this.f40195i2.f52573e.setOnClickListener(this);
        this.V1.f52558g.setOnClickListener(this);
        this.V1.f52556e.setOnClickListener(this);
        this.V1.f52554c.setOnClickListener(this);
        this.V1.f52559h.setOnClickListener(this);
        this.V1.f52557f.setOnClickListener(this);
    }

    private void i4() {
        s3();
        this.f40196sa = z.interval(800, 800, TimeUnit.MILLISECONDS).subscribeOn(io.reactivex.schedulers.b.d()).observeOn(io.reactivex.schedulers.b.d()).subscribe(new a2(this));
    }

    private void j4() {
        this.W.L().j(this, new s1(this));
        this.W.J().j(this, new x1(this));
    }

    private void k4() {
        this.E3 = this.f40197v2.is_on();
        int i10 = 0;
        this.f40200x1.getRoot().setVisibility(0);
        LinearLayout linearLayout = this.f40200x1.f52192h;
        if (!this.E3) {
            i10 = 4;
        }
        linearLayout.setVisibility(i10);
        this.f40200x1.f52194j.setSelected(!this.E3);
        this.f40200x1.f52195k.setSelected(!this.E3);
        this.f40200x1.f52198n.setSelected(!this.E3);
        this.f40200x1.f52193i.setEnabled(this.f40197v2.isOnAndOffSupport());
        this.f40200x1.f52190f.setSelected(!this.E3);
        this.f40200x1.f52191g.setSelected(!this.E3);
        this.f40200x1.f52198n.setText(getString(this.E3 ? c.k.common_on : c.k.common_off));
        ((g) this.J).f52221j.getRoot().setVisibility(8);
        EnumIotLightColorMode colorMode = this.f40197v2.getColorMode();
        this.P9 = colorMode;
        this.S7 = colorMode;
        U3();
        Y3();
        c4();
        i4();
    }

    /* access modifiers changed from: private */
    public void l4(int i10) {
        K3();
        int i11 = this.S4;
        if (i11 == 1) {
            e4();
        } else if (i11 == 2) {
            g4(i10);
        } else if (i11 == 3) {
            P3(i10);
        }
    }

    private void m4() {
        if (this.f40197v2 == null || !z2() || this.f40197v2.getDetail() == null) {
            this.f40200x1.getRoot().setVisibility(8);
            ((g) this.J).f52221j.getRoot().setVisibility(0);
            Y3();
        } else {
            k4();
        }
        this.f40200x1.f52196l.setVisibility(8);
        this.f40200x1.f52195k.setVisibility(0);
        this.f40200x1.f52196l.clearAnimation();
    }

    private void q3() {
        if (this.W.e0()) {
            onPageReadOnly(((g) this.J).getRoot());
        } else if (this.f40197v2 != null) {
            Animation loadAnimation = AnimationUtils.loadAnimation(getApplication(), c.a.mp_anim_rotate_loading);
            this.f40200x1.f52196l.setVisibility(0);
            this.f40200x1.f52195k.setVisibility(4);
            if (this.f40200x1.f52196l.getAnimation() == null) {
                this.f40200x1.f52196l.startAnimation(loadAnimation);
            }
            this.f40193b2.getRoot().setEnabled(false);
            this.f40195i2.getRoot().setEnabled(false);
            this.V1.getRoot().setEnabled(false);
            IotLightBean iotLightBean = this.f40197v2;
            iotLightBean.setIs_on(this.f40200x1.f52194j.isSelected());
            this.W.M0(iotLightBean);
            this.f40200x1.f52193i.setEnabled(false);
        }
    }

    private void r3(int i10) {
        ColorPresetView colorPresetView;
        J3();
        if (i10 == this.W.B(16777215)) {
            this.V1.f52558g.setColorSelect(true);
            colorPresetView = this.f40195i2.f52574f;
        } else if (i10 == this.W.B(f40185ad.intValue())) {
            this.V1.f52556e.setColorSelect(true);
            colorPresetView = this.f40195i2.f52572d;
        } else if (i10 == this.W.B(f40187ed.intValue())) {
            this.V1.f52554c.setColorSelect(true);
            colorPresetView = this.f40195i2.f52570b;
        } else if (i10 == this.W.B(f40188fd.intValue())) {
            this.V1.f52559h.setColorSelect(true);
            colorPresetView = this.f40195i2.f52575g;
        } else if (i10 == this.W.B(f40189gd.intValue())) {
            this.V1.f52557f.setColorSelect(true);
            colorPresetView = this.f40195i2.f52573e;
        } else {
            return;
        }
        colorPresetView.setColorSelect(true);
    }

    private void s3() {
        io.reactivex.disposables.b bVar = this.f40196sa;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    private void t3() {
        if (s2() instanceof IotLightBean) {
            this.f40197v2 = (IotLightBean) s2();
        }
    }

    private void u3() {
        F2();
        h4();
        com.tplink.design.util.accessibility.g.g(this.f40200x1.f52193i).g().r(new b2(this));
        com.tplink.design.util.accessibility.g.g(this.f40200x1.f52189e).g().r(new c2(this));
        com.tplink.design.util.accessibility.g.g(this.f40202y1.X).o(new d2());
        com.tplink.design.util.accessibility.g.g(this.f40202y1.I).o(new e2());
        com.tplink.design.util.accessibility.g.g(this.f40202y1.f52538z).o(new f2());
        com.tplink.design.util.accessibility.g.g(this.f40202y1.f52529q).o(new t1());
        com.tplink.design.util.accessibility.g.g(this.f40202y1.f52523k).o(new u1());
        com.tplink.design.util.accessibility.g.g(this.f40202y1.f52519g).o(new v1());
        com.tplink.design.util.accessibility.g.g(this.f40202y1.f52515c).o(new w1());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w3() {
        return this.f40200x1.f52198n.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x3() {
        return this.f40200x1.f52191g.getText().toString();
    }

    /* access modifiers changed from: protected */
    public void F2() {
        t3();
        m4();
    }

    public void onClick(View view) {
        int i10;
        if (this.f40194cc == null) {
            this.f40194cc = new sb.c();
        }
        if (!this.f40194cc.b(sb.d.b("com/tplink/apps/feature/smart/management/client/view/SmartLightActivity", "onClick", new Object[]{view}))) {
            int id2 = view.getId();
            if (id2 == c.e.light_color_picker_white || id2 == c.e.light_brightness_color_picker_white) {
                R3(0);
            } else if (id2 == c.e.light_color_picker_deep_blue || id2 == c.e.light_brightness_color_picker_deep_blue) {
                R3(1);
            } else {
                if (id2 == c.e.light_color_picker_blue || id2 == c.e.light_brightness_color_picker_blue) {
                    i10 = 2;
                } else if (id2 == c.e.light_color_picker_yellow || id2 == c.e.light_brightness_color_picker_yellow) {
                    i10 = 3;
                } else if (id2 == c.e.light_color_picker_purple || id2 == c.e.light_brightness_color_picker_purple) {
                    i10 = 4;
                } else if (id2 == c.e.light_schedule_card) {
                    u2();
                    return;
                } else if (id2 == c.e.light_switch_card) {
                    q3();
                    return;
                } else {
                    return;
                }
                R3(i10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        s3();
    }

    /* access modifiers changed from: protected */
    public int q2() {
        return c.f.mp_iot_layout_smart_client_detail_light;
    }

    /* access modifiers changed from: protected */
    public void y2() {
        f0 a10 = f0.a(p2());
        this.f40200x1 = a10;
        this.f40202y1 = v0.a(a10.getRoot());
        f0 f0Var = this.f40200x1;
        this.V1 = f0Var.f52186b;
        this.f40193b2 = f0Var.f52188d;
        this.f40195i2 = f0Var.f52187c;
        u3();
        j4();
    }
}
