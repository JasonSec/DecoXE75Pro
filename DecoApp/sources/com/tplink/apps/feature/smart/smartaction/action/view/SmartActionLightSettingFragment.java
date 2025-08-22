package com.tplink.apps.feature.smart.smartaction.action.view;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.iotdetail.LightDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail;
import com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightingEffectFunction;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import p9.h0;
import pb.b;
import s8.a;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class SmartActionLightSettingFragment extends d {
    private boolean P9 = false;
    private h0 S7;

    /* renamed from: ad  reason: collision with root package name */
    private c f42264ad;

    /* renamed from: cc  reason: collision with root package name */
    private boolean f42265cc = false;

    /* renamed from: dc  reason: collision with root package name */
    private boolean f42266dc;

    /* renamed from: pc  reason: collision with root package name */
    private boolean f42267pc = false;

    /* renamed from: sa  reason: collision with root package name */
    private boolean f42268sa = false;

    private void M4() {
        Class cls;
        FragmentManager fragmentManager;
        TPModalBottomSheet tPModalBottomSheet;
        if (this.f42266dc) {
            tPModalBottomSheet = SmartActionLightStripDetailSettingFragment.g4(this.f42511w3, this.P9, this.f42268sa, this.f42265cc, false, true);
            fragmentManager = getParentFragmentManager();
            cls = SmartActionLightStripDetailSettingFragment.class;
        } else {
            tPModalBottomSheet = SmartActionLightDetailSettingFragment.a4(this.f42511w3, this.P9, this.f42268sa, this.f42265cc, false);
            fragmentManager = getParentFragmentManager();
            cls = SmartActionLightDetailSettingFragment.class;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    private void N4() {
        ColorFunction colorFunction;
        ColorTemperatureFunction colorTemperatureFunction;
        DimingDegreeFunction dimingDegreeFunction;
        OnOffFunction onOffFunction;
        LightingEffectFunction lightingEffectFunction;
        Object detail = this.f42511w3.getActionBean().getDetail();
        boolean z10 = detail instanceof LightStripDetail;
        if (z10) {
            LightStripDetail lightStripDetail = (LightStripDetail) detail;
            onOffFunction = lightStripDetail.getOnOffFunction();
            dimingDegreeFunction = lightStripDetail.getDimingDegreeFunction();
            colorTemperatureFunction = lightStripDetail.getColorTemperatureFunction();
            colorFunction = lightStripDetail.getColorFunction();
            lightingEffectFunction = lightStripDetail.getLightingEffectFunction();
        } else {
            onOffFunction = null;
            if (detail instanceof LightDetail) {
                LightDetail lightDetail = (LightDetail) detail;
                OnOffFunction onOffFunction2 = lightDetail.getOnOffFunction();
                DimingDegreeFunction dimingDegreeFunction2 = lightDetail.getDimingDegreeFunction();
                ColorTemperatureFunction colorTemperatureFunction2 = lightDetail.getColorTemperatureFunction();
                colorFunction = lightDetail.getColorFunction();
                lightingEffectFunction = null;
                onOffFunction = onOffFunction2;
                dimingDegreeFunction = dimingDegreeFunction2;
                colorTemperatureFunction = colorTemperatureFunction2;
            } else {
                lightingEffectFunction = null;
                dimingDegreeFunction = null;
                colorTemperatureFunction = null;
                colorFunction = null;
            }
        }
        if (!(detail instanceof LightDetail) && !z10) {
            Y4();
        } else if (onOffFunction != null) {
            boolean booleanValue = onOffFunction.is_on().booleanValue();
            this.S7.f51452f.setActionChecked(booleanValue);
            this.S7.f51451e.setActionChecked(!booleanValue);
            if (booleanValue) {
                W4(dimingDegreeFunction, colorTemperatureFunction, colorFunction, lightingEffectFunction);
            }
        }
    }

    private boolean O4() {
        for (TriggerActionClientBean category : this.f42511w3.getActionBean().getIot_client_list()) {
            if (EnumIotCategoryType.LIGHT_STRIP.equals(category.getCategory())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P4(View view) {
        if (this.f42264ad == null) {
            this.f42264ad = new c();
        }
        if (!this.f42264ad.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionLightSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(this.S7.getRoot());
            } else {
                Y4();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q4(View view) {
        if (this.f42264ad == null) {
            this.f42264ad = new c();
        }
        if (!this.f42264ad.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionLightSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(this.S7.getRoot());
                return;
            }
            this.S7.f51451e.setActionChecked(true);
            if (this.S7.f51452f.getItemViewHelper().p()) {
                this.S7.f51452f.setActionChecked(false);
            }
            a5(false);
            Z4(false);
            z4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R4(List list) {
        if (list != null && !list.isEmpty()) {
            this.f42511w3.getActionBean().setIot_client_list(list);
            this.f42511w3.getActionBean().setSubcategory(b.f(list));
            b5(list);
            y4();
            b4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S4(TempSmartBean tempSmartBean) {
        LightingEffectFunction lightingEffectFunction;
        ColorFunction colorFunction;
        ColorTemperatureFunction colorTemperatureFunction;
        DimingDegreeFunction dimingDegreeFunction;
        Object detail = tempSmartBean.getActionBean().getDetail();
        this.f42511w3.getActionBean().setDetail(detail);
        if (detail instanceof LightStripDetail) {
            LightStripDetail lightStripDetail = (LightStripDetail) detail;
            dimingDegreeFunction = lightStripDetail.getDimingDegreeFunction();
            colorTemperatureFunction = lightStripDetail.getColorTemperatureFunction();
            colorFunction = lightStripDetail.getColorFunction();
            lightingEffectFunction = lightStripDetail.getLightingEffectFunction();
        } else {
            colorTemperatureFunction = null;
            if (detail instanceof LightDetail) {
                LightDetail lightDetail = (LightDetail) detail;
                dimingDegreeFunction = lightDetail.getDimingDegreeFunction();
                ColorTemperatureFunction colorTemperatureFunction2 = lightDetail.getColorTemperatureFunction();
                colorFunction = lightDetail.getColorFunction();
                lightingEffectFunction = null;
                colorTemperatureFunction = colorTemperatureFunction2;
            } else {
                lightingEffectFunction = null;
                dimingDegreeFunction = null;
                colorFunction = null;
            }
        }
        W4(dimingDegreeFunction, colorTemperatureFunction, colorFunction, lightingEffectFunction);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T4(Boolean bool) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U4(View view) {
        if (this.f42264ad == null) {
            this.f42264ad = new c();
        }
        if (!this.f42264ad.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionLightSettingFragment", "lambda$showCustomSetting$5", new Object[]{view}))) {
            M4();
        }
    }

    public static SmartActionLightSettingFragment V4(String str, String str2, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartActionBaseSettingFragment.E4, str);
        bundle.putString(SmartActionBaseSettingFragment.M4, str2);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartActionLightSettingFragment smartActionLightSettingFragment = new SmartActionLightSettingFragment();
        smartActionLightSettingFragment.setArguments(bundle);
        return smartActionLightSettingFragment;
    }

    private void W4(DimingDegreeFunction dimingDegreeFunction, ColorTemperatureFunction colorTemperatureFunction, ColorFunction colorFunction, LightingEffectFunction lightingEffectFunction) {
        String str;
        if (dimingDegreeFunction != null) {
            str = getString(c.f.mp_iot_common_percent_float, Integer.toString(dimingDegreeFunction.getDiming_degree().intValue()));
        } else {
            str = "";
        }
        if (colorTemperatureFunction != null) {
            String string = getString(c.f.mp_iot_common_color_temp_format, colorTemperatureFunction.getColor_temperature());
            if (dimingDegreeFunction != null) {
                str = String.format("%s, %s", new Object[]{string, str});
            } else {
                str = string;
            }
        } else if (!(lightingEffectFunction == null || lightingEffectFunction.getLightStripEffect() == null)) {
            if (dimingDegreeFunction != null) {
                str = String.format("%s, %s", new Object[]{a.b(requireContext(), lightingEffectFunction.getLightStripEffect()), str});
            } else {
                str = a.b(requireContext(), lightingEffectFunction.getLightStripEffect());
            }
        }
        if (colorFunction != null) {
            if (str.isEmpty()) {
                str = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
            }
            X4(colorFunction.getColor().intValue());
        } else {
            this.S7.f51450d.getContent().setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (str.isEmpty()) {
            str = getString(c.k.m6_iot_space_detail_display_none);
        }
        this.S7.f51450d.setContentText(str);
    }

    private void X4(int i10) {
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
        this.S7.f51450d.getContent().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(getContext(), 6.0f));
        this.S7.f51450d.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds(gradientDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void Y4() {
        this.S7.f51452f.setActionChecked(true);
        if (this.S7.f51451e.getItemViewHelper().p()) {
            this.S7.f51451e.setActionChecked(false);
        }
        a5(this.f42267pc);
        Z4(true);
        z4();
    }

    private void Z4(boolean z10) {
        if (this.f42511w3.getActionBean().getDetail() instanceof LightDetail) {
            LightDetail lightDetail = (LightDetail) this.f42511w3.getActionBean().getDetail();
            OnOffFunction onOffFunction = new OnOffFunction();
            onOffFunction.setIs_on(Boolean.valueOf(z10));
            lightDetail.setOnOffFunction(onOffFunction);
            if (!z10) {
                lightDetail.setColorTemperatureFunction((ColorTemperatureFunction) null);
                lightDetail.setColorFunction((ColorFunction) null);
                lightDetail.setDimingDegreeFunction((DimingDegreeFunction) null);
            }
            this.f42511w3.getActionBean().setDetail(lightDetail);
        }
    }

    private void a5(boolean z10) {
        LightingEffectFunction lightingEffectFunction;
        ColorFunction colorFunction;
        ColorTemperatureFunction colorTemperatureFunction;
        DimingDegreeFunction dimingDegreeFunction;
        int i10 = 0;
        this.S7.f51448b.setVisibility(z10 ? 0 : 8);
        TextView textView = this.S7.f51449c;
        if (!z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        this.S7.f51450d.setOnClickListener(new v(this));
        Object detail = this.f42511w3.getActionBean().getDetail();
        LightingEffectFunction lightingEffectFunction2 = null;
        if (detail instanceof LightStripDetail) {
            LightStripDetail lightStripDetail = (LightStripDetail) detail;
            dimingDegreeFunction = lightStripDetail.getDimingDegreeFunction();
            colorTemperatureFunction = lightStripDetail.getColorTemperatureFunction();
            colorFunction = lightStripDetail.getColorFunction();
            lightingEffectFunction = lightStripDetail.getLightingEffectFunction();
        } else if (detail instanceof LightDetail) {
            LightDetail lightDetail = (LightDetail) detail;
            dimingDegreeFunction = lightDetail.getDimingDegreeFunction();
            colorTemperatureFunction = lightDetail.getColorTemperatureFunction();
            colorFunction = lightDetail.getColorFunction();
            lightingEffectFunction = null;
        } else {
            lightingEffectFunction = null;
            dimingDegreeFunction = null;
            colorTemperatureFunction = null;
            colorFunction = null;
        }
        if (!this.P9) {
            dimingDegreeFunction = null;
        }
        if (!this.f42265cc) {
            colorTemperatureFunction = null;
        }
        if (!this.f42268sa) {
            colorFunction = null;
        }
        if (this.f42266dc) {
            lightingEffectFunction2 = lightingEffectFunction;
        }
        W4(dimingDegreeFunction, colorTemperatureFunction, colorFunction, lightingEffectFunction2);
    }

    private void b4() {
        int d10 = com.tplink.apps.feature.smart.smartaction.utils.b.d(this.f42511w3.getActionBean().getIot_client_list());
        int subcategory = this.f42511w3.getActionBean().getSubcategory();
        boolean z10 = true;
        boolean z11 = (d10 & 2) > 0;
        boolean z12 = (d10 & 4) > 0;
        boolean z13 = (d10 & 8) > 0;
        this.f42267pc = z11 || z12 || z13;
        this.P9 = z11 && (subcategory & 2) > 0;
        this.f42268sa = z12 && (subcategory & 4) > 0;
        this.f42265cc = z13 && (subcategory & 8) > 0 && this.E3.P(this.f42511w3);
        this.f42266dc = O4();
        if ((subcategory & 1) > 0) {
            N4();
            if (!this.f42267pc || !this.S7.f51452f.getItemViewHelper().p()) {
                z10 = false;
            }
            a5(z10);
            this.S7.f51452f.getActionRadio().setClickable(false);
            this.S7.f51452f.setOnClickListener(new w(this));
            this.S7.f51451e.getActionRadio().setClickable(false);
            this.S7.f51451e.setOnClickListener(new x(this));
            return;
        }
        this.S7.getRoot().setVisibility(8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003e, code lost:
        r5 = (com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b5(java.util.List<com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean> r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0070
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L_0x0009
            goto L_0x0070
        L_0x0009:
            java.util.Iterator r5 = r5.iterator()
        L_0x000d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0027
            java.lang.Object r0 = r5.next()
            com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean r0 = (com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean) r0
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TPRA
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r0 = r0.getModule()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x000d
            r5 = 1
            goto L_0x0028
        L_0x0027:
            r5 = 0
        L_0x0028:
            if (r5 != 0) goto L_0x002b
            return
        L_0x002b:
            com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean r5 = r4.f42511w3
            com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean r5 = r5.getActionBean()
            java.lang.Object r5 = r5.getDetail()
            boolean r0 = r4.f42266dc
            if (r0 == 0) goto L_0x0070
            boolean r0 = r5 instanceof com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail
            if (r0 != 0) goto L_0x003e
            goto L_0x0070
        L_0x003e:
            com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail r5 = (com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail) r5
            com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightingEffectFunction r0 = r5.getLightingEffectFunction()
            if (r0 == 0) goto L_0x0070
            com.tplink.apps.data.iot.client.model.base.LightingEffectBean r1 = r0.getLightStripEffect()
            if (r1 != 0) goto L_0x004d
            goto L_0x0070
        L_0x004d:
            java.util.List r1 = s8.a.a()
            java.util.Iterator r1 = r1.iterator()
        L_0x0055:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x006c
            java.lang.Object r2 = r1.next()
            com.tplink.apps.data.iot.client.model.base.LightingEffectBean r2 = (com.tplink.apps.data.iot.client.model.base.LightingEffectBean) r2
            com.tplink.apps.data.iot.client.model.base.LightingEffectBean r3 = r0.getLightStripEffect()
            boolean r2 = r2.isSameName(r3)
            if (r2 == 0) goto L_0x0055
            return
        L_0x006c:
            r0 = 0
            r5.setLightingEffectFunction(r0)
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightSettingFragment.b5(java.util.List):void");
    }

    /* access modifiers changed from: protected */
    public void D4() {
        this.E3.r().j(this, new y(this));
        this.E3.v().j(this, new z(this));
        this.E3.u().j(this, new a0(this));
    }

    /* access modifiers changed from: protected */
    public void M3(View view) {
        this.S7 = h0.a(view);
        b4();
    }

    /* access modifiers changed from: protected */
    public int P3() {
        return c.d.mp_iot_viewstub_smart_action_light_setting;
    }

    /* access modifiers changed from: protected */
    public void Q3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartActionBaseSettingFragment.E4)) {
                this.O2 = getArguments().getString(SmartActionBaseSettingFragment.E4);
            }
            if (getArguments().containsKey(SmartActionBaseSettingFragment.M4)) {
                this.V2 = getArguments().getString(SmartActionBaseSettingFragment.M4);
            }
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                this.f42511w3 = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
            }
        }
    }

    /* access modifiers changed from: protected */
    public TempSmartBean S3() {
        LightDetail lightDetail;
        OnOffFunction onOffFunction = new OnOffFunction();
        onOffFunction.setIs_on(Boolean.valueOf(this.S7.f51452f.getItemViewHelper().p()));
        if ((this.f42511w3.getActionBean().getDetail() instanceof LightStripDetail) || this.f42266dc) {
            lightDetail = new LightStripDetail();
            if (this.f42511w3.getActionBean().getDetail() != null) {
                lightDetail = (LightStripDetail) this.f42511w3.getActionBean().getDetail();
            }
        } else {
            lightDetail = new LightDetail();
            if (this.f42511w3.getActionBean().getDetail() != null) {
                lightDetail = (LightDetail) this.f42511w3.getActionBean().getDetail();
            }
        }
        lightDetail.setOnOffFunction(onOffFunction);
        this.f42511w3.getActionBean().setDetail(lightDetail);
        return this.f42511w3;
    }

    /* access modifiers changed from: protected */
    public boolean e4() {
        return this.S7.f51452f.getItemViewHelper().p();
    }
}
