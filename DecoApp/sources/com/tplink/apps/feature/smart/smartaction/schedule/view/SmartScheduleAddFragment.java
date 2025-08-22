package com.tplink.apps.feature.smart.smartaction.schedule.view;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.tplink.apps.architecture.f;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.data.iot.client.model.base.IotSwitchBean;
import com.tplink.apps.data.iot.client.model.iotdetail.LightDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail;
import com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightingEffectFunction;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightDetailSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightStripDetailSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt;
import com.tplink.apps.feature.smart.smartaction.schedule.viewmodel.SmartClientScheduleViewModel;
import com.tplink.apps.feature.smart.smartaction.utils.d;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import p9.a0;
import pb.b;
import sb.c;

@AndroidEntryPoint
public class SmartScheduleAddFragment extends a<a0> {

    /* renamed from: ad  reason: collision with root package name */
    private static final String f42594ad = "%1s, %2s";

    /* renamed from: ed  reason: collision with root package name */
    private static final int f42595ed = 3;

    /* renamed from: pc  reason: collision with root package name */
    private static final int f42596pc = 2700;
    private boolean E3;
    private boolean E4;
    private boolean G5;
    private int G6;
    private boolean M3;
    private boolean M4;
    private int M5;
    private boolean O2;
    private int P7;
    private ShortcutActionBean P9;
    private boolean S4;
    private TPTopBar S7;
    private SmartActionViewModel V2;

    /* renamed from: cc  reason: collision with root package name */
    private boolean f42597cc = false;

    /* renamed from: dc  reason: collision with root package name */
    private c f42598dc;

    /* renamed from: sa  reason: collision with root package name */
    private boolean f42599sa;

    /* renamed from: w3  reason: collision with root package name */
    private SmartClientScheduleViewModel f42600w3;

    /* renamed from: x2  reason: collision with root package name */
    private IotClientBean f42601x2;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f42602y2;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42603a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42603a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42603a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42603a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.schedule.view.SmartScheduleAddFragment.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A4(List list) {
        if (this.f42599sa) {
            this.S7.setEndOptionLoadingIndicatorVisible(false);
            Q4(true);
            this.f42599sa = false;
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B4(TempSmartBean tempSmartBean) {
        ShortcutActionBean actionBean = tempSmartBean.getActionBean();
        this.P9 = actionBean;
        T4(actionBean);
    }

    public static SmartScheduleAddFragment C4(IotClientBean iotClientBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", iotClientBean);
        SmartScheduleAddFragment smartScheduleAddFragment = new SmartScheduleAddFragment();
        smartScheduleAddFragment.setArguments(bundle);
        return smartScheduleAddFragment;
    }

    private void E4(int i10) {
        TextView textView;
        int i11;
        int i12 = this.M5;
        int i13 = 1 << i10;
        this.M5 = (i12 & i13) > 0 ? i13 ^ i12 : i13 | i12;
        String E = this.f42600w3.E(requireContext(), this.M5);
        ((a0) this.Y).f51345k.setText(E);
        if (E.isEmpty()) {
            textView = ((a0) this.Y).f51345k;
            i11 = 8;
        } else {
            textView = ((a0) this.Y).f51345k;
            i11 = 0;
        }
        textView.setVisibility(i11);
        h2(Boolean.valueOf(f4()));
    }

    private void F4(DimingDegreeFunction dimingDegreeFunction, ColorFunction colorFunction) {
        I4(dimingDegreeFunction);
        J4(colorFunction.getColor().intValue());
    }

    private void G4(DimingDegreeFunction dimingDegreeFunction, LightingEffectFunction lightingEffectFunction) {
        int intValue = dimingDegreeFunction.getDiming_degree().intValue();
        if (intValue <= 0) {
            intValue = 1;
        } else if (intValue > 100) {
            intValue = 100;
        }
        ((a0) this.Y).f51339e.setContentText(String.format(f42594ad, new Object[]{s8.a.b(requireContext(), lightingEffectFunction.getLightStripEffect()), getString(c.f.mp_iot_common_percent_format, Integer.valueOf(intValue))}));
        ((a0) this.Y).f51339e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void H4(DimingDegreeFunction dimingDegreeFunction, ColorTemperatureFunction colorTemperatureFunction) {
        int intValue = dimingDegreeFunction.getDiming_degree().intValue();
        if (intValue <= 0) {
            intValue = 1;
        } else if (intValue > 100) {
            intValue = 100;
        }
        int intValue2 = (colorTemperatureFunction.getColor_temp_min() == null || colorTemperatureFunction.getColor_temp_min().intValue() <= 0) ? 2700 : colorTemperatureFunction.getColor_temp_min().intValue();
        if (colorTemperatureFunction.getColor_temperature() != null && colorTemperatureFunction.getColor_temperature().intValue() > 0) {
            intValue2 = colorTemperatureFunction.getColor_temperature().intValue();
        }
        ((a0) this.Y).f51339e.setContentText(String.format(f42594ad, new Object[]{getString(c.f.mp_iot_common_color_temp_format, Integer.valueOf(intValue2)), getString(c.f.mp_iot_common_percent_format, Integer.valueOf(intValue))}));
        ((a0) this.Y).f51339e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void I4(DimingDegreeFunction dimingDegreeFunction) {
        int intValue = dimingDegreeFunction.getDiming_degree().intValue();
        if (intValue <= 0) {
            intValue = 1;
        } else if (intValue > 100) {
            intValue = 100;
        }
        ((a0) this.Y).f51339e.setContentText(getString(c.f.mp_iot_common_percent_format, Integer.valueOf(intValue)));
        ((a0) this.Y).f51339e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void J4(int i10) {
        if (i10 > 16777215) {
            i10 = 16777215;
        } else if (i10 < 0) {
            i10 = 0;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(com.tplink.libtputility.platform.a.b(requireContext(), 10.0f), com.tplink.libtputility.platform.a.b(requireContext(), 10.0f));
        gradientDrawable.setUseLevel(false);
        gradientDrawable.setStroke(com.tplink.libtputility.platform.a.b(requireContext(), 1.0f), e.a.a(requireContext(), b.e.tpds_gray_dark_alpha_24).withAlpha(16));
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i10 | -16777216);
        ((a0) this.Y).f51339e.getContent().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(requireContext(), 6.0f));
        ((a0) this.Y).f51339e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds(gradientDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void K4(LightingEffectFunction lightingEffectFunction) {
        if (lightingEffectFunction != null && lightingEffectFunction.getLightStripEffect() != null) {
            ((a0) this.Y).f51339e.setContentText(s8.a.b(requireContext(), lightingEffectFunction.getLightStripEffect()));
            ((a0) this.Y).f51339e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    private void L4(ColorTemperatureFunction colorTemperatureFunction) {
        int intValue = (colorTemperatureFunction.getColor_temp_min() == null || colorTemperatureFunction.getColor_temp_min().intValue() <= 0) ? 2700 : colorTemperatureFunction.getColor_temp_min().intValue();
        if (colorTemperatureFunction.getColor_temperature() != null && colorTemperatureFunction.getColor_temperature().intValue() > 0) {
            intValue = colorTemperatureFunction.getColor_temperature().intValue();
        }
        ((a0) this.Y).f51339e.setContentText(getString(c.f.mp_iot_common_color_temp_format, Integer.valueOf(intValue)));
        ((a0) this.Y).f51339e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void M4(int i10) {
        int i11 = i10 * 60;
        this.G6 = i11;
        this.P7 = i11;
        ((a0) this.Y).f51343i.setOnClickListener(new t(this));
    }

    private void N4(DimingDegreeFunction dimingDegreeFunction, ColorFunction colorFunction, ColorTemperatureFunction colorTemperatureFunction, LightingEffectFunction lightingEffectFunction) {
        if (dimingDegreeFunction != null) {
            if (colorFunction != null) {
                F4(dimingDegreeFunction, colorFunction);
            } else if (colorTemperatureFunction != null) {
                H4(dimingDegreeFunction, colorTemperatureFunction);
            } else if (lightingEffectFunction != null) {
                G4(dimingDegreeFunction, lightingEffectFunction);
            } else {
                I4(dimingDegreeFunction);
            }
        } else if (colorFunction != null) {
            J4(colorFunction.getColor().intValue());
        } else if (lightingEffectFunction != null) {
            K4(lightingEffectFunction);
        } else {
            L4(colorTemperatureFunction);
        }
    }

    private void O4(ShortcutActionBean shortcutActionBean) {
        LightDetail lightDetail = new LightDetail();
        OnOffFunction onOffFunction = new OnOffFunction();
        onOffFunction.setIs_on(Boolean.valueOf(((a0) this.Y).f51338d.I()));
        lightDetail.setOnOffFunction(onOffFunction);
        ShortcutActionBean shortcutActionBean2 = this.P9;
        if (!(shortcutActionBean2 == null || shortcutActionBean2.getDetail() == null)) {
            LightDetail lightDetail2 = (LightDetail) this.P9.getDetail();
            DimingDegreeFunction dimingDegreeFunction = lightDetail2.getDimingDegreeFunction();
            ColorFunction colorFunction = lightDetail2.getColorFunction();
            ColorTemperatureFunction colorTemperatureFunction = lightDetail2.getColorTemperatureFunction();
            if (dimingDegreeFunction != null) {
                lightDetail.setDimingDegreeFunction(dimingDegreeFunction);
            }
            if (colorFunction != null) {
                lightDetail.setColorFunction(colorFunction);
            }
            if (colorTemperatureFunction != null) {
                lightDetail.setColorTemperatureFunction(colorTemperatureFunction);
            }
        }
        shortcutActionBean.setDetail(lightDetail);
    }

    private void P4(ShortcutActionBean shortcutActionBean) {
        LightStripDetail lightStripDetail = new LightStripDetail();
        OnOffFunction onOffFunction = new OnOffFunction();
        onOffFunction.setIs_on(Boolean.valueOf(((a0) this.Y).f51338d.I()));
        lightStripDetail.setOnOffFunction(onOffFunction);
        ShortcutActionBean shortcutActionBean2 = this.P9;
        if (!(shortcutActionBean2 == null || shortcutActionBean2.getDetail() == null)) {
            LightStripDetail lightStripDetail2 = (LightStripDetail) this.P9.getDetail();
            DimingDegreeFunction dimingDegreeFunction = lightStripDetail2.getDimingDegreeFunction();
            ColorFunction colorFunction = lightStripDetail2.getColorFunction();
            ColorTemperatureFunction colorTemperatureFunction = lightStripDetail2.getColorTemperatureFunction();
            LightingEffectFunction lightingEffectFunction = lightStripDetail2.getLightingEffectFunction();
            if (dimingDegreeFunction != null) {
                lightStripDetail.setDimingDegreeFunction(dimingDegreeFunction);
            }
            if (colorFunction != null) {
                lightStripDetail.setColorFunction(colorFunction);
            }
            if (colorTemperatureFunction != null) {
                lightStripDetail.setColorTemperatureFunction(colorTemperatureFunction);
            }
            if (lightingEffectFunction != null) {
                lightStripDetail.setLightingEffectFunction(lightingEffectFunction);
            }
        }
        shortcutActionBean.setDetail(lightStripDetail);
    }

    private void Q4(boolean z10) {
        h2(Boolean.valueOf(z10));
        ((a0) this.Y).f51343i.setEnabled(z10);
        ((a0) this.Y).f51338d.setEnabled(z10);
        ((a0) this.Y).f51337c.setEnabled(z10);
        ((a0) this.Y).f51339e.setEnabled(z10);
        ((a0) this.Y).f51346l.f51528e.setEnabled(z10);
        ((a0) this.Y).f51346l.f51526c.setEnabled(z10);
        ((a0) this.Y).f51346l.f51530g.setEnabled(z10);
        ((a0) this.Y).f51346l.f51531h.setEnabled(z10);
        ((a0) this.Y).f51346l.f51529f.setEnabled(z10);
        ((a0) this.Y).f51346l.f51525b.setEnabled(z10);
        ((a0) this.Y).f51346l.f51527d.setEnabled(z10);
    }

    private void R3() {
        if (this.f42601x2 != null) {
            AutomationTaskBean automationTaskBean = new AutomationTaskBean();
            automationTaskBean.setTask_name(String.valueOf(System.currentTimeMillis()));
            automationTaskBean.setFrom_time(this.G6);
            automationTaskBean.setRepeat_time(this.M5);
            automationTaskBean.setIs_enable(true);
            automationTaskBean.setTask_mode(com.tplink.apps.feature.smart.smartaction.utils.b.g(3));
            ShortcutActionBean shortcutActionBean = new ShortcutActionBean();
            if (!TextUtils.isEmpty(this.f42601x2.getName())) {
                shortcutActionBean.setAction_name(this.f42601x2.getName());
            }
            shortcutActionBean.setCategory(this.f42601x2.getCategory());
            shortcutActionBean.setSubcategory(this.f42601x2.getSubcategory().intValue());
            shortcutActionBean.setIot_client_list(d.d(Collections.singletonList(this.f42601x2), TriggerActionTypeEnum.ACTION));
            if (this.E3) {
                int i10 = a.f42603a[this.f42601x2.getCategory().ordinal()];
                if (i10 == 1) {
                    SwitchDetail switchDetail = new SwitchDetail();
                    OnOffFunction onOffFunction = new OnOffFunction();
                    onOffFunction.setIs_on(Boolean.valueOf(((a0) this.Y).f51338d.I()));
                    switchDetail.setOnOffFunctionDetail(onOffFunction);
                    shortcutActionBean.setDetail(switchDetail);
                } else if (i10 == 2) {
                    P4(shortcutActionBean);
                } else if (i10 == 3) {
                    O4(shortcutActionBean);
                }
            }
            automationTaskBean.setAction_list(Collections.singletonList(shortcutActionBean));
            automationTaskBean.setSubType("schedule");
            this.f42600w3.y(automationTaskBean);
        }
    }

    private void R4(int i10) {
        if (!this.O2) {
            this.O2 = true;
            MaterialTimePicker j10 = new MaterialTimePicker.d().l(0).s(this.f42602y2 ? 1 : 0).k(i10 / 60).m(i10 % 60).j();
            j10.w0(new m(this, j10));
            j10.addOnDismissListener(new n(this));
            j10.show(getChildFragmentManager(), "EffectTimePickerDialog");
        }
    }

    private void S4() {
        new x2.b(requireContext()).J(c.f.mp_iot_smart_schedule_add_time_overlap_title).m(c.f.mp_iot_smart_schedule_add_time_overlap_content).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void T3() {
        if (this.f42600w3.A(this.G6, this.M5)) {
            S4();
        } else {
            R3();
        }
    }

    private void T4(ShortcutActionBean shortcutActionBean) {
        Object detail;
        if (!this.M3 || (!this.S4 && !this.E4 && !this.M4)) {
            ((a0) this.Y).f51340f.setVisibility(8);
            ((a0) this.Y).f51341g.setVisibility(8);
        } else if (shortcutActionBean.getCategory() != null && (detail = shortcutActionBean.getDetail()) != null) {
            if (detail instanceof LightStripDetail) {
                LightStripDetail lightStripDetail = (LightStripDetail) detail;
                DimingDegreeFunction dimingDegreeFunction = lightStripDetail.getDimingDegreeFunction();
                ColorFunction colorFunction = lightStripDetail.getColorFunction();
                ColorTemperatureFunction colorTemperatureFunction = lightStripDetail.getColorTemperatureFunction();
                LightingEffectFunction lightingEffectFunction = lightStripDetail.getLightingEffectFunction();
                if (!(colorFunction == null && colorTemperatureFunction == null && dimingDegreeFunction == null && lightingEffectFunction == null)) {
                    ((a0) this.Y).f51339e.setContentText((String) null);
                    ((a0) this.Y).f51339e.getContent().setVisibility(0);
                    N4(dimingDegreeFunction, colorFunction, colorTemperatureFunction, lightingEffectFunction);
                    this.f42597cc = true;
                    return;
                }
            } else if (detail instanceof LightDetail) {
                LightDetail lightDetail = (LightDetail) detail;
                DimingDegreeFunction dimingDegreeFunction2 = lightDetail.getDimingDegreeFunction();
                ColorFunction colorFunction2 = lightDetail.getColorFunction();
                ColorTemperatureFunction colorTemperatureFunction2 = lightDetail.getColorTemperatureFunction();
                if (!(colorFunction2 == null && colorTemperatureFunction2 == null && dimingDegreeFunction2 == null)) {
                    ((a0) this.Y).f51339e.setContentText((String) null);
                    ((a0) this.Y).f51339e.getContent().setVisibility(0);
                    N4(dimingDegreeFunction2, colorFunction2, colorTemperatureFunction2, (LightingEffectFunction) null);
                    this.f42597cc = true;
                    return;
                }
            } else {
                return;
            }
            ((a0) this.Y).f51339e.setContentText(c.f.mp_iot_wireless_encryption_none);
            ((a0) this.Y).f51339e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f42597cc = false;
        }
    }

    private int U3() {
        Calendar K = b7.b.K();
        return (K.get(11) * 60) + K.get(12);
    }

    private void V3() {
        if (getArguments() != null) {
            if (getArguments().containsKey("iot_device")) {
                this.f42601x2 = (IotClientBean) getArguments().getSerializable("iot_device");
            }
            this.f42602y2 = PlatformUtils.h(requireContext());
        }
    }

    private void W3() {
        Class cls;
        FragmentManager fragmentManager;
        TPModalBottomSheet tPModalBottomSheet;
        TempSmartBean tempSmartBean = new TempSmartBean();
        ShortcutActionBean shortcutActionBean = this.P9;
        if (shortcutActionBean == null) {
            shortcutActionBean = new ShortcutActionBean();
            shortcutActionBean.setCategory(this.f42601x2.getCategory());
            shortcutActionBean.setIot_client_list(d.d(Collections.singletonList(this.f42601x2), TriggerActionTypeEnum.ACTION));
        }
        tempSmartBean.setActionBean(shortcutActionBean);
        if (EnumIotCategoryType.LIGHT_STRIP.equals(this.f42601x2.getCategory())) {
            tPModalBottomSheet = SmartActionLightStripDetailSettingFragment.g4(tempSmartBean, this.S4, this.E4, this.M4, false, this.G5);
            fragmentManager = getChildFragmentManager();
            cls = SmartActionLightStripDetailSettingFragment.class;
        } else {
            tPModalBottomSheet = SmartActionLightDetailSettingFragment.a4(tempSmartBean, this.S4, this.E4, this.M4, false);
            fragmentManager = getChildFragmentManager();
            cls = SmartActionLightDetailSettingFragment.class;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    private void X3() {
        ((a0) this.Y).f51338d.setActionChecked(false);
        ((a0) this.Y).f51337c.setActionChecked(true);
        ((a0) this.Y).f51340f.setVisibility(8);
        ((a0) this.Y).f51341g.setVisibility(8);
        h2(Boolean.valueOf(f4()));
    }

    private void Y3() {
        TPConstraintCardView tPConstraintCardView;
        ((a0) this.Y).f51338d.setActionChecked(true);
        int i10 = 0;
        ((a0) this.Y).f51337c.setActionChecked(false);
        if (!this.M3 || (!this.S4 && !this.E4 && !this.M4)) {
            tPConstraintCardView = ((a0) this.Y).f51340f;
            i10 = 8;
        } else {
            tPConstraintCardView = ((a0) this.Y).f51340f;
        }
        tPConstraintCardView.setVisibility(i10);
        ((a0) this.Y).f51341g.setVisibility(i10);
        h2(Boolean.valueOf(f4()));
    }

    private void Z3() {
        IotClientBean iotClientBean = this.f42601x2;
        if (iotClientBean != null) {
            int i10 = a.f42603a[iotClientBean.getCategory().ordinal()];
            if (i10 == 1) {
                IotClientBean iotClientBean2 = this.f42601x2;
                if (iotClientBean2 instanceof IotSwitchBean) {
                    this.E3 = ((IotSwitchBean) iotClientBean2).isOnAndOffSupport();
                }
            } else if (i10 == 2 || i10 == 3) {
                this.M3 = true;
                IotClientBean iotClientBean3 = this.f42601x2;
                if (iotClientBean3 instanceof com.tplink.apps.data.iot.client.model.base.a) {
                    this.E3 = ((com.tplink.apps.data.iot.client.model.base.a) iotClientBean3).isOnAndOffSupport();
                    this.S4 = ((com.tplink.apps.data.iot.client.model.base.a) this.f42601x2).isBrightnessControlSupport();
                    this.E4 = ((com.tplink.apps.data.iot.client.model.base.a) this.f42601x2).isChangeColorSupport();
                    this.M4 = ((com.tplink.apps.data.iot.client.model.base.a) this.f42601x2).isColorTemperatureControlSupport();
                }
                IotClientBean iotClientBean4 = this.f42601x2;
                if (iotClientBean4 instanceof IotLightStripBean) {
                    this.M4 = ((IotLightStripBean) iotClientBean4).isTempRangeValid() && this.E4;
                    this.G5 = true;
                }
            }
        }
    }

    private void a4(int i10) {
        CheckBox checkBox;
        switch (i10) {
            case 0:
                checkBox = ((a0) this.Y).f51346l.f51528e;
                break;
            case 1:
                checkBox = ((a0) this.Y).f51346l.f51526c;
                break;
            case 2:
                checkBox = ((a0) this.Y).f51346l.f51530g;
                break;
            case 3:
                checkBox = ((a0) this.Y).f51346l.f51531h;
                break;
            case 4:
                checkBox = ((a0) this.Y).f51346l.f51529f;
                break;
            case 5:
                checkBox = ((a0) this.Y).f51346l.f51525b;
                break;
            case 6:
                checkBox = ((a0) this.Y).f51346l.f51527d;
                break;
            default:
                return;
        }
        checkBox.setChecked(true);
    }

    private void b4() {
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.f.mp_iot_smart_device_new_schedule));
        h2(bool);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.f.mp_iot_talkback_close));
        o2(Integer.valueOf(c.k.common_save));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_schedule_setting));
        V1(new r(this));
        b2(new s(this));
    }

    private void c4() {
        this.M5 = 127;
        for (int i10 = 0; i10 < 7; i10++) {
            a4(i10);
        }
        String E = this.f42600w3.E(requireContext(), this.M5);
        ((a0) this.Y).f51345k.setText(E);
        if (E.isEmpty()) {
            ((a0) this.Y).f51345k.setVisibility(8);
        } else {
            ((a0) this.Y).f51345k.setVisibility(0);
        }
    }

    private void d4() {
        e4();
        int U3 = U3();
        ((a0) this.Y).f51343i.setContentText(b7.b.v(getContext(), U3));
        M4(U3);
        c4();
        if (this.E3) {
            Y3();
        }
        int i10 = 8;
        ((a0) this.Y).f51338d.setVisibility(this.E3 ? 0 : 8);
        TPSingleLineItemView tPSingleLineItemView = ((a0) this.Y).f51337c;
        if (this.E3) {
            i10 = 0;
        }
        tPSingleLineItemView.setVisibility(i10);
        ((a0) this.Y).f51338d.setOnClickListener(new u(this));
        ((a0) this.Y).f51337c.setOnClickListener(new x(this));
        ((a0) this.Y).f51338d.setActionCheckedChangeListener(new e(this));
        ((a0) this.Y).f51337c.setActionCheckedChangeListener(new f(this));
        ((a0) this.Y).f51346l.f51528e.setOnCheckedChangeListener(new g(this));
        ((a0) this.Y).f51346l.f51526c.setOnCheckedChangeListener(new h(this));
        ((a0) this.Y).f51346l.f51530g.setOnCheckedChangeListener(new i(this));
        ((a0) this.Y).f51346l.f51531h.setOnCheckedChangeListener(new j(this));
        ((a0) this.Y).f51346l.f51529f.setOnCheckedChangeListener(new k(this));
        ((a0) this.Y).f51346l.f51525b.setOnCheckedChangeListener(new l(this));
        ((a0) this.Y).f51346l.f51527d.setOnCheckedChangeListener(new v(this));
        ((a0) this.Y).f51339e.setOnClickListener(new w(this));
        R1(false);
        setCancelable(false);
        IoTSmartActionExtensionsKt.i(((a0) this.Y).f51346l, requireContext());
    }

    private void e4() {
        ((a0) this.Y).f51346l.f51526c.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(requireContext(), 1));
        ((a0) this.Y).f51346l.f51530g.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(requireContext(), 2));
        ((a0) this.Y).f51346l.f51531h.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(requireContext(), 3));
        ((a0) this.Y).f51346l.f51529f.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(requireContext(), 4));
        ((a0) this.Y).f51346l.f51525b.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(requireContext(), 5));
        ((a0) this.Y).f51346l.f51527d.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(requireContext(), 6));
        ((a0) this.Y).f51346l.f51528e.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(requireContext(), 0));
    }

    private boolean f4() {
        return ((a0) this.Y).f51346l.f51528e.isChecked() || ((a0) this.Y).f51346l.f51526c.isChecked() || ((a0) this.Y).f51346l.f51530g.isChecked() || ((a0) this.Y).f51346l.f51531h.isChecked() || ((a0) this.Y).f51346l.f51529f.isChecked() || ((a0) this.Y).f51346l.f51525b.isChecked() || ((a0) this.Y).f51346l.f51527d.isChecked();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(TPModalBottomSheet tPModalBottomSheet) {
        T3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(TPModalBottomSheet tPModalBottomSheet) {
        m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(CompoundButton compoundButton, boolean z10) {
        E4(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(CompoundButton compoundButton, boolean z10) {
        E4(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(CompoundButton compoundButton, boolean z10) {
        E4(3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(CompoundButton compoundButton, boolean z10) {
        E4(4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(CompoundButton compoundButton, boolean z10) {
        E4(5);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(CompoundButton compoundButton, boolean z10) {
        E4(6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(View view) {
        if (this.f42598dc == null) {
            this.f42598dc = new sb.c();
        }
        if (!this.f42598dc.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleAddFragment", "lambda$initView$16", new Object[]{view}))) {
            W3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(View view) {
        if (this.f42598dc == null) {
            this.f42598dc = new sb.c();
        }
        if (!this.f42598dc.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleAddFragment", "lambda$initView$5", new Object[]{view}))) {
            Y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(View view) {
        if (this.f42598dc == null) {
            this.f42598dc = new sb.c();
        }
        if (!this.f42598dc.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleAddFragment", "lambda$initView$6", new Object[]{view}))) {
            X3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            ((a0) this.Y).f51338d.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            ((a0) this.Y).f51337c.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(CompoundButton compoundButton, boolean z10) {
        E4(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(View view) {
        if (this.f42598dc == null) {
            this.f42598dc = new sb.c();
        }
        if (!this.f42598dc.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleAddFragment", "lambda$setEffectTimeClick$17", new Object[]{view}))) {
            R4(this.G6 / 60);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(MaterialTimePicker materialTimePicker, View view) {
        if (this.f42598dc == null) {
            this.f42598dc = new sb.c();
        }
        if (!this.f42598dc.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleAddFragment", "lambda$showEffectTimePickerDialog$18", new Object[]{view}))) {
            this.G6 = ((materialTimePicker.y0() * 60) + materialTimePicker.A0()) * 60;
            ((a0) this.Y).f51343i.setContentText(b7.b.v(getContext(), this.G6 / 60));
            h2(Boolean.valueOf(f4()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(DialogInterface dialogInterface) {
        this.O2 = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(Boolean bool) {
        if (bool == null) {
            this.S7.setEndOptionLoadingIndicatorVisible(true);
            Q4(false);
        } else if (bool.booleanValue()) {
            this.f42599sa = true;
        } else {
            this.S7.setEndOptionLoadingIndicatorVisible(false);
            Q4(true);
            TPSnackBar.t(getDialog(), getString(c.k.common_save_failed), W0());
        }
    }

    /* access modifiers changed from: protected */
    public void D4() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).B(c.f.mp_iot_parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(c.f.mp_iot_parent_control_discard, new p(this)).m(c.f.mp_iot_parent_control_discard_change_message).O();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        V3();
        b4();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: S3 */
    public a0 G2(@NonNull View view, @Nullable Bundle bundle) {
        a0 a10 = a0.a(view);
        this.S7 = (TPTopBar) view.getRootView().findViewById(b.h.bottom_sheet_topbar);
        return a10;
    }

    /* access modifiers changed from: protected */
    public boolean g4() {
        return this.f42597cc || this.G6 != this.P7 || !((a0) this.Y).f51346l.f51528e.isChecked() || !((a0) this.Y).f51346l.f51526c.isChecked() || !((a0) this.Y).f51346l.f51530g.isChecked() || !((a0) this.Y).f51346l.f51531h.isChecked() || !((a0) this.Y).f51346l.f51529f.isChecked() || !((a0) this.Y).f51346l.f51525b.isChecked() || !((a0) this.Y).f51346l.f51527d.isChecked() || ((a0) this.Y).f51337c.I();
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (!f.a(this)) {
            if (g4()) {
                D4();
                return true;
            }
            super.m();
        }
        return super.m();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f42600w3 = (SmartClientScheduleViewModel) new w0(requireActivity()).a(SmartClientScheduleViewModel.class);
        this.V2 = (SmartActionViewModel) new w0(this).a(SmartActionViewModel.class);
        Z3();
        d4();
        this.f42600w3.F().j(getViewLifecycleOwner(), new d(this));
        this.f42600w3.O().j(this, new o(this));
        this.V2.v().j(this, new q(this));
    }
}
