package com.tplink.apps.feature.smart.smartaction.action.view;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.slider.Slider;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.data.iot.client.model.base.LightingEffectBean;
import com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightingEffectFunction;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.widget.ColorPresetView;
import com.tplink.apps.feature.smart.iot.client.widget.ColorTemperatureView;
import com.tplink.apps.feature.smart.iot.client.widget.TPCircleColorView;
import com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.viewmodel.SmartClientViewModel;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPTwoLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p9.q;
import p9.r;
import p9.s;
import p9.u;
import pb.b;
import sb.d;

@AndroidEntryPoint
public class SmartActionLightStripDetailSettingFragment extends e<u> implements View.OnClickListener {

    /* renamed from: ad  reason: collision with root package name */
    private static final String f42269ad = "is_from_activity";

    /* renamed from: cc  reason: collision with root package name */
    private static final String f42270cc = "is_support_brightness";

    /* renamed from: dc  reason: collision with root package name */
    private static final String f42271dc = "is_support_color";

    /* renamed from: ed  reason: collision with root package name */
    private static final String f42272ed = "is_support_light_effect";

    /* renamed from: fd  reason: collision with root package name */
    private static final String f42273fd = "temperature_mode";

    /* renamed from: gd  reason: collision with root package name */
    private static final String f42274gd = "color_mode";

    /* renamed from: hd  reason: collision with root package name */
    private static final String f42275hd = "effect_mode";

    /* renamed from: id  reason: collision with root package name */
    private static final int f42276id = 16777215;

    /* renamed from: jd  reason: collision with root package name */
    private static final Integer f42277jd = 3380479;

    /* renamed from: kd  reason: collision with root package name */
    private static final Integer f42278kd = 1950463;

    /* renamed from: ld  reason: collision with root package name */
    private static final Integer f42279ld = 16770157;

    /* renamed from: md  reason: collision with root package name */
    private static final Integer f42280md = 16741272;

    /* renamed from: pc  reason: collision with root package name */
    private static final String f42281pc = "is_support_white";
    private boolean E3 = false;
    private boolean E4 = false;
    private Integer G5 = 16777215;
    private int G6 = 0;
    private boolean M3 = false;
    private TempSmartBean M4;
    private LightingEffectBean M5 = s8.a.f51888a;
    private s O2;
    /* access modifiers changed from: private */
    public SmartActionViewModel P7;
    private com.tplink.apps.feature.smart.iot.client.adapter.b P9;
    /* access modifiers changed from: private */
    public Integer S4 = Integer.valueOf(R3((LightStripDetail) null));
    private SmartClientViewModel S7;
    private boolean V2;

    /* renamed from: sa  reason: collision with root package name */
    private sb.c f42282sa;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f42283w3 = false;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public r f42284x2;

    /* renamed from: y2  reason: collision with root package name */
    private q f42285y2;

    class a implements TabLayout.d {
        a() {
        }

        public void C(TabLayout.g gVar) {
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(TabLayout.g gVar) {
            SmartActionLightStripDetailSettingFragment.this.u4(gVar.k());
        }
    }

    class b implements Slider.b {
        b() {
        }

        /* renamed from: a0 */
        public void c(@NotNull @NonNull Slider slider) {
            ((u) SmartActionLightStripDetailSettingFragment.this.Y).f51537f.setContentText(SmartActionLightStripDetailSettingFragment.this.M3());
        }

        /* renamed from: w */
        public void b(@NotNull @NonNull Slider slider) {
        }
    }

    class c implements ColorTemperatureView.b {
        c() {
        }

        public void a() {
            if (SmartActionLightStripDetailSettingFragment.this.P7.H()) {
                SmartActionLightStripDetailSettingFragment.this.f42284x2.f51518f.setColorTemp(SmartActionLightStripDetailSettingFragment.this.S4.intValue());
            }
        }

        public void b(int i10, boolean z10) {
            if (!z10 || !SmartActionLightStripDetailSettingFragment.this.P7.H()) {
                Integer unused = SmartActionLightStripDetailSettingFragment.this.S4 = Integer.valueOf(i10);
                SmartActionLightStripDetailSettingFragment smartActionLightStripDetailSettingFragment = SmartActionLightStripDetailSettingFragment.this;
                smartActionLightStripDetailSettingFragment.k4(smartActionLightStripDetailSettingFragment.getString(c.f.mp_iot_common_color_temp_format, Integer.valueOf(i10)));
            }
        }
    }

    private void L3(int i10) {
        ColorPresetView colorPresetView;
        h4();
        if (i10 == 16777215) {
            colorPresetView = this.f42285y2.f51511f;
        } else if (i10 == f42277jd.intValue()) {
            colorPresetView = this.f42285y2.f51509d;
        } else if (i10 == f42278kd.intValue()) {
            colorPresetView = this.f42285y2.f51507b;
        } else if (i10 == f42279ld.intValue()) {
            colorPresetView = this.f42285y2.f51512g;
        } else if (i10 == f42280md.intValue()) {
            colorPresetView = this.f42285y2.f51510e;
        } else {
            return;
        }
        colorPresetView.setColorSelect(true);
    }

    /* access modifiers changed from: private */
    public String M3() {
        return getString(c.f.mp_iot_common_percent_float, Integer.toString((int) ((u) this.Y).f51536e.getValue()));
    }

    private String N3() {
        int i10 = this.G6;
        return (i10 != 0 || !this.M3) ? (i10 != 1 || !this.E3) ? (i10 != 2 || !this.E4) ? this.M3 ? f42273fd : (!this.E3 && this.E4) ? f42275hd : f42274gd : f42275hd : f42274gd : f42273fd;
    }

    private void O3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                this.M4 = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
            }
            if (getArguments().containsKey(f42270cc)) {
                this.f42283w3 = getArguments().getBoolean(f42270cc);
            }
            if (getArguments().containsKey(f42271dc)) {
                this.E3 = getArguments().getBoolean(f42271dc);
            }
            if (getArguments().containsKey(f42281pc)) {
                this.M3 = getArguments().getBoolean(f42281pc);
            }
            if (getArguments().containsKey(f42269ad)) {
                this.V2 = getArguments().getBoolean(f42269ad);
            }
            if (getArguments().containsKey(f42272ed)) {
                this.E4 = getArguments().getBoolean(f42272ed);
            }
        }
    }

    private LightingEffectBean P3(LightStripDetail lightStripDetail) {
        if (lightStripDetail == null) {
            return s8.a.f51888a;
        }
        LightingEffectFunction lightingEffectFunction = lightStripDetail.getLightingEffectFunction();
        return lightingEffectFunction == null ? s8.a.f51888a : lightingEffectFunction.getLightStripEffect() == null ? s8.a.f51888a : lightStripDetail.getLightingEffectFunction().getLightStripEffect();
    }

    private int Q3(LightStripDetail lightStripDetail) {
        if (lightStripDetail == null || lightStripDetail.getColor() == -1) {
            return 16777215;
        }
        return lightStripDetail.getColor();
    }

    private int R3(LightStripDetail lightStripDetail) {
        if (lightStripDetail == null) {
            return -1;
        }
        int color_temperature = lightStripDetail.getColor_temperature();
        int intValue = (lightStripDetail.getColorTemperatureFunction() == null || lightStripDetail.getColorTemperatureFunction().getColor_temp_max() == null) ? -1 : lightStripDetail.getColorTemperatureFunction().getColor_temp_max().intValue();
        int intValue2 = (lightStripDetail.getColorTemperatureFunction() == null || lightStripDetail.getColorTemperatureFunction().getColor_temp_min() == null) ? -1 : lightStripDetail.getColorTemperatureFunction().getColor_temp_min().intValue();
        return (-1 != color_temperature || intValue <= 0 || intValue2 <= 0) ? color_temperature : (intValue + intValue2) / 2;
    }

    private void S3() {
        ((u) this.Y).f51537f.getActionSwitch().setOnUserCheckedChangeListener(new c0(this));
        ((u) this.Y).f51536e.h(new b());
    }

    private void T3() {
        ((u) this.Y).f51541j.getActionSwitch().setOnUserCheckedChangeListener(new e0(this));
        List<TriggerActionClientBean> iot_client_list = this.M4.getActionBean().getIot_client_list();
        int C = this.S7.C(iot_client_list);
        int D = this.S7.D(iot_client_list);
        if (-1 == this.S4.intValue() && C > D && D > 0) {
            Integer valueOf = Integer.valueOf((C + D) / 2);
            this.S4 = valueOf;
            this.f42284x2.f51518f.setColorTemp(valueOf.intValue());
        }
        this.f42284x2.f51518f.setColorTempRange(D, C);
        this.f42284x2.f51518f.setOnColorTemperatureListener(new c());
        this.f42285y2.f51508c.setOnColorListener(new f0(this));
        this.P9 = new com.tplink.apps.feature.smart.iot.client.adapter.b(this.P7.y(this.M4));
        this.O2.f51523b.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        this.O2.f51523b.setAdapter(this.P9);
        this.P9.m(new g0(this));
    }

    private void U3() {
        this.f42285y2.f51511f.setOnClickListener(this);
        this.f42285y2.f51509d.setOnClickListener(this);
        this.f42285y2.f51507b.setOnClickListener(this);
        this.f42285y2.f51512g.setOnClickListener(this);
        this.f42285y2.f51510e.setOnClickListener(this);
    }

    private void V3() {
        Object detail = this.M4.getActionBean().getDetail();
        if (detail instanceof LightStripDetail) {
            LightStripDetail lightStripDetail = (LightStripDetail) detail;
            if (lightStripDetail.getDimingDegreeFunction() != null) {
                ((u) this.Y).f51537f.setActionChecked(true);
                ((u) this.Y).f51536e.setValue((float) lightStripDetail.getDiming_degree());
                r4(true);
            }
            int R3 = R3(lightStripDetail);
            if (R3 <= 0) {
                R3 = this.S4.intValue();
            }
            this.S4 = Integer.valueOf(R3);
            this.G5 = Integer.valueOf(Q3(lightStripDetail));
            this.M5 = P3(lightStripDetail);
            if (lightStripDetail.getColorTemperatureFunction() != null) {
                this.G6 = 0;
                ((u) this.Y).f51541j.setContentText(getString(c.f.mp_iot_common_color_temp_format, this.S4));
                this.f42284x2.f51518f.setColorTemp(this.S4.intValue());
            } else if (lightStripDetail.getColorFunction() != null) {
                this.G6 = 1;
                L3(this.G5.intValue());
                i4(this.G5.intValue());
                this.f42285y2.f51508c.setColor(this.G5.intValue());
            } else if (lightStripDetail.getLightingEffectFunction() != null) {
                this.G6 = 2;
                if (this.P9.i(this.M5)) {
                    this.P9.o(this.M5);
                }
                p4(this.M5);
            }
            if (lightStripDetail.getColorFunction() != null || lightStripDetail.getColorTemperatureFunction() != null || lightStripDetail.getLightingEffectFunction() != null) {
                ((u) this.Y).f51541j.setActionChecked(true);
                u4(this.G6);
                ((u) this.Y).f51546o.D(this.G6).r();
                s4(true);
            }
        }
    }

    private void W3() {
        C2(Integer.valueOf(c.f.mp_iot_smart_action_light_setting_custom_title));
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        w2(new d0(this));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_action_light_detail_setting));
    }

    private void X3() {
        boolean z10 = false;
        l4(((u) this.Y).f51546o, getString(c.f.mp_iot_onboarding_led_guide_white), this.G6 == 0);
        l4(((u) this.Y).f51546o, getString(c.f.mp_iot_m6_automation_add_new_task_action_complete_light_color), this.G6 == 1);
        TabLayout tabLayout = ((u) this.Y).f51546o;
        String string = getString(c.f.mp_iot_iot_effect);
        if (this.G6 == 2) {
            z10 = true;
        }
        l4(tabLayout, string, z10);
        ((u) this.Y).f51546o.h(new a());
    }

    private void Y3() {
        ((u) this.Y).f51537f.getActionSwitch().setEnabled(this.f42283w3);
        ((u) this.Y).f51537f.getTitle().setEnabled(this.f42283w3);
        boolean z10 = false;
        ((u) this.Y).f51541j.getActionSwitch().setEnabled(this.E3 || this.M3 || this.E4);
        TextView title = ((u) this.Y).f51541j.getTitle();
        if (this.E3 || this.M3 || this.E4) {
            z10 = true;
        }
        title.setEnabled(z10);
        ((u) this.Y).f51543l.setText((this.E3 || this.M3 || this.E4) ? c.f.mp_iot_smart_action_light_setting_color_tips : c.f.mp_iot_smart_action_light_not_support_color_or_temp);
        ((u) this.Y).f51536e.setLabelFormatter(new h0());
        X3();
        U3();
        S3();
        T3();
        V3();
    }

    private boolean Z3() {
        if (!this.M3 && this.G6 == 0) {
            return true;
        }
        if (this.E3 || this.G6 != 1) {
            return !this.E4 && this.G6 == 2;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            r4(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            s4(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(int i10, boolean z10) {
        if (z10) {
            this.G5 = Integer.valueOf(i10);
        }
        L3(i10);
        i4(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        LightingEffectBean lightingEffectBean;
        if (this.f42282sa == null) {
            this.f42282sa = new sb.c();
        }
        if (!this.f42282sa.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionLightStripDetailSettingFragment", "lambda$handleColorSetting$5", new Object[]{view})) && (lightingEffectBean = (LightingEffectBean) view.getTag()) != null) {
            this.M5 = lightingEffectBean;
            p4(lightingEffectBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4() {
        this.M4.getActionBean().setDetail(q4());
        this.P7.U(this.M4);
        dismiss();
    }

    public static SmartActionLightStripDetailSettingFragment g4(TempSmartBean tempSmartBean, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        bundle.putBoolean(f42270cc, z10);
        bundle.putBoolean(f42271dc, z11);
        bundle.putBoolean(f42281pc, z12);
        bundle.putBoolean(f42269ad, z13);
        bundle.putBoolean(f42272ed, z14);
        SmartActionLightStripDetailSettingFragment smartActionLightStripDetailSettingFragment = new SmartActionLightStripDetailSettingFragment();
        smartActionLightStripDetailSettingFragment.setArguments(bundle);
        return smartActionLightStripDetailSettingFragment;
    }

    private void h4() {
        this.f42285y2.f51511f.setColorSelect(false);
        this.f42285y2.f51509d.setColorSelect(false);
        this.f42285y2.f51507b.setColorSelect(false);
        this.f42285y2.f51512g.setColorSelect(false);
        this.f42285y2.f51510e.setColorSelect(false);
    }

    private void i4(int i10) {
        if (i10 > 16777215) {
            i10 = 16777215;
        } else if (i10 < 0) {
            i10 = 0;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(com.tplink.libtputility.platform.a.b(getContext(), 10.0f), com.tplink.libtputility.platform.a.b(getContext(), 10.0f));
        gradientDrawable.setUseLevel(false);
        gradientDrawable.setStroke(com.tplink.libtputility.platform.a.b(requireContext(), 1.0f), e.a.a(requireContext(), b.e.tpds_gray_dark_alpha_24).withAlpha(16));
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i10 | -16777216);
        k4(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        ((u) this.Y).f51541j.getContent().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(getContext(), 6.0f));
        ((u) this.Y).f51541j.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds(gradientDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void j4(int i10) {
        int i11;
        TPCircleColorView tPCircleColorView;
        Integer num;
        if (this.P7.H()) {
            l3(((u) this.Y).getRoot());
            return;
        }
        h4();
        if (i10 != 0) {
            if (i10 == 1) {
                num = f42277jd;
            } else if (i10 == 2) {
                num = f42278kd;
            } else if (i10 == 3) {
                num = f42279ld;
            } else if (i10 == 4) {
                num = f42280md;
            } else {
                return;
            }
            this.G5 = num;
            tPCircleColorView = this.f42285y2.f51508c;
            i11 = num.intValue();
        } else {
            i11 = 16777215;
            this.G5 = 16777215;
            tPCircleColorView = this.f42285y2.f51508c;
        }
        tPCircleColorView.setColor(i11);
    }

    /* access modifiers changed from: private */
    public void k4(String str) {
        ((u) this.Y).f51541j.setContentText(str);
        if (f42273fd.equals(N3()) || !((u) this.Y).f51541j.getItemViewHelper().p()) {
            ((u) this.Y).f51541j.getContent().setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    private void l4(TabLayout tabLayout, String str, boolean z10) {
        TabLayout.g I = tabLayout.I();
        I.D(str);
        tabLayout.l(I, z10);
    }

    private void m4(LightStripDetail lightStripDetail) {
        ColorFunction colorFunction = new ColorFunction();
        Integer num = this.G5;
        colorFunction.setColor(Integer.valueOf(num == null ? 16777215 : num.intValue()));
        lightStripDetail.setColorFunction(colorFunction);
    }

    private void n4(LightStripDetail lightStripDetail) {
        int D = this.S7.D(this.M4.getActionBean().getIot_client_list());
        ColorTemperatureFunction colorTemperatureFunction = new ColorTemperatureFunction();
        Integer num = this.S4;
        if (num != null) {
            D = num.intValue();
        }
        colorTemperatureFunction.setColor_temperature(Integer.valueOf(D));
        lightStripDetail.setColorTemperatureFunction(colorTemperatureFunction);
    }

    private void o4(LightStripDetail lightStripDetail) {
        if (this.M5 != null) {
            LightingEffectFunction lightingEffectFunction = new LightingEffectFunction();
            lightingEffectFunction.setLightStripEffect(this.M5);
            lightStripDetail.setLightingEffectFunction(lightingEffectFunction);
        }
    }

    private void p4(LightingEffectBean lightingEffectBean) {
        if (lightingEffectBean != null) {
            ((u) this.Y).f51541j.setContentText(s8.a.b(requireContext(), lightingEffectBean));
            if (f42275hd.equals(N3()) || !((u) this.Y).f51541j.getItemViewHelper().p()) {
                ((u) this.Y).f51541j.getContent().setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0039, code lost:
        if (r1 < 1) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail q4() {
        /*
            r4 = this;
            com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail r0 = new com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail
            r0.<init>()
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r1 = new com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction
            r1.<init>()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.setIs_on(r2)
            r0.setOnOffFunction(r1)
            boolean r1 = r4.f42283w3
            r2 = 0
            if (r1 == 0) goto L_0x004c
            T r1 = r4.Y
            p9.u r1 = (p9.u) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f51537f
            com.tplink.design.list.TPListItemViewHelper r1 = r1.getItemViewHelper()
            boolean r1 = r1.p()
            if (r1 == 0) goto L_0x004c
            T r1 = r4.Y
            p9.u r1 = (p9.u) r1
            com.google.android.material.slider.Slider r1 = r1.f51536e
            float r1 = r1.getValue()
            int r1 = (int) r1
            r3 = 100
            if (r1 <= r3) goto L_0x0038
        L_0x0036:
            r1 = r3
            goto L_0x003c
        L_0x0038:
            r3 = 1
            if (r1 >= r3) goto L_0x003c
            goto L_0x0036
        L_0x003c:
            com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction r3 = new com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction
            r3.<init>()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.setDiming_degree(r1)
            r0.setDimingDegreeFunction(r3)
            goto L_0x004f
        L_0x004c:
            r0.setDimingDegreeFunction(r2)
        L_0x004f:
            T r1 = r4.Y
            p9.u r1 = (p9.u) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f51541j
            com.tplink.design.list.TPListItemViewHelper r1 = r1.getItemViewHelper()
            boolean r1 = r1.p()
            if (r1 == 0) goto L_0x009b
            boolean r1 = r4.E4
            if (r1 == 0) goto L_0x0073
            java.lang.String r1 = "effect_mode"
            java.lang.String r2 = r4.N3()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0073
            r4.o4(r0)
            goto L_0x00a4
        L_0x0073:
            boolean r1 = r4.E3
            if (r1 == 0) goto L_0x0087
            java.lang.String r1 = "color_mode"
            java.lang.String r2 = r4.N3()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0087
            r4.m4(r0)
            goto L_0x00a4
        L_0x0087:
            boolean r1 = r4.M3
            if (r1 == 0) goto L_0x00a4
            java.lang.String r1 = "temperature_mode"
            java.lang.String r2 = r4.N3()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00a4
            r4.n4(r0)
            goto L_0x00a4
        L_0x009b:
            r0.setColorTemperatureFunction(r2)
            r0.setColorFunction(r2)
            r0.setLightingEffectFunction(r2)
        L_0x00a4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightStripDetailSettingFragment.q4():com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail");
    }

    private void r4(boolean z10) {
        ((u) this.Y).f51537f.getItemViewHelper().R(z10);
        int i10 = 8;
        ((u) this.Y).f51535d.setVisibility(z10 ? 0 : 8);
        ((u) this.Y).f51536e.setVisibility(z10 ? 0 : 8);
        ((u) this.Y).f51533b.setVisibility(z10 ? 0 : 8);
        TextView textView = ((u) this.Y).f51538g;
        if (!z10) {
            i10 = 0;
        }
        textView.setVisibility(i10);
        String string = getString(c.f.mp_iot_common_percent_float, Integer.toString((int) ((u) this.Y).f51536e.getValue()));
        TPTwoLineItemView tPTwoLineItemView = ((u) this.Y).f51537f;
        if (!z10) {
            string = "";
        }
        tPTwoLineItemView.setContentText(string);
    }

    private void s4(boolean z10) {
        ((u) this.Y).f51541j.getItemViewHelper().R(z10);
        int i10 = 0;
        ((u) this.Y).f51546o.setVisibility(z10 ? 0 : 8);
        ((u) this.Y).f51545n.setVisibility((!Z3() || !z10) ? 8 : 0);
        this.f42284x2.getRoot().setVisibility((!this.M3 || this.G6 != 0 || !z10) ? 8 : 0);
        this.f42285y2.getRoot().setVisibility((!this.E3 || this.G6 != 1 || !z10) ? 8 : 0);
        this.O2.getRoot().setVisibility((!this.E4 || this.G6 != 2 || !z10) ? 8 : 0);
        TextView textView = ((u) this.Y).f51543l;
        if (z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        t4(z10);
    }

    private void t4(boolean z10) {
        LightingEffectBean lightingEffectBean;
        Integer num;
        Integer num2;
        if (f42273fd.equals(N3()) && (num2 = this.S4) != null && z10) {
            k4(getString(c.f.mp_iot_common_color_temp_format, num2));
        } else if (f42274gd.equals(N3()) && (num = this.G5) != null && z10) {
            i4(num.intValue());
        } else if (!f42275hd.equals(N3()) || (lightingEffectBean = this.M5) == null || !z10) {
            k4(z10 ? getString(c.k.m6_iot_space_detail_display_none) : "");
            ((u) this.Y).f51541j.getContent().setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            p4(lightingEffectBean);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007a, code lost:
        if (r3.E3 != false) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0095, code lost:
        if (r3.M3 != false) goto L_0x0099;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u4(int r4) {
        /*
            r3 = this;
            r3.G6 = r4
            p9.r r0 = r3.f42284x2
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r1 = 8
            r0.setVisibility(r1)
            p9.q r0 = r3.f42285y2
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r1)
            p9.s r0 = r3.O2
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r1)
            r0 = 1
            r3.t4(r0)
            r2 = 0
            if (r4 == 0) goto L_0x007d
            if (r4 == r0) goto L_0x0062
            r0 = 2
            if (r4 == r0) goto L_0x002d
            goto L_0x009c
        L_0x002d:
            p9.s r4 = r3.O2
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.getRoot()
            boolean r0 = r3.E4
            if (r0 == 0) goto L_0x0039
            r0 = r2
            goto L_0x003a
        L_0x0039:
            r0 = r1
        L_0x003a:
            r4.setVisibility(r0)
            T r4 = r3.Y
            p9.u r4 = (p9.u) r4
            android.widget.TextView r4 = r4.f51545n
            boolean r0 = r3.E4
            if (r0 == 0) goto L_0x0048
            goto L_0x0049
        L_0x0048:
            r1 = r2
        L_0x0049:
            r4.setVisibility(r1)
            boolean r4 = r3.E4
            if (r4 == 0) goto L_0x009c
            com.tplink.apps.feature.smart.iot.client.adapter.b r4 = r3.P9
            com.tplink.apps.data.iot.client.model.base.LightingEffectBean r0 = r3.M5
            boolean r4 = r4.i(r0)
            if (r4 == 0) goto L_0x009c
            com.tplink.apps.feature.smart.iot.client.adapter.b r4 = r3.P9
            com.tplink.apps.data.iot.client.model.base.LightingEffectBean r0 = r3.M5
            r4.o(r0)
            goto L_0x009c
        L_0x0062:
            p9.q r4 = r3.f42285y2
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.getRoot()
            boolean r0 = r3.E3
            if (r0 == 0) goto L_0x006e
            r0 = r2
            goto L_0x006f
        L_0x006e:
            r0 = r1
        L_0x006f:
            r4.setVisibility(r0)
            T r4 = r3.Y
            p9.u r4 = (p9.u) r4
            android.widget.TextView r4 = r4.f51545n
            boolean r0 = r3.E3
            if (r0 == 0) goto L_0x0098
            goto L_0x0099
        L_0x007d:
            p9.r r4 = r3.f42284x2
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.getRoot()
            boolean r0 = r3.M3
            if (r0 == 0) goto L_0x0089
            r0 = r2
            goto L_0x008a
        L_0x0089:
            r0 = r1
        L_0x008a:
            r4.setVisibility(r0)
            T r4 = r3.Y
            p9.u r4 = (p9.u) r4
            android.widget.TextView r4 = r4.f51545n
            boolean r0 = r3.M3
            if (r0 == 0) goto L_0x0098
            goto L_0x0099
        L_0x0098:
            r1 = r2
        L_0x0099:
            r4.setVisibility(r1)
        L_0x009c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightStripDetailSettingFragment.u4(int):void");
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: K3 */
    public u G2(@NonNull View view, @Nullable Bundle bundle) {
        u a10 = u.a(view);
        this.f42284x2 = a10.f51542k;
        this.f42285y2 = a10.f51540i;
        this.O2 = a10.f51544m;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        O3();
        W3();
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        this.M4.getActionBean().setDetail(q4());
        this.P7.U(this.M4);
        return super.m();
    }

    public void onClick(View view) {
        int i10;
        if (this.f42282sa == null) {
            this.f42282sa = new sb.c();
        }
        if (!this.f42282sa.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionLightStripDetailSettingFragment", "onClick", new Object[]{view}))) {
            int id2 = view.getId();
            if (id2 == c.C0358c.light_color_picker_white) {
                j4(0);
            } else if (id2 == c.C0358c.light_color_picker_deep_blue) {
                j4(1);
            } else {
                if (id2 == c.C0358c.light_color_picker_blue) {
                    i10 = 2;
                } else if (id2 == c.C0358c.light_color_picker_yellow) {
                    i10 = 3;
                } else if (id2 == c.C0358c.light_color_picker_purple) {
                    i10 = 4;
                } else {
                    return;
                }
                j4(i10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.P7 = (SmartActionViewModel) (this.V2 ? new w0(requireActivity()) : new w0(getParentFragment())).a(SmartActionViewModel.class);
        this.S7 = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        Y3();
    }
}
