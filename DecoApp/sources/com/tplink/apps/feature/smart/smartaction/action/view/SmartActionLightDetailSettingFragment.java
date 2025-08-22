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
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.slider.Slider;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.data.iot.client.model.iotdetail.LightDetail;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction;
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
import p9.u;
import pb.b;
import sb.d;

@AndroidEntryPoint
public class SmartActionLightDetailSettingFragment extends c<u> implements View.OnClickListener {
    private static final String P7 = "is_support_brightness";
    private static final String P9 = "is_support_white";
    private static final String S7 = "is_support_color";

    /* renamed from: ad  reason: collision with root package name */
    private static final Integer f42250ad = 3380479;

    /* renamed from: cc  reason: collision with root package name */
    private static final String f42251cc = "temperature_mode";

    /* renamed from: dc  reason: collision with root package name */
    private static final String f42252dc = "color_mode";

    /* renamed from: ed  reason: collision with root package name */
    private static final Integer f42253ed = 1950463;

    /* renamed from: fd  reason: collision with root package name */
    private static final Integer f42254fd = 16770157;

    /* renamed from: gd  reason: collision with root package name */
    private static final Integer f42255gd = 16741272;

    /* renamed from: pc  reason: collision with root package name */
    private static final int f42256pc = 16777215;

    /* renamed from: sa  reason: collision with root package name */
    private static final String f42257sa = "is_from_activity";
    private boolean E3 = false;
    /* access modifiers changed from: private */
    public Integer E4;
    /* access modifiers changed from: private */
    public SmartActionViewModel G5;
    private sb.c G6;
    private TempSmartBean M3;
    private Integer M4;
    private SmartClientViewModel M5;
    private boolean O2;
    private int S4 = 0;
    private boolean V2 = false;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f42258w3 = false;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public r f42259x2;

    /* renamed from: y2  reason: collision with root package name */
    private q f42260y2;

    class a implements TabLayout.d {
        a() {
        }

        public void C(TabLayout.g gVar) {
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(TabLayout.g gVar) {
            SmartActionLightDetailSettingFragment.this.m4(gVar.k());
        }
    }

    class b implements Slider.b {
        b() {
        }

        /* renamed from: a0 */
        public void c(@NotNull @NonNull Slider slider) {
            ((u) SmartActionLightDetailSettingFragment.this.Y).f51537f.setContentText(SmartActionLightDetailSettingFragment.this.L3());
        }

        /* renamed from: w */
        public void b(@NotNull @NonNull Slider slider) {
        }
    }

    class c implements ColorTemperatureView.b {
        c() {
        }

        public void a() {
            if (SmartActionLightDetailSettingFragment.this.G5.H()) {
                SmartActionLightDetailSettingFragment.this.f42259x2.f51518f.setColorTemp(SmartActionLightDetailSettingFragment.this.E4.intValue());
            }
        }

        public void b(int i10, boolean z10) {
            if (!z10 || !SmartActionLightDetailSettingFragment.this.G5.H()) {
                Integer unused = SmartActionLightDetailSettingFragment.this.E4 = Integer.valueOf(i10);
                SmartActionLightDetailSettingFragment smartActionLightDetailSettingFragment = SmartActionLightDetailSettingFragment.this;
                smartActionLightDetailSettingFragment.e4(smartActionLightDetailSettingFragment.getString(c.f.mp_iot_common_color_temp_format, Integer.valueOf(i10)));
            }
        }
    }

    private void K3(int i10) {
        ColorPresetView colorPresetView;
        b4();
        if (i10 == 16777215) {
            colorPresetView = this.f42260y2.f51511f;
        } else if (i10 == f42250ad.intValue()) {
            colorPresetView = this.f42260y2.f51509d;
        } else if (i10 == f42253ed.intValue()) {
            colorPresetView = this.f42260y2.f51507b;
        } else if (i10 == f42254fd.intValue()) {
            colorPresetView = this.f42260y2.f51512g;
        } else if (i10 == f42255gd.intValue()) {
            colorPresetView = this.f42260y2.f51510e;
        } else {
            return;
        }
        colorPresetView.setColorSelect(true);
    }

    /* access modifiers changed from: private */
    public String L3() {
        return getString(c.f.mp_iot_common_percent_float, Integer.toString((int) ((u) this.Y).f51536e.getValue()));
    }

    private String M3() {
        boolean z10 = this.E3;
        return (!z10 || !this.f42258w3) ? z10 ? f42251cc : f42252dc : this.S4 == 0 ? f42251cc : f42252dc;
    }

    private void N3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                this.M3 = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
            }
            if (getArguments().containsKey(P7)) {
                this.V2 = getArguments().getBoolean(P7);
            }
            if (getArguments().containsKey(S7)) {
                this.f42258w3 = getArguments().getBoolean(S7);
            }
            if (getArguments().containsKey(P9)) {
                this.E3 = getArguments().getBoolean(P9);
            }
            if (getArguments().containsKey(f42257sa)) {
                this.O2 = getArguments().getBoolean(f42257sa);
            }
        }
    }

    private void O3() {
        ((u) this.Y).f51537f.getActionSwitch().setOnUserCheckedChangeListener(new t(this));
        ((u) this.Y).f51536e.h(new b());
    }

    private void P3() {
        ((u) this.Y).f51541j.getActionSwitch().setOnUserCheckedChangeListener(new q(this));
        List<TriggerActionClientBean> iot_client_list = this.M3.getActionBean().getIot_client_list();
        int C = this.M5.C(iot_client_list);
        this.f42259x2.f51518f.setColorTempRange(this.M5.D(iot_client_list), C);
        this.f42259x2.f51518f.setOnColorTemperatureListener(new c());
        this.f42260y2.f51508c.setOnColorListener(new r(this));
    }

    private void Q3() {
        this.f42260y2.f51511f.setOnClickListener(this);
        this.f42260y2.f51509d.setOnClickListener(this);
        this.f42260y2.f51507b.setOnClickListener(this);
        this.f42260y2.f51512g.setOnClickListener(this);
        this.f42260y2.f51510e.setOnClickListener(this);
    }

    private void R3() {
        Object detail = this.M3.getActionBean().getDetail();
        if (detail instanceof LightDetail) {
            LightDetail lightDetail = (LightDetail) detail;
            if (lightDetail.getDimingDegreeFunction() != null) {
                ((u) this.Y).f51537f.setActionChecked(true);
                ((u) this.Y).f51536e.setValue((float) lightDetail.getDiming_degree());
                j4(true);
            }
            if (lightDetail.getColorTemperatureFunction() != null) {
                this.S4 = 0;
                Integer valueOf = Integer.valueOf(lightDetail.getColor_temperature());
                this.E4 = valueOf;
                ((u) this.Y).f51541j.setContentText(getString(c.f.mp_iot_common_color_temp_format, valueOf));
                this.f42259x2.f51518f.setColorTemp(this.E4.intValue());
            } else if (lightDetail.getColorFunction() != null) {
                this.S4 = 1;
                Integer valueOf2 = Integer.valueOf(lightDetail.getColor());
                this.M4 = valueOf2;
                K3(valueOf2.intValue());
                c4(this.M4.intValue());
                this.f42260y2.f51508c.setColor(this.M4.intValue());
            }
            if (lightDetail.getColorFunction() != null || lightDetail.getColorTemperatureFunction() != null) {
                ((u) this.Y).f51541j.setActionChecked(true);
                m4(this.S4);
                ((u) this.Y).f51546o.D(this.S4).r();
                k4(true);
            }
        }
    }

    private void S3() {
        C2(Integer.valueOf(c.f.mp_iot_smart_action_light_setting_custom_title));
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        w2(new s(this));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_action_light_detail_setting));
    }

    private void T3() {
        boolean z10 = false;
        f4(((u) this.Y).f51546o, getString(c.f.mp_iot_onboarding_led_guide_white), this.S4 == 0);
        TabLayout tabLayout = ((u) this.Y).f51546o;
        String string = getString(c.f.mp_iot_m6_automation_add_new_task_action_complete_light_color);
        if (this.S4 == 1) {
            z10 = true;
        }
        f4(tabLayout, string, z10);
        ((u) this.Y).f51546o.h(new a());
    }

    private void U3() {
        ((u) this.Y).f51537f.getActionSwitch().setEnabled(this.V2);
        ((u) this.Y).f51537f.getTitle().setEnabled(this.V2);
        boolean z10 = false;
        ((u) this.Y).f51541j.getActionSwitch().setEnabled(this.f42258w3 || this.E3);
        TextView title = ((u) this.Y).f51541j.getTitle();
        if (this.f42258w3 || this.E3) {
            z10 = true;
        }
        title.setEnabled(z10);
        ((u) this.Y).f51543l.setText((this.f42258w3 || this.E3) ? c.f.mp_iot_smart_action_light_setting_color_tips : c.f.mp_iot_smart_action_light_not_support_color_or_temp);
        ((u) this.Y).f51536e.setLabelFormatter(new p());
        T3();
        Q3();
        O3();
        P3();
        R3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            j4(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            k4(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(int i10, boolean z10) {
        if (z10) {
            this.M4 = Integer.valueOf(i10);
        }
        K3(i10);
        c4(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3() {
        this.M3.getActionBean().setDetail(i4());
        this.G5.U(this.M3);
        dismiss();
    }

    public static SmartActionLightDetailSettingFragment a4(TempSmartBean tempSmartBean, boolean z10, boolean z11, boolean z12, boolean z13) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        bundle.putBoolean(P7, z10);
        bundle.putBoolean(S7, z11);
        bundle.putBoolean(P9, z12);
        bundle.putBoolean(f42257sa, z13);
        SmartActionLightDetailSettingFragment smartActionLightDetailSettingFragment = new SmartActionLightDetailSettingFragment();
        smartActionLightDetailSettingFragment.setArguments(bundle);
        return smartActionLightDetailSettingFragment;
    }

    private void b4() {
        this.f42260y2.f51511f.setColorSelect(false);
        this.f42260y2.f51509d.setColorSelect(false);
        this.f42260y2.f51507b.setColorSelect(false);
        this.f42260y2.f51512g.setColorSelect(false);
        this.f42260y2.f51510e.setColorSelect(false);
    }

    private void c4(int i10) {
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
        e4(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        ((u) this.Y).f51541j.getContent().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(getContext(), 6.0f));
        ((u) this.Y).f51541j.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds(gradientDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void d4(int i10) {
        int i11;
        TPCircleColorView tPCircleColorView;
        Integer num;
        if (this.G5.H()) {
            l3(((u) this.Y).getRoot());
            return;
        }
        b4();
        if (i10 != 0) {
            if (i10 == 1) {
                num = f42250ad;
            } else if (i10 == 2) {
                num = f42253ed;
            } else if (i10 == 3) {
                num = f42254fd;
            } else if (i10 == 4) {
                num = f42255gd;
            } else {
                return;
            }
            this.M4 = num;
            tPCircleColorView = this.f42260y2.f51508c;
            i11 = num.intValue();
        } else {
            i11 = 16777215;
            this.M4 = 16777215;
            tPCircleColorView = this.f42260y2.f51508c;
        }
        tPCircleColorView.setColor(i11);
    }

    /* access modifiers changed from: private */
    public void e4(String str) {
        ((u) this.Y).f51541j.setContentText(str);
        if (f42251cc.equals(M3()) || !((u) this.Y).f51541j.getItemViewHelper().p()) {
            ((u) this.Y).f51541j.getContent().setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    private void f4(TabLayout tabLayout, String str, boolean z10) {
        TabLayout.g I = tabLayout.I();
        I.D(str);
        tabLayout.l(I, z10);
    }

    private void g4(LightDetail lightDetail) {
        ColorFunction colorFunction = new ColorFunction();
        Integer num = this.M4;
        colorFunction.setColor(Integer.valueOf(num == null ? 16777215 : num.intValue()));
        lightDetail.setColorFunction(colorFunction);
    }

    private void h4(LightDetail lightDetail) {
        int D = this.M5.D(this.M3.getActionBean().getIot_client_list());
        ColorTemperatureFunction colorTemperatureFunction = new ColorTemperatureFunction();
        Integer num = this.E4;
        if (num != null) {
            D = num.intValue();
        }
        colorTemperatureFunction.setColor_temperature(Integer.valueOf(D));
        lightDetail.setColorTemperatureFunction(colorTemperatureFunction);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0071, code lost:
        if (f42251cc.equals(M3()) != false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007c, code lost:
        if (r4.E3 != false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007e, code lost:
        h4(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0039, code lost:
        if (r1 < 1) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.apps.data.iot.client.model.iotdetail.LightDetail i4() {
        /*
            r4 = this;
            com.tplink.apps.data.iot.client.model.iotdetail.LightDetail r0 = new com.tplink.apps.data.iot.client.model.iotdetail.LightDetail
            r0.<init>()
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r1 = new com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction
            r1.<init>()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.setIs_on(r2)
            r0.setOnOffFunction(r1)
            boolean r1 = r4.V2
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
            if (r1 == 0) goto L_0x0082
            boolean r1 = r4.f42258w3
            if (r1 == 0) goto L_0x0074
            boolean r2 = r4.E3
            if (r2 == 0) goto L_0x0074
            java.lang.String r1 = "temperature_mode"
            java.lang.String r2 = r4.M3()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0076
            goto L_0x007e
        L_0x0074:
            if (r1 == 0) goto L_0x007a
        L_0x0076:
            r4.g4(r0)
            goto L_0x0088
        L_0x007a:
            boolean r1 = r4.E3
            if (r1 == 0) goto L_0x0088
        L_0x007e:
            r4.h4(r0)
            goto L_0x0088
        L_0x0082:
            r0.setColorTemperatureFunction(r2)
            r0.setColorFunction(r2)
        L_0x0088:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightDetailSettingFragment.i4():com.tplink.apps.data.iot.client.model.iotdetail.LightDetail");
    }

    private void j4(boolean z10) {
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

    private void k4(boolean z10) {
        ((u) this.Y).f51541j.getItemViewHelper().R(z10);
        int i10 = 0;
        ((u) this.Y).f51546o.setVisibility(z10 ? 0 : 8);
        this.f42259x2.getRoot().setVisibility((!this.E3 || this.S4 != 0 || !z10) ? 8 : 0);
        this.f42260y2.getRoot().setVisibility((!this.f42258w3 || this.S4 != 1 || !z10) ? 8 : 0);
        TextView textView = ((u) this.Y).f51543l;
        if (z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        l4(z10);
    }

    private void l4(boolean z10) {
        Integer num;
        Integer num2;
        if (f42251cc.equals(M3()) && (num2 = this.E4) != null && z10) {
            e4(getString(c.f.mp_iot_common_color_temp_format, num2));
        } else if (!f42252dc.equals(M3()) || (num = this.M4) == null || !z10) {
            e4(z10 ? getString(c.k.m6_iot_space_detail_display_none) : "");
            ((u) this.Y).f51541j.getContent().setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            c4(num.intValue());
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0053, code lost:
        if (r3.E3 != false) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0038, code lost:
        if (r3.f42258w3 != false) goto L_0x0057;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m4(int r4) {
        /*
            r3 = this;
            r3.S4 = r4
            p9.r r0 = r3.f42259x2
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r1 = 8
            r0.setVisibility(r1)
            p9.q r0 = r3.f42260y2
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r1)
            r0 = 1
            r3.l4(r0)
            r2 = 0
            if (r4 == 0) goto L_0x003b
            if (r4 == r0) goto L_0x0020
            goto L_0x005a
        L_0x0020:
            p9.q r4 = r3.f42260y2
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.getRoot()
            boolean r0 = r3.f42258w3
            if (r0 == 0) goto L_0x002c
            r0 = r2
            goto L_0x002d
        L_0x002c:
            r0 = r1
        L_0x002d:
            r4.setVisibility(r0)
            T r4 = r3.Y
            p9.u r4 = (p9.u) r4
            android.widget.TextView r4 = r4.f51545n
            boolean r0 = r3.f42258w3
            if (r0 == 0) goto L_0x0056
            goto L_0x0057
        L_0x003b:
            p9.r r4 = r3.f42259x2
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.getRoot()
            boolean r0 = r3.E3
            if (r0 == 0) goto L_0x0047
            r0 = r2
            goto L_0x0048
        L_0x0047:
            r0 = r1
        L_0x0048:
            r4.setVisibility(r0)
            T r4 = r3.Y
            p9.u r4 = (p9.u) r4
            android.widget.TextView r4 = r4.f51545n
            boolean r0 = r3.E3
            if (r0 == 0) goto L_0x0056
            goto L_0x0057
        L_0x0056:
            r1 = r2
        L_0x0057:
            r4.setVisibility(r1)
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightDetailSettingFragment.m4(int):void");
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: J3 */
    public u G2(@NonNull View view, @Nullable Bundle bundle) {
        u a10 = u.a(view);
        this.f42259x2 = a10.f51542k;
        this.f42260y2 = a10.f51540i;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        N3();
        S3();
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        this.M3.getActionBean().setDetail(i4());
        this.G5.U(this.M3);
        return super.m();
    }

    public void onClick(View view) {
        int i10;
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionLightDetailSettingFragment", "onClick", new Object[]{view}))) {
            int id2 = view.getId();
            if (id2 == c.C0358c.light_color_picker_white) {
                d4(0);
            } else if (id2 == c.C0358c.light_color_picker_deep_blue) {
                d4(1);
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
                d4(i10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.G5 = (SmartActionViewModel) (this.O2 ? new w0(requireActivity()) : new w0(getParentFragment())).a(SmartActionViewModel.class);
        this.M5 = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        U3();
    }
}
