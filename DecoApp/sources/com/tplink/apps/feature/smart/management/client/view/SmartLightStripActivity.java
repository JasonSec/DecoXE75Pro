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
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.data.iot.client.model.EnumIotLightColorMode;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.data.iot.client.model.base.LightingEffectBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.widget.ColorPresetView;
import com.tplink.apps.feature.smart.iot.client.widget.ColorTemperatureView;
import com.tplink.apps.feature.smart.iot.client.widget.TPCircleColorView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.bean.analysis.SmartDeviceAnalysisBean;
import com.tplink.apps.feature.smart.management.widget.LightBrightnessController;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.z;
import java.util.List;
import java.util.concurrent.TimeUnit;
import pb.b;
import v8.d1;
import v8.g;
import v8.g0;
import v8.v0;
import v8.x0;
import v8.y0;
import v8.z0;

@AndroidEntryPoint
public class SmartLightStripActivity extends j implements View.OnClickListener {

    /* renamed from: ed  reason: collision with root package name */
    private static final int f40209ed = 800;

    /* renamed from: fd  reason: collision with root package name */
    private static final int f40210fd = 16777215;

    /* renamed from: gd  reason: collision with root package name */
    private static final Integer f40211gd = 3380479;

    /* renamed from: hd  reason: collision with root package name */
    private static final Integer f40212hd = 1950463;

    /* renamed from: id  reason: collision with root package name */
    private static final Integer f40213id = 16770157;

    /* renamed from: jd  reason: collision with root package name */
    private static final Integer f40214jd = 16741272;

    /* renamed from: kd  reason: collision with root package name */
    private static final int f40215kd = 6500;

    /* renamed from: ld  reason: collision with root package name */
    private static final int f40216ld = 2700;

    /* renamed from: md  reason: collision with root package name */
    private static final String f40217md = "LightEffectDialogFragment";
    private LightingEffectBean E3;
    /* access modifiers changed from: private */
    public int E4 = 0;
    private int G5 = 0;
    private int G6;
    private boolean M3;
    /* access modifiers changed from: private */
    public int M4 = 0;
    /* access modifiers changed from: private */
    public boolean M5 = false;
    private int O2 = 16777215;
    private int P7;
    private LightingEffectBean P9;
    private boolean S4;
    private int S7;
    /* access modifiers changed from: private */
    public x0 V1;
    /* access modifiers changed from: private */
    public int V2 = 1;

    /* renamed from: ad  reason: collision with root package name */
    private sb.c f40218ad;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public z0 f40219b2;

    /* renamed from: cc  reason: collision with root package name */
    private EnumIotLightColorMode f40220cc;

    /* renamed from: dc  reason: collision with root package name */
    private io.reactivex.disposables.b f40221dc;

    /* renamed from: i2  reason: collision with root package name */
    private y0 f40222i2;

    /* renamed from: pc  reason: collision with root package name */
    private com.tplink.apps.feature.smart.iot.client.adapter.b f40223pc;
    /* access modifiers changed from: private */

    /* renamed from: sa  reason: collision with root package name */
    public EnumIotLightColorMode f40224sa;

    /* renamed from: v2  reason: collision with root package name */
    private IotLightStripBean f40225v2;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f40226w2;
    /* access modifiers changed from: private */

    /* renamed from: w3  reason: collision with root package name */
    public int f40227w3 = 4600;

    /* renamed from: x1  reason: collision with root package name */
    private g0 f40228x1;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f40229x2;

    /* renamed from: y1  reason: collision with root package name */
    private v0 f40230y1;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f40231y2;

    class a implements TabLayout.d {
        a() {
        }

        public void C(TabLayout.g gVar) {
            int unused = SmartLightStripActivity.this.M4 = gVar.k();
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(TabLayout.g gVar) {
            SmartLightStripActivity smartLightStripActivity = SmartLightStripActivity.this;
            boolean unused = smartLightStripActivity.M5 = !smartLightStripActivity.M5 || SmartLightStripActivity.this.M5;
            int unused2 = SmartLightStripActivity.this.E4 = gVar.k();
            SmartLightStripActivity.this.v4(gVar.k());
        }
    }

    class b implements LightBrightnessController.b {
        b() {
        }

        public void a() {
            if (SmartLightStripActivity.this.W.e0()) {
                SmartLightStripActivity.this.V1.f52561j.setBrightness(SmartLightStripActivity.this.V2, true);
                SmartLightStripActivity smartLightStripActivity = SmartLightStripActivity.this;
                smartLightStripActivity.onPageReadOnly(((g) smartLightStripActivity.J).getRoot());
            }
        }

        public void b() {
        }

        public void c(int i10) {
            if (!SmartLightStripActivity.this.W.e0()) {
                int unused = SmartLightStripActivity.this.V2 = i10;
                SmartLightStripActivity.this.V1.f52560i.setText(SmartLightStripActivity.this.getString(c.k.common_percent_format, new Object[]{Integer.valueOf(i10)}));
                SmartLightStripActivity.this.l4(i10);
            }
        }
    }

    class c implements ColorTemperatureView.b {
        c() {
        }

        public void a() {
            if (SmartLightStripActivity.this.W.e0()) {
                SmartLightStripActivity.this.f40219b2.f52590f.setColorTemp(SmartLightStripActivity.this.f40227w3);
            }
        }

        public void b(int i10, boolean z10) {
            if (z10) {
                if (!SmartLightStripActivity.this.W.e0()) {
                    EnumIotLightColorMode unused = SmartLightStripActivity.this.f40224sa = EnumIotLightColorMode.TEMPERATURE;
                } else {
                    return;
                }
            }
            int unused2 = SmartLightStripActivity.this.f40227w3 = i10;
            SmartLightStripActivity.this.f40219b2.f52593i.setText(SmartLightStripActivity.this.getString(c.h.mp_iot_common_color_temp_format, new Object[]{Integer.valueOf(i10)}));
        }
    }

    class d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f40235a;

        d(int i10) {
            this.f40235a = i10;
        }

        public void onGlobalLayout() {
            ((g) SmartLightStripActivity.this.J).getRoot().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            SmartLightStripActivity.this.d4(((float) ((g) SmartLightStripActivity.this.J).getRoot().getHeight()) / 2.0f, this.f40235a);
        }
    }

    public SmartLightStripActivity() {
        EnumIotLightColorMode enumIotLightColorMode = EnumIotLightColorMode.UNKONWN;
        this.f40224sa = enumIotLightColorMode;
        this.f40220cc = enumIotLightColorMode;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String A3() {
        return this.f40228x1.f52233j.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(boolean z10) {
        if (z10 && this.W.e0()) {
            this.f40222i2.f52571c.setColor(this.O2);
            onPageReadOnly(((g) this.J).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(int i10, boolean z10) {
        if (z10) {
            if (!this.W.e0()) {
                this.O2 = i10;
                this.f40224sa = EnumIotLightColorMode.COLOR;
            } else {
                return;
            }
        }
        t3(i10);
        EnumIotLightColorMode enumIotLightColorMode = this.f40224sa;
        if (enumIotLightColorMode == EnumIotLightColorMode.TEMPERATURE) {
            i10 = 16777215;
        } else if (enumIotLightColorMode == EnumIotLightColorMode.EFFECT) {
            k4();
            return;
        }
        e4(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        LightingEffectBean lightingEffectBean;
        if (this.f40218ad == null) {
            this.f40218ad = new sb.c();
        }
        if (!this.f40218ad.b(sb.d.b("com/tplink/apps/feature/smart/management/client/view/SmartLightStripActivity", "lambda$showLightEffectView$14", new Object[]{view})) && (lightingEffectBean = (LightingEffectBean) view.getTag()) != null) {
            this.E3 = lightingEffectBean;
            this.f40224sa = EnumIotLightColorMode.EFFECT;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(TPModalBottomSheet tPModalBottomSheet, View view) {
        d1 a10 = d1.a(view);
        a10.f52160b.setLayoutManager(new GridLayoutManager(this, 3));
        a10.f52160b.setAdapter(this.f40223pc);
        this.f40223pc.m(new h2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(Long l10) throws Exception {
        if (z2() && this.M3) {
            EnumIotLightColorMode enumIotLightColorMode = this.f40220cc;
            EnumIotLightColorMode enumIotLightColorMode2 = this.f40224sa;
            if (enumIotLightColorMode != enumIotLightColorMode2) {
                EnumIotLightColorMode enumIotLightColorMode3 = EnumIotLightColorMode.COLOR;
                if (enumIotLightColorMode3 == enumIotLightColorMode2) {
                    int i10 = this.O2;
                    this.G6 = i10;
                    R3(enumIotLightColorMode3, i10, -1, (LightingEffectBean) null);
                } else {
                    EnumIotLightColorMode enumIotLightColorMode4 = EnumIotLightColorMode.TEMPERATURE;
                    if (enumIotLightColorMode4 == enumIotLightColorMode2) {
                        int i11 = this.f40227w3;
                        this.P7 = i11;
                        R3(enumIotLightColorMode4, -1, i11, (LightingEffectBean) null);
                    } else {
                        EnumIotLightColorMode enumIotLightColorMode5 = EnumIotLightColorMode.EFFECT;
                        if (enumIotLightColorMode5 == enumIotLightColorMode2) {
                            LightingEffectBean lightingEffectBean = this.E3;
                            this.P9 = lightingEffectBean;
                            R3(enumIotLightColorMode5, -1, -1, lightingEffectBean);
                        }
                    }
                }
            }
            int i12 = this.V2;
            if (i12 != this.S7) {
                this.S7 = i12;
                S3(i12);
            }
            int i13 = this.P7;
            int i14 = this.f40227w3;
            if (i13 != i14 && EnumIotLightColorMode.TEMPERATURE == this.f40224sa) {
                this.P7 = i14;
                V3(i14);
            }
            int i15 = this.O2;
            if (i15 != this.G6 && EnumIotLightColorMode.COLOR == this.f40224sa) {
                this.G6 = i15;
                T3(i15);
            }
            LightingEffectBean lightingEffectBean2 = this.E3;
            if (lightingEffectBean2 != this.P9 && EnumIotLightColorMode.EFFECT == this.f40224sa) {
                this.P9 = lightingEffectBean2;
                U3(lightingEffectBean2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(Void voidR) {
        this.f40219b2.getRoot().setEnabled(true);
        this.f40222i2.getRoot().setEnabled(true);
        this.V1.getRoot().setEnabled(true);
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(Boolean bool) {
        if (Boolean.FALSE.equals(bool)) {
            this.S4 = true;
        }
        this.f40219b2.getRoot().setEnabled(true);
        this.f40222i2.getRoot().setEnabled(true);
        this.V1.getRoot().setEnabled(true);
        E2();
        O3(bool);
    }

    private void O3(Boolean bool) {
        com.tplink.apps.feature.smart.iot.client.adapter.b bVar = this.f40223pc;
        if (bVar != null && bVar.h()) {
            LightingEffectBean f10 = this.f40223pc.f();
            if (!Boolean.TRUE.equals(bool)) {
                this.E3 = f10;
                this.f40223pc.o(f10);
                Fragment s02 = B0().s0(f40217md);
                if (!(!(s02 instanceof TPModalBottomSheet) || ((TPModalBottomSheet) s02).getDialog() == null || s02.getView() == null)) {
                    TPSnackBar.t(((TPModalBottomSheet) s02).getDialog(), getString(c.k.advanced_setting_failed), s02.getView().findViewById(b.h.bottom_sheet_topbar));
                }
            } else {
                k4();
            }
            this.f40223pc.n();
        }
    }

    private void P3() {
        this.V1.f52558g.setColorSelect(false);
        this.V1.f52556e.setColorSelect(false);
        this.V1.f52554c.setColorSelect(false);
        this.V1.f52559h.setColorSelect(false);
        this.V1.f52557f.setColorSelect(false);
        this.f40222i2.f52574f.setColorSelect(false);
        this.f40222i2.f52572d.setColorSelect(false);
        this.f40222i2.f52570b.setColorSelect(false);
        this.f40222i2.f52575g.setColorSelect(false);
        this.f40222i2.f52573e.setColorSelect(false);
    }

    private void Q3() {
        this.V1.getRoot().setVisibility(8);
        this.f40219b2.getRoot().setVisibility(8);
        this.f40222i2.getRoot().setVisibility(8);
    }

    private void R3(EnumIotLightColorMode enumIotLightColorMode, int i10, int i11, LightingEffectBean lightingEffectBean) {
        EnumIotLightColorMode enumIotLightColorMode2;
        EnumIotLightColorMode enumIotLightColorMode3;
        EnumIotLightColorMode enumIotLightColorMode4;
        IotLightStripBean iotLightStripBean = this.f40225v2;
        if (iotLightStripBean != null && this.f40231y2 && enumIotLightColorMode == (enumIotLightColorMode4 = EnumIotLightColorMode.COLOR)) {
            iotLightStripBean.setColor(i10);
            this.f40225v2.setColorMode(enumIotLightColorMode4);
            this.W.J0(this.f40225v2);
        }
        IotLightStripBean iotLightStripBean2 = this.f40225v2;
        if (iotLightStripBean2 != null && this.f40229x2 && enumIotLightColorMode == (enumIotLightColorMode3 = EnumIotLightColorMode.TEMPERATURE)) {
            iotLightStripBean2.setColor_temperature(i11);
            this.f40225v2.setColorMode(enumIotLightColorMode3);
            this.W.J0(this.f40225v2);
        }
        IotLightStripBean iotLightStripBean3 = this.f40225v2;
        if (iotLightStripBean3 != null && enumIotLightColorMode == (enumIotLightColorMode2 = EnumIotLightColorMode.EFFECT)) {
            iotLightStripBean3.setLightingEffect(lightingEffectBean);
            this.f40225v2.setColorMode(enumIotLightColorMode2);
            this.W.J0(this.f40225v2);
        }
    }

    private void S3(int i10) {
        IotLightStripBean iotLightStripBean = this.f40225v2;
        if (iotLightStripBean != null && this.f40226w2) {
            iotLightStripBean.setDiming_degree(i10);
            this.W.I0(this.f40225v2);
        }
    }

    private void T3(int i10) {
        IotLightStripBean iotLightStripBean = this.f40225v2;
        if (iotLightStripBean != null && this.f40231y2) {
            iotLightStripBean.setColor(i10);
            this.f40225v2.setColorMode(EnumIotLightColorMode.COLOR);
            this.W.I0(this.f40225v2);
        }
    }

    private void U3(LightingEffectBean lightingEffectBean) {
        IotLightStripBean iotLightStripBean = this.f40225v2;
        if (iotLightStripBean != null) {
            iotLightStripBean.setLightingEffect(lightingEffectBean);
            this.f40225v2.setColorMode(EnumIotLightColorMode.EFFECT);
            this.W.J0(this.f40225v2);
        }
    }

    private void V3(int i10) {
        IotLightStripBean iotLightStripBean = this.f40225v2;
        if (iotLightStripBean != null && this.f40229x2) {
            iotLightStripBean.setColor_temperature(i10);
            this.f40225v2.setColorMode(EnumIotLightColorMode.TEMPERATURE);
            this.W.I0(this.f40225v2);
        }
    }

    private void W3(int i10) {
        ConstraintLayout constraintLayout;
        this.f40228x1.f52241r.setVisibility(0);
        if (i10 == 0) {
            constraintLayout = this.V1.getRoot();
        } else if (i10 == 1) {
            constraintLayout = this.f40219b2.getRoot();
        } else if (i10 == 2) {
            constraintLayout = this.f40222i2.getRoot();
        } else {
            return;
        }
        constraintLayout.setVisibility(0);
    }

    private void X3() {
        int color = this.f40225v2.getColor() > 0 ? this.f40225v2.getColor() : 16777215;
        this.G6 = color;
        this.O2 = color;
        this.f40222i2.f52571c.setColor(color);
    }

    private void Y3(int i10) {
        int i11;
        TPCircleColorView tPCircleColorView;
        Integer num;
        if (this.W.e0()) {
            onPageReadOnly(((g) this.J).getRoot());
            return;
        }
        P3();
        this.f40224sa = EnumIotLightColorMode.COLOR;
        if (i10 != 0) {
            if (i10 == 1) {
                num = f40211gd;
            } else if (i10 == 2) {
                num = f40212hd;
            } else if (i10 == 3) {
                num = f40213id;
            } else if (i10 == 4) {
                num = f40214jd;
            } else {
                return;
            }
            this.O2 = num.intValue();
            tPCircleColorView = this.f40222i2.f52571c;
            i11 = num.intValue();
        } else {
            i11 = 16777215;
            this.O2 = 16777215;
            tPCircleColorView = this.f40222i2.f52571c;
        }
        tPCircleColorView.setColor(i11);
    }

    private void Z3() {
        int color_temp_max = this.f40225v2.getColor_temp_max() > 0 ? this.f40225v2.getColor_temp_max() : 6500;
        int color_temp_min = this.f40225v2.getColor_temp_min() > 0 ? this.f40225v2.getColor_temp_min() : 2700;
        int color_temperature = this.f40225v2.getColor_temperature() > 0 ? this.f40225v2.getColor_temperature() : color_temp_min;
        this.P7 = color_temperature;
        this.f40227w3 = color_temperature;
        this.f40219b2.f52590f.setColorTempRange(color_temp_min, color_temp_max);
        this.f40219b2.f52590f.setColorTemp(this.f40227w3);
        this.f40219b2.f52593i.setText(getString(c.h.mp_iot_common_color_temp_format, new Object[]{Integer.valueOf(this.f40227w3)}));
    }

    private void a4(TabLayout tabLayout, String str, boolean z10) {
        TabLayout.g I = tabLayout.I();
        I.u(c.f.mp_iot_layout_smart_light_tab);
        if (I.g() != null) {
            ((TextView) I.g().findViewById(c.e.light_setting_tap_tv)).setText(str);
        }
        tabLayout.l(I, z10);
    }

    private void b4() {
        TPConstraintCardView tPConstraintCardView;
        String str;
        int i10;
        int i11;
        StringBuilder sb2;
        boolean z10 = true;
        int i12 = 0;
        boolean z11 = this.f40225v2.isEnergyUsageSupport() || this.f40225v2.isTimeUsageSupport();
        if (!this.f40225v2.isEnergyUsageSupport() || !this.f40225v2.isTimeUsageSupport()) {
            z10 = false;
        }
        this.f40230y1.f52528p.setVisibility(z11 ? 0 : 8);
        this.f40230y1.I.setVisibility(z10 ? 0 : 8);
        this.f40230y1.f52538z.setVisibility(z10 ? 0 : 8);
        this.f40230y1.f52529q.setVisibility(z10 ? 0 : 8);
        this.f40230y1.f52523k.setVisibility(z10 ? 8 : 0);
        this.f40230y1.f52519g.setVisibility(z10 ? 8 : 0);
        TPConstraintCardView tPConstraintCardView2 = this.f40230y1.f52515c;
        if (z10) {
            i12 = 8;
        }
        tPConstraintCardView2.setVisibility(i12);
        if (!this.f40225v2.isEnergyUsageSupport() || !this.f40225v2.isTimeUsageSupport()) {
            if (this.f40225v2.isEnergyUsageSupport()) {
                TextView textView = this.f40230y1.f52524l;
                i10 = c.h.mp_iot_sub_page_iot_switch_usage_energy;
                textView.setText(i10);
                this.f40230y1.f52520h.setText(i10);
                this.f40230y1.f52516d.setText(i10);
                TextView textView2 = this.f40230y1.f52526n;
                int i13 = c.h.mp_iot_sub_page_iot_switch_usage_energy_unit;
                textView2.setText(i13);
                this.f40230y1.f52522j.setText(i13);
                this.f40230y1.f52518f.setText(i13);
                this.W.R0(this.f40230y1.f52525m, this.f40225v2.getEnergy_usage_today());
                this.W.R0(this.f40230y1.f52521i, this.f40225v2.getEnergy_usage_past7());
                this.W.R0(this.f40230y1.f52517e, this.f40225v2.getEnergy_usage_past30());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f40230y1.W.getText());
                sb3.append(", ");
                sb3.append(getString(i10));
                sb3.append(kl.a.f87086c);
                sb3.append(this.f40230y1.f52525m.getText());
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                i11 = c.h.mp_iot_kwh_unit;
                sb3.append(getString(i11));
                this.f40230y1.f52523k.setContentDescription(sb3.toString());
                this.f40230y1.f52519g.setContentDescription(this.f40230y1.H.getText() + ", " + getString(i10) + kl.a.f87086c + this.f40230y1.f52521i.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i11));
                sb2 = new StringBuilder();
            } else {
                if (this.f40225v2.isTimeUsageSupport()) {
                    TextView textView3 = this.f40230y1.f52524l;
                    i10 = c.h.mp_iot_smart_device_runtime;
                    textView3.setText(i10);
                    this.f40230y1.f52520h.setText(i10);
                    this.f40230y1.f52516d.setText(i10);
                    TextView textView4 = this.f40230y1.f52526n;
                    int i14 = c.k.parent_control_time_limit_dail_time_hour;
                    textView4.setText(i14);
                    this.f40230y1.f52522j.setText(i14);
                    this.f40230y1.f52518f.setText(i14);
                    this.W.T0(this.f40230y1.f52525m, this.f40225v2.getTime_usage_today());
                    this.W.T0(this.f40230y1.f52521i, this.f40225v2.getTime_usage_past7());
                    this.W.T0(this.f40230y1.f52517e, this.f40225v2.getTime_usage_past30());
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(this.f40230y1.W.getText());
                    sb4.append(", ");
                    sb4.append(getString(i10));
                    sb4.append(kl.a.f87086c);
                    sb4.append(this.f40230y1.f52525m.getText());
                    sb4.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    i11 = c.k.common_hours;
                    sb4.append(getString(i11));
                    this.f40230y1.f52523k.setContentDescription(sb4.toString());
                    this.f40230y1.f52519g.setContentDescription(this.f40230y1.H.getText() + ", " + getString(i10) + kl.a.f87086c + this.f40230y1.f52521i.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i11));
                    sb2 = new StringBuilder();
                }
                c4();
            }
            sb2.append(this.f40230y1.f52537y.getText());
            sb2.append(", ");
            sb2.append(getString(i10));
            sb2.append(kl.a.f87086c);
            sb2.append(this.f40230y1.f52517e.getText());
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(getString(i11));
            str = sb2.toString();
            tPConstraintCardView = this.f40230y1.f52515c;
        } else {
            this.W.T0(this.f40230y1.Q, this.f40225v2.getTime_usage_today());
            this.W.R0(this.f40230y1.L, this.f40225v2.getEnergy_usage_today());
            this.W.T0(this.f40230y1.F, this.f40225v2.getTime_usage_past7());
            this.W.R0(this.f40230y1.C, this.f40225v2.getEnergy_usage_past7());
            this.W.T0(this.f40230y1.f52535w, this.f40225v2.getTime_usage_past30());
            this.W.R0(this.f40230y1.f52532t, this.f40225v2.getEnergy_usage_past30());
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.f40230y1.W.getText());
            sb5.append(", ");
            sb5.append(this.f40230y1.P.getText());
            sb5.append(kl.a.f87086c);
            sb5.append(this.f40230y1.Q.getText());
            sb5.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i15 = c.k.common_hours;
            sb5.append(getString(i15));
            sb5.append(this.f40230y1.K.getText());
            sb5.append(kl.a.f87086c);
            sb5.append(this.f40230y1.L.getText());
            sb5.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i16 = c.h.mp_iot_kwh_unit;
            sb5.append(getString(i16));
            this.f40230y1.I.setContentDescription(sb5.toString());
            this.f40230y1.f52538z.setContentDescription(this.f40230y1.H.getText() + ", " + this.f40230y1.E.getText() + kl.a.f87086c + this.f40230y1.F.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i15) + this.f40230y1.B.getText() + kl.a.f87086c + this.f40230y1.C.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i16));
            str = this.f40230y1.f52537y.getText() + ", " + this.f40230y1.f52534v.getText() + kl.a.f87086c + this.f40230y1.f52535w.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i15) + this.f40230y1.f52531s.getText() + kl.a.f87086c + this.f40230y1.f52532t.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i16);
            tPConstraintCardView = this.f40230y1.f52529q;
        }
        tPConstraintCardView.setContentDescription(str);
        c4();
    }

    private void c4() {
        this.f40230y1.f52528p.setSelected(!this.M3);
        this.f40230y1.X.setSelected(!this.M3);
        TextViewCompat.v(this.f40230y1.X, this.M3 ? PorterDuff.Mode.SRC_IN : null);
        this.f40230y1.W.setSelected(!this.M3);
        this.f40230y1.I.setSelected(!this.M3);
        this.f40230y1.P.setSelected(!this.M3);
        this.f40230y1.Q.setSelected(!this.M3);
        this.f40230y1.S.setSelected(!this.M3);
        this.f40230y1.K.setSelected(!this.M3);
        this.f40230y1.L.setSelected(!this.M3);
        this.f40230y1.M.setSelected(!this.M3);
        this.f40230y1.f52523k.setSelected(!this.M3);
        this.f40230y1.f52524l.setSelected(!this.M3);
        this.f40230y1.f52525m.setSelected(!this.M3);
        this.f40230y1.f52526n.setSelected(!this.M3);
        this.f40230y1.H.setSelected(!this.M3);
        this.f40230y1.f52538z.setSelected(!this.M3);
        this.f40230y1.E.setSelected(!this.M3);
        this.f40230y1.F.setSelected(!this.M3);
        this.f40230y1.G.setSelected(!this.M3);
        this.f40230y1.B.setSelected(!this.M3);
        this.f40230y1.C.setSelected(!this.M3);
        this.f40230y1.D.setSelected(!this.M3);
        this.f40230y1.f52519g.setSelected(!this.M3);
        this.f40230y1.f52520h.setSelected(!this.M3);
        this.f40230y1.f52521i.setSelected(!this.M3);
        this.f40230y1.f52522j.setSelected(!this.M3);
        this.f40230y1.f52537y.setSelected(!this.M3);
        this.f40230y1.f52529q.setSelected(!this.M3);
        this.f40230y1.f52534v.setSelected(!this.M3);
        this.f40230y1.f52535w.setSelected(!this.M3);
        this.f40230y1.f52536x.setSelected(!this.M3);
        this.f40230y1.f52531s.setSelected(!this.M3);
        this.f40230y1.f52532t.setSelected(!this.M3);
        this.f40230y1.f52533u.setSelected(!this.M3);
        this.f40230y1.f52515c.setSelected(!this.M3);
        this.f40230y1.f52516d.setSelected(!this.M3);
        this.f40230y1.f52517e.setSelected(!this.M3);
        this.f40230y1.f52518f.setSelected(!this.M3);
    }

    /* access modifiers changed from: private */
    public void d4(float f10, int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        int i11 = (i10 | -16777216) & 16777215;
        gradientDrawable.setColors(new int[]{Integer.MIN_VALUE | i11, i11 | 251658240});
        gradientDrawable.setGradientCenter(0.5f, 0.5f);
        gradientDrawable.setGradientRadius(f10);
        ((g) this.J).getRoot().setBackground(gradientDrawable);
    }

    private void e4(int i10) {
        if (this.M3) {
            float height = ((float) ((g) this.J).getRoot().getHeight()) / 2.0f;
            if (height == 0.0f) {
                ((g) this.J).getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new d(i10));
            } else {
                d4(height, i10);
            }
        }
    }

    private void f4() {
        if (!z2() || !this.M3) {
            h4();
        } else {
            i4();
        }
    }

    private void g4() {
        int diming_degree = this.f40225v2.getDiming_degree();
        if (diming_degree <= 0) {
            diming_degree = 1;
        } else if (diming_degree > 100) {
            diming_degree = 100;
        }
        this.S7 = diming_degree;
        this.V2 = diming_degree;
        this.V1.f52561j.setEnabled(true);
        this.V1.f52561j.setBrightness(diming_degree, true);
        int i10 = 0;
        this.V1.f52560i.setText(getString(c.k.common_percent_format, new Object[]{Integer.valueOf(diming_degree)}));
        l4(diming_degree);
        ConstraintLayout constraintLayout = this.V1.f52555d;
        if (!this.f40231y2) {
            i10 = 8;
        }
        constraintLayout.setVisibility(i10);
    }

    private void h4() {
        G2(true);
        J2();
        ((g) this.J).f52218g.setSelected(true);
        ((g) this.J).f52223l.setSelected(true);
        ((g) this.J).f52216e.setVisibility(8);
        ((g) this.J).getRoot().setBackgroundResource(c.g.mp_iot_ill_smart_bulb_off_bg);
        ((g) this.J).f52221j.getRoot().setSelected(true);
        ((g) this.J).f52221j.f52158c.setSelected(true);
        D2();
    }

    private void i4() {
        G2(false);
        J2();
        ((g) this.J).f52218g.setSelected(false);
        ((g) this.J).f52223l.setSelected(false);
        ((g) this.J).getRoot().setBackground((Drawable) null);
        ((g) this.J).f52216e.setVisibility(0);
        ((g) this.J).f52221j.getRoot().setSelected(false);
        ((g) this.J).f52221j.f52158c.setSelected(false);
        n2();
    }

    private void j4() {
        this.G5 = 0;
        if (!this.M5) {
            this.f40228x1.f52241r.L();
        }
        if (this.f40225v2.isBrightnessControlSupport()) {
            this.f40226w2 = true;
            g4();
            this.G5++;
        }
        if (this.f40225v2.isColorTemperatureControlSupport() && this.f40225v2.isTempRangeValid()) {
            this.f40229x2 = true;
            Z3();
            this.G5++;
        }
        if (this.f40225v2.isChangeColorSupport()) {
            this.f40231y2 = true;
            X3();
            this.G5++;
        }
        if (!this.M5) {
            n4();
        }
    }

    private void k4() {
        if (z2() && this.M3) {
            ((g) this.J).getRoot().setBackgroundResource(c.d.mp_iot_shape_light_strip_common);
        }
    }

    /* access modifiers changed from: private */
    public void l4(int i10) {
        ((g) this.J).f52216e.setAlpha((float) ((((double) (100 - i10)) * 1.0d) / 100.0d));
    }

    private void m4() {
        this.f40228x1.f52241r.setVisibility(8);
        if (this.f40226w2) {
            this.V1.getRoot().setVisibility(0);
        }
        if (this.f40229x2) {
            this.f40219b2.getRoot().setVisibility(0);
        }
        if (this.f40231y2) {
            this.f40222i2.getRoot().setVisibility(0);
        }
    }

    private void n4() {
        int i10 = this.S4 ? this.M4 : this.E4;
        int i11 = this.G5;
        boolean z10 = true;
        if (i11 == 1) {
            if (this.f40226w2) {
                a4(this.f40228x1.f52241r, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_brightness), true);
            }
            if (this.f40229x2) {
                a4(this.f40228x1.f52241r, getString(c.h.mp_iot_onboarding_led_guide_white), true);
            }
            if (this.f40231y2) {
                a4(this.f40228x1.f52241r, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_color), true);
            }
        } else if (i11 == 2) {
            if (!this.f40226w2) {
                a4(this.f40228x1.f52241r, getString(c.h.mp_iot_onboarding_led_guide_white), i10 == 0);
                a4(this.f40228x1.f52241r, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_color), i10 == 1);
            }
            if (!this.f40229x2) {
                a4(this.f40228x1.f52241r, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_brightness), i10 == 0);
                a4(this.f40228x1.f52241r, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_color), i10 == 1);
            }
            if (!this.f40231y2) {
                a4(this.f40228x1.f52241r, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_brightness), i10 == 0);
                TabLayout tabLayout = this.f40228x1.f52241r;
                String string = getString(c.h.mp_iot_onboarding_led_guide_white);
                if (i10 != 1) {
                    z10 = false;
                }
                a4(tabLayout, string, z10);
            }
        } else if (i11 == 3) {
            a4(this.f40228x1.f52241r, getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_brightness), i10 == 0);
            a4(this.f40228x1.f52241r, getString(c.h.mp_iot_onboarding_led_guide_white), i10 == 1);
            TabLayout tabLayout2 = this.f40228x1.f52241r;
            String string2 = getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_color);
            if (i10 != 2) {
                z10 = false;
            }
            a4(tabLayout2, string2, z10);
        }
        this.S4 = false;
    }

    private void o4(int i10) {
        ConstraintLayout constraintLayout;
        this.f40228x1.f52241r.setVisibility(0);
        if (i10 == 0) {
            if (!this.f40226w2) {
                this.f40219b2.getRoot().setVisibility(0);
            }
            if (!this.f40229x2 || !this.f40231y2) {
                constraintLayout = this.V1.getRoot();
            } else {
                return;
            }
        } else if (i10 == 1) {
            if (!this.f40226w2 || !this.f40229x2) {
                this.f40222i2.getRoot().setVisibility(0);
            }
            if (!this.f40231y2) {
                constraintLayout = this.f40219b2.getRoot();
            } else {
                return;
            }
        } else {
            return;
        }
        constraintLayout.setVisibility(0);
    }

    private void p4() {
        this.f40228x1.f52241r.h(new a());
        this.V1.f52561j.setOnBrightnessChangeListener(new b());
        this.f40222i2.f52571c.setOnTouchCancelListener(new m2(this));
        this.f40222i2.f52571c.setOnColorListener(new n2(this));
        this.f40219b2.f52590f.setOnColorTemperatureListener(new c());
        this.f40228x1.f52235l.setOnClickListener(this);
        this.f40228x1.f52231h.setOnClickListener(this);
        this.f40228x1.f52228e.setOnClickListener(this);
        this.f40222i2.f52574f.setOnClickListener(this);
        this.f40222i2.f52572d.setOnClickListener(this);
        this.f40222i2.f52570b.setOnClickListener(this);
        this.f40222i2.f52575g.setOnClickListener(this);
        this.f40222i2.f52573e.setOnClickListener(this);
        this.V1.f52558g.setOnClickListener(this);
        this.V1.f52556e.setOnClickListener(this);
        this.V1.f52554c.setOnClickListener(this);
        this.V1.f52559h.setOnClickListener(this);
        this.V1.f52557f.setOnClickListener(this);
    }

    private void q4() {
        if (this.W.e0()) {
            onPageReadOnly(((g) this.J).getRoot());
            return;
        }
        this.f40223pc = new com.tplink.apps.feature.smart.iot.client.adapter.b(w3(), true);
        LightingEffectBean lightingEffectBean = this.P9;
        if (lightingEffectBean == null) {
            lightingEffectBean = this.f40225v2.getLightingEffect();
        }
        if (this.f40223pc.i(lightingEffectBean)) {
            this.f40223pc.o(lightingEffectBean);
        }
        new TPModalBottomSheet.Builder().G(c.h.mp_iot_iot_effect).u(TPModalBottomSheet.ScreenType.FULL_SCREEN).p(c.k.common_done).c(true).f(c.f.mp_iot_sheet_light_effect).g(new o2(this)).e(false).L(B0(), f40217md);
    }

    private void r4() {
        u3();
        this.f40221dc = z.interval(800, 800, TimeUnit.MILLISECONDS).subscribeOn(io.reactivex.schedulers.b.d()).observeOn(io.reactivex.schedulers.b.d()).subscribe(new j2(this));
    }

    private void s3() {
        if (this.W.e0()) {
            onPageReadOnly(((g) this.J).getRoot());
        } else if (this.f40225v2 != null) {
            Animation loadAnimation = AnimationUtils.loadAnimation(getApplication(), c.a.mp_anim_rotate_loading);
            this.f40228x1.f52238o.setVisibility(0);
            this.f40228x1.f52237n.setVisibility(4);
            if (this.f40228x1.f52238o.getAnimation() == null) {
                this.f40228x1.f52238o.startAnimation(loadAnimation);
            }
            this.f40219b2.getRoot().setEnabled(false);
            this.f40222i2.getRoot().setEnabled(false);
            this.V1.getRoot().setEnabled(false);
            IotLightStripBean iotLightStripBean = this.f40225v2;
            iotLightStripBean.setIs_on(this.f40228x1.f52236m.isSelected());
            this.W.M0(iotLightStripBean);
            this.f40228x1.f52235l.setEnabled(false);
        }
    }

    private void s4() {
        this.W.L().j(this, new k2(this));
        this.W.J().j(this, new l2(this));
    }

    private void t3(int i10) {
        ColorPresetView colorPresetView;
        P3();
        if (i10 == this.W.B(16777215)) {
            this.V1.f52558g.setColorSelect(true);
            colorPresetView = this.f40222i2.f52574f;
        } else if (i10 == this.W.B(f40211gd.intValue())) {
            this.V1.f52556e.setColorSelect(true);
            colorPresetView = this.f40222i2.f52572d;
        } else if (i10 == this.W.B(f40212hd.intValue())) {
            this.V1.f52554c.setColorSelect(true);
            colorPresetView = this.f40222i2.f52570b;
        } else if (i10 == this.W.B(f40213id.intValue())) {
            this.V1.f52559h.setColorSelect(true);
            colorPresetView = this.f40222i2.f52575g;
        } else if (i10 == this.W.B(f40214jd.intValue())) {
            this.V1.f52557f.setColorSelect(true);
            colorPresetView = this.f40222i2.f52573e;
        } else {
            return;
        }
        colorPresetView.setColorSelect(true);
    }

    private void t4() {
        IotLightStripBean iotLightStripBean = this.f40225v2;
        if (iotLightStripBean != null) {
            W1("CategorySmart", "ActionLightStripDetail", new SmartDeviceAnalysisBean(iotLightStripBean, this.W.E()).toString());
        }
    }

    private void u3() {
        io.reactivex.disposables.b bVar = this.f40221dc;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    private void u4() {
        this.M3 = this.f40225v2.is_on();
        int i10 = 0;
        this.f40228x1.getRoot().setVisibility(0);
        LinearLayout linearLayout = this.f40228x1.f52234k;
        if (!this.M3) {
            i10 = 4;
        }
        linearLayout.setVisibility(i10);
        this.f40228x1.f52236m.setSelected(!this.M3);
        this.f40228x1.f52237n.setSelected(!this.M3);
        this.f40228x1.f52240q.setSelected(!this.M3);
        this.f40228x1.f52235l.setEnabled(this.f40225v2.isOnAndOffSupport());
        this.f40228x1.f52232i.setSelected(!this.M3);
        this.f40228x1.f52229f.setSelected(!this.M3);
        this.f40228x1.f52233j.setSelected(!this.M3);
        this.f40228x1.f52230g.setSelected(!this.M3);
        this.f40228x1.f52240q.setText(getString(this.M3 ? c.k.common_on : c.k.common_off));
        ((g) this.J).f52221j.getRoot().setVisibility(8);
        EnumIotLightColorMode colorMode = this.f40225v2.getColorMode();
        this.f40220cc = colorMode;
        this.f40224sa = colorMode;
        b4();
        f4();
        j4();
        r4();
    }

    private void v3() {
        if (s2() instanceof IotLightStripBean) {
            this.f40225v2 = (IotLightStripBean) s2();
        }
    }

    /* access modifiers changed from: private */
    public void v4(int i10) {
        Q3();
        int i11 = this.G5;
        if (i11 == 1) {
            m4();
        } else if (i11 == 2) {
            o4(i10);
        } else if (i11 == 3) {
            W3(i10);
        }
    }

    private List<LightingEffectBean> w3() {
        return EnumIotModuleType.TPRA.equals(this.f40225v2.getModule()) ? s8.a.a() : s8.a.d();
    }

    private void w4() {
        if (this.f40225v2 == null || !z2() || this.f40225v2.getDetail() == null) {
            this.f40228x1.getRoot().setVisibility(8);
            ((g) this.J).f52221j.getRoot().setVisibility(0);
            f4();
        } else {
            u4();
        }
        this.f40228x1.f52238o.setVisibility(8);
        this.f40228x1.f52237n.setVisibility(0);
        this.f40228x1.f52238o.clearAnimation();
    }

    private void x3() {
        F2();
        p4();
        com.tplink.design.util.accessibility.g.g(this.f40228x1.f52235l).g().r(new p2(this));
        com.tplink.design.util.accessibility.g.g(this.f40228x1.f52231h).g().r(new q2(this));
        com.tplink.design.util.accessibility.g.g(this.f40230y1.X).o(new r2());
        com.tplink.design.util.accessibility.g.g(this.f40230y1.I).o(new s2());
        com.tplink.design.util.accessibility.g.g(this.f40230y1.f52538z).o(new t2());
        com.tplink.design.util.accessibility.g.g(this.f40230y1.f52529q).o(new u2());
        com.tplink.design.util.accessibility.g.g(this.f40230y1.f52523k).o(new v2());
        com.tplink.design.util.accessibility.g.g(this.f40230y1.f52519g).o(new w2());
        com.tplink.design.util.accessibility.g.g(this.f40230y1.f52515c).o(new i2());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z3() {
        return this.f40228x1.f52240q.getText().toString();
    }

    /* access modifiers changed from: protected */
    public void F2() {
        v3();
        w4();
    }

    public void onClick(View view) {
        int i10;
        if (this.f40218ad == null) {
            this.f40218ad = new sb.c();
        }
        if (!this.f40218ad.b(sb.d.b("com/tplink/apps/feature/smart/management/client/view/SmartLightStripActivity", "onClick", new Object[]{view}))) {
            int id2 = view.getId();
            if (id2 == c.e.light_color_picker_white || id2 == c.e.light_brightness_color_picker_white) {
                Y3(0);
            } else if (id2 == c.e.light_color_picker_deep_blue || id2 == c.e.light_brightness_color_picker_deep_blue) {
                Y3(1);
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
                } else if (id2 == c.e.light_effect_card) {
                    q4();
                    return;
                } else if (id2 == c.e.light_switch_card) {
                    s3();
                    return;
                } else {
                    return;
                }
                Y3(i10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        u3();
    }

    /* access modifiers changed from: protected */
    public int q2() {
        return c.f.mp_iot_layout_smart_client_detail_light_strip;
    }

    /* access modifiers changed from: protected */
    public void y2() {
        g0 a10 = g0.a(p2());
        this.f40228x1 = a10;
        this.f40230y1 = v0.a(a10.getRoot());
        g0 g0Var = this.f40228x1;
        this.V1 = g0Var.f52225b;
        this.f40219b2 = g0Var.f52227d;
        this.f40222i2 = g0Var.f52226c;
        x3();
        s4();
        t4();
    }
}
