package com.tplink.apps.feature.smart.smartaction.schedule.view;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import com.google.android.material.timepicker.MaterialTimePicker;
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
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightDetailSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightStripDetailSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt;
import com.tplink.apps.feature.smart.smartaction.schedule.viewmodel.SmartClientScheduleViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import java.util.Objects;
import p9.d;
import pb.b;
import sb.c;

@AndroidEntryPoint
public class SmartScheduleEditActivity extends b<d> {
    private static final int V2 = 2700;

    /* renamed from: w3  reason: collision with root package name */
    private static final String f42604w3 = "%1s, %2s";
    private c O2;
    private SmartClientScheduleViewModel S;
    private MenuItem V1;
    private SmartActionViewModel W;
    private IotClientBean X;
    private AutomationTaskBean Y;
    private ShortcutActionBean Z;

    /* renamed from: b1  reason: collision with root package name */
    private List<AutomationTaskBean> f42605b1;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f42606b2;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f42607i1;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f42608i2;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f42609v1;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f42610v2;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f42611w2;

    /* renamed from: x1  reason: collision with root package name */
    private int f42612x1;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f42613x2;

    /* renamed from: y1  reason: collision with root package name */
    private int f42614y1;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f42615y2;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42616a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42616a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42616a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42616a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.schedule.view.SmartScheduleEditActivity.a.<clinit>():void");
        }
    }

    private void A3(MenuItem menuItem, boolean z10) {
        if (z10) {
            menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        } else {
            menuItem.setActionView((View) null);
        }
    }

    private void B3(AutomationTaskBean automationTaskBean) {
        if (E2() && automationTaskBean != null && !automationTaskBean.getAction_list().isEmpty()) {
            ShortcutActionBean shortcutActionBean = automationTaskBean.getAction_list().get(0);
            if (this.f42606b2) {
                int i10 = a.f42616a[this.X.getCategory().ordinal()];
                if (i10 == 1) {
                    y3(shortcutActionBean);
                } else if (i10 == 2) {
                    z3(shortcutActionBean);
                } else if (i10 == 3) {
                    SwitchDetail switchDetail = new SwitchDetail();
                    OnOffFunction onOffFunction = new OnOffFunction();
                    onOffFunction.setIs_on(Boolean.valueOf(((d) this.J).f51383d.I()));
                    switchDetail.setOnOffFunctionDetail(onOffFunction);
                    shortcutActionBean.setDetail(switchDetail);
                }
            }
        }
    }

    private void C3(boolean z10) {
        this.V1.setEnabled(z10);
        ((d) this.J).f51392m.getActionSwitch().setEnabled(z10);
        ((d) this.J).f51389j.setEnabled(z10);
        ((d) this.J).f51383d.setEnabled(z10);
        ((d) this.J).f51382c.setEnabled(z10);
        ((d) this.J).f51384e.setEnabled(z10);
        ((d) this.J).f51394o.f51528e.setEnabled(z10);
        ((d) this.J).f51394o.f51526c.setEnabled(z10);
        ((d) this.J).f51394o.f51530g.setEnabled(z10);
        ((d) this.J).f51394o.f51531h.setEnabled(z10);
        ((d) this.J).f51394o.f51529f.setEnabled(z10);
        ((d) this.J).f51394o.f51525b.setEnabled(z10);
        ((d) this.J).f51394o.f51527d.setEnabled(z10);
        ((d) this.J).f51387h.setEnabled(z10);
    }

    private void D3(int i10) {
        this.f42614y1 = i10;
        for (int i11 = 0; i11 < 7; i11++) {
            boolean z10 = true;
            if ((this.f42614y1 & (1 << i11)) <= 0) {
                z10 = false;
            }
            v3(i11, z10);
        }
    }

    private boolean E2() {
        AutomationTaskBean automationTaskBean;
        if (this.f42606b2 && (automationTaskBean = this.Y) != null && !automationTaskBean.getAction_list().isEmpty()) {
            ShortcutActionBean shortcutActionBean = this.Y.getAction_list().get(0);
            EnumIotCategoryType category = shortcutActionBean.getCategory();
            Object detail = shortcutActionBean.getDetail();
            if (!(category == null || detail == null)) {
                int i10 = a.f42616a[category.ordinal()];
                if (i10 == 1) {
                    return F2(detail);
                }
                if (i10 == 2) {
                    return G2(detail);
                }
                if (i10 == 3) {
                    return K2(detail);
                }
            }
        }
        return false;
    }

    private void E3(AutomationTaskBean automationTaskBean) {
        if (I2() && automationTaskBean != null) {
            automationTaskBean.setFrom_time(this.f42612x1);
            automationTaskBean.setRepeat_time(this.f42614y1);
            automationTaskBean.setIs_enable(((d) this.J).f51392m.I());
        }
    }

    private boolean F2(Object obj) {
        if (!(obj instanceof LightDetail)) {
            return false;
        }
        LightDetail lightDetail = (LightDetail) obj;
        OnOffFunction onOffFunction = lightDetail.getOnOffFunction();
        if (onOffFunction != null && ((d) this.J).f51383d.I() != onOffFunction.is_on().booleanValue()) {
            return true;
        }
        ShortcutActionBean shortcutActionBean = this.Z;
        if (shortcutActionBean == null || shortcutActionBean.getDetail() == null || !(this.Z.getDetail() instanceof LightDetail)) {
            return false;
        }
        LightDetail lightDetail2 = (LightDetail) this.Z.getDetail();
        if (Objects.equals(lightDetail.getDimingDegreeFunction(), lightDetail2.getDimingDegreeFunction()) && Objects.equals(lightDetail.getColorFunction(), lightDetail2.getColorFunction())) {
            return !Objects.equals(lightDetail.getColorTemperatureFunction(), lightDetail2.getColorTemperatureFunction());
        }
        return true;
    }

    private void F3(int i10) {
        View findViewById = findViewById(c.g.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    private boolean G2(Object obj) {
        if (!(obj instanceof LightStripDetail)) {
            return false;
        }
        LightStripDetail lightStripDetail = (LightStripDetail) obj;
        OnOffFunction onOffFunction = lightStripDetail.getOnOffFunction();
        if (onOffFunction != null && ((d) this.J).f51383d.I() != onOffFunction.is_on().booleanValue()) {
            return true;
        }
        ShortcutActionBean shortcutActionBean = this.Z;
        if (shortcutActionBean == null || shortcutActionBean.getDetail() == null || !(this.Z.getDetail() instanceof LightStripDetail)) {
            return false;
        }
        LightStripDetail lightStripDetail2 = (LightStripDetail) this.Z.getDetail();
        if (Objects.equals(lightStripDetail.getDimingDegreeFunction(), lightStripDetail2.getDimingDegreeFunction()) && Objects.equals(lightStripDetail.getColorFunction(), lightStripDetail2.getColorFunction()) && Objects.equals(lightStripDetail.getLightingEffectFunction(), lightStripDetail2.getLightingEffectFunction())) {
            return !Objects.equals(lightStripDetail.getColorTemperatureFunction(), lightStripDetail2.getColorTemperatureFunction());
        }
        return true;
    }

    private void G3(int i10) {
        if (this.S.Q()) {
            onPageReadOnly(((d) this.J).getRoot());
        } else if (!this.f42609v1) {
            this.f42609v1 = true;
            MaterialTimePicker j10 = new MaterialTimePicker.d().l(0).s(this.f42607i1 ? 1 : 0).k(i10 / 60).m(i10 % 60).j();
            j10.w0(new h0(this, j10));
            j10.addOnDismissListener(new i0(this));
            j10.show(B0(), "EffectTimePickerDialog");
        }
    }

    private void H2() {
        MenuItem menuItem = this.V1;
        if (menuItem != null) {
            menuItem.setEnabled(U2() && O1());
        }
    }

    private void H3() {
        new x2.b(this).J(c.f.mp_iot_smart_schedule_add_time_overlap_title).m(c.f.mp_iot_smart_schedule_add_time_overlap_content).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private boolean I2() {
        return (((d) this.J).f51392m.I() == this.Y.is_enable() && this.f42614y1 == this.Y.getRepeat_time() && this.f42612x1 == this.Y.getFrom_time()) ? false : true;
    }

    private void I3(ShortcutActionBean shortcutActionBean) {
        Object detail;
        if (shortcutActionBean.getCategory() != null && (detail = shortcutActionBean.getDetail()) != null) {
            if (detail instanceof LightStripDetail) {
                LightStripDetail lightStripDetail = (LightStripDetail) detail;
                DimingDegreeFunction dimingDegreeFunction = lightStripDetail.getDimingDegreeFunction();
                ColorFunction colorFunction = lightStripDetail.getColorFunction();
                ColorTemperatureFunction colorTemperatureFunction = lightStripDetail.getColorTemperatureFunction();
                LightingEffectFunction lightingEffectFunction = lightStripDetail.getLightingEffectFunction();
                if (!(colorFunction == null && colorTemperatureFunction == null && dimingDegreeFunction == null && lightingEffectFunction == null)) {
                    ((d) this.J).f51384e.setContentText((String) null);
                    ((d) this.J).f51384e.getContent().setVisibility(0);
                    x3(dimingDegreeFunction, colorFunction, colorTemperatureFunction, lightingEffectFunction);
                    return;
                }
            } else if (detail instanceof LightDetail) {
                LightDetail lightDetail = (LightDetail) detail;
                DimingDegreeFunction dimingDegreeFunction2 = lightDetail.getDimingDegreeFunction();
                ColorFunction colorFunction2 = lightDetail.getColorFunction();
                ColorTemperatureFunction colorTemperatureFunction2 = lightDetail.getColorTemperatureFunction();
                if (!(colorFunction2 == null && colorTemperatureFunction2 == null && dimingDegreeFunction2 == null)) {
                    ((d) this.J).f51384e.setContentText((String) null);
                    ((d) this.J).f51384e.getContent().setVisibility(0);
                    x3(dimingDegreeFunction2, colorFunction2, colorTemperatureFunction2, (LightingEffectFunction) null);
                    return;
                }
            } else {
                return;
            }
            ((d) this.J).f51384e.setContentText(c.f.mp_iot_wireless_encryption_none);
            ((d) this.J).f51384e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    private void J2() {
        if (this.S.B(this.f42612x1, this.f42614y1, this.Y)) {
            H3();
        } else {
            M2();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0050, code lost:
        if (r0.is_on().booleanValue() != false) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0068, code lost:
        if (r0.is_on().booleanValue() != false) goto L_0x0052;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0071  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void J3() {
        /*
            r5 = this;
            boolean r0 = r5.f42606b2
            if (r0 == 0) goto L_0x0074
            com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean r0 = r5.Y
            java.util.List r0 = r0.getAction_list()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean r0 = (com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean) r0
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r2 = r0.getCategory()
            if (r2 != 0) goto L_0x0018
            return
        L_0x0018:
            java.lang.Object r0 = r0.getDetail()
            if (r0 != 0) goto L_0x001f
            return
        L_0x001f:
            int[] r3 = com.tplink.apps.feature.smart.smartaction.schedule.view.SmartScheduleEditActivity.a.f42616a
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L_0x0054
            r4 = 2
            if (r2 == r4) goto L_0x003c
            r3 = 3
            if (r2 == r3) goto L_0x0031
            goto L_0x006b
        L_0x0031:
            boolean r2 = r0 instanceof com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail
            if (r2 == 0) goto L_0x006b
            com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail r0 = (com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail) r0
            boolean r1 = r0.is_on()
            goto L_0x006b
        L_0x003c:
            boolean r2 = r0 instanceof com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail
            if (r2 == 0) goto L_0x006b
            com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail r0 = (com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail) r0
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r0 = r0.getOnOffFunction()
            if (r0 == 0) goto L_0x006b
            java.lang.Boolean r0 = r0.is_on()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x006b
        L_0x0052:
            r1 = r3
            goto L_0x006b
        L_0x0054:
            boolean r2 = r0 instanceof com.tplink.apps.data.iot.client.model.iotdetail.LightDetail
            if (r2 == 0) goto L_0x006b
            com.tplink.apps.data.iot.client.model.iotdetail.LightDetail r0 = (com.tplink.apps.data.iot.client.model.iotdetail.LightDetail) r0
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r0 = r0.getOnOffFunction()
            if (r0 == 0) goto L_0x006b
            java.lang.Boolean r0 = r0.is_on()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x006b
            goto L_0x0052
        L_0x006b:
            if (r1 == 0) goto L_0x0071
            r5.Q2()
            goto L_0x0074
        L_0x0071:
            r5.P2()
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.schedule.view.SmartScheduleEditActivity.J3():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r3 = ((com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail) r3).getOnOffFunctionDetail();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean K2(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail
            r1 = 0
            if (r0 == 0) goto L_0x0022
            com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail r3 = (com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail) r3
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r3 = r3.getOnOffFunctionDetail()
            if (r3 == 0) goto L_0x0022
            T r0 = r2.J
            p9.d r0 = (p9.d) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f51383d
            boolean r0 = r0.I()
            java.lang.Boolean r3 = r3.is_on()
            boolean r3 = r3.booleanValue()
            if (r0 == r3) goto L_0x0022
            r1 = 1
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.schedule.view.SmartScheduleEditActivity.K2(java.lang.Object):boolean");
    }

    private void K3() {
        TextView textView;
        int from_time = this.Y.getFrom_time() / 60;
        ((d) this.J).f51389j.setContentText(b7.b.v(this, from_time));
        ((d) this.J).f51392m.setActionChecked(this.Y.is_enable());
        w3(from_time);
        D3(this.Y.getRepeat_time());
        J3();
        int i10 = 0;
        if (!this.Y.getAction_list().isEmpty()) {
            this.Z = this.Y.getAction_list().get(0).clone();
            I3(this.Y.getAction_list().get(0));
        }
        String E = this.S.E(this, this.f42614y1);
        ((d) this.J).f51393n.setText(E);
        if (E.isEmpty()) {
            textView = ((d) this.J).f51393n;
            i10 = 8;
        } else {
            textView = ((d) this.J).f51393n;
        }
        textView.setVisibility(i10);
    }

    private void L2() {
        if (this.S.Q()) {
            onPageReadOnly(((d) this.J).getRoot());
            return;
        }
        AutomationTaskBean automationTaskBean = this.Y;
        if (automationTaskBean != null) {
            this.S.o0(automationTaskBean);
        }
    }

    private void M2() {
        AutomationTaskBean clone = this.Y.clone();
        E3(clone);
        B3(clone);
        if (I2() && E2()) {
            this.S.m0(clone, clone.getAction_list().get(0));
        } else if (I2()) {
            this.S.l0(clone);
        } else {
            this.S.k0(clone.getAction_list().get(0));
        }
    }

    private void N2() {
        Bundle extras;
        if (!(getIntent() == null || (extras = getIntent().getExtras()) == null)) {
            this.X = (IotClientBean) extras.getSerializable("iot_device");
            this.Y = (AutomationTaskBean) extras.getSerializable("AutomationTaskBean");
            this.f42605b1 = (List) extras.getSerializable(SmartScheduleListActivity.f42617b1);
        }
        this.f42607i1 = PlatformUtils.h(this);
        IotClientBean iotClientBean = this.X;
        if (iotClientBean != null) {
            int i10 = a.f42616a[iotClientBean.getCategory().ordinal()];
            if (i10 == 1 || i10 == 2) {
                this.f42608i2 = true;
                IotClientBean iotClientBean2 = this.X;
                if (iotClientBean2 instanceof com.tplink.apps.data.iot.client.model.base.a) {
                    this.f42606b2 = ((com.tplink.apps.data.iot.client.model.base.a) iotClientBean2).isOnAndOffSupport();
                    this.f42613x2 = ((com.tplink.apps.data.iot.client.model.base.a) this.X).isBrightnessControlSupport();
                    this.f42610v2 = ((com.tplink.apps.data.iot.client.model.base.a) this.X).isChangeColorSupport();
                    this.f42611w2 = ((com.tplink.apps.data.iot.client.model.base.a) this.X).isColorTemperatureControlSupport();
                }
                IotClientBean iotClientBean3 = this.X;
                if (iotClientBean3 instanceof IotLightStripBean) {
                    this.f42611w2 = ((IotLightStripBean) iotClientBean3).isTempRangeValid() && this.f42610v2;
                    this.f42615y2 = true;
                }
            } else if (i10 == 3) {
                IotClientBean iotClientBean4 = this.X;
                if (iotClientBean4 instanceof IotSwitchBean) {
                    this.f42606b2 = ((IotSwitchBean) iotClientBean4).isOnAndOffSupport();
                }
            }
        }
        this.S.p0(this.f42605b1);
    }

    private void O2() {
        Class cls;
        FragmentManager fragmentManager;
        TPModalBottomSheet tPModalBottomSheet;
        TempSmartBean tempSmartBean = new TempSmartBean();
        ShortcutActionBean shortcutActionBean = this.Z;
        if (shortcutActionBean == null) {
            shortcutActionBean = new ShortcutActionBean();
            shortcutActionBean.setCategory(this.X.getCategory());
        }
        tempSmartBean.setActionBean(shortcutActionBean);
        if (EnumIotCategoryType.LIGHT_STRIP.equals(this.X.getCategory())) {
            tPModalBottomSheet = SmartActionLightStripDetailSettingFragment.g4(tempSmartBean, this.f42613x2, this.f42610v2, this.f42611w2, true, this.f42615y2);
            fragmentManager = B0();
            cls = SmartActionLightStripDetailSettingFragment.class;
        } else {
            tPModalBottomSheet = SmartActionLightDetailSettingFragment.a4(tempSmartBean, this.f42613x2, this.f42610v2, this.f42611w2, true);
            fragmentManager = B0();
            cls = SmartActionLightDetailSettingFragment.class;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    private void P2() {
        ((d) this.J).f51383d.setActionChecked(false);
        ((d) this.J).f51382c.setActionChecked(true);
        ((d) this.J).f51385f.setVisibility(8);
        ((d) this.J).f51386g.setVisibility(8);
        H2();
    }

    private void Q2() {
        TPConstraintCardView tPConstraintCardView;
        ((d) this.J).f51383d.setActionChecked(true);
        int i10 = 0;
        ((d) this.J).f51382c.setActionChecked(false);
        if (!this.f42608i2 || (!this.f42613x2 && !this.f42610v2 && !this.f42611w2)) {
            tPConstraintCardView = ((d) this.J).f51385f;
            i10 = 8;
        } else {
            tPConstraintCardView = ((d) this.J).f51385f;
        }
        tPConstraintCardView.setVisibility(i10);
        ((d) this.J).f51386g.setVisibility(i10);
        H2();
    }

    /* access modifiers changed from: private */
    public void R2(Boolean bool) {
        if (bool == null) {
            A3(this.V1, true);
            C3(false);
        } else if (bool.booleanValue()) {
            this.S.I();
            A3(this.V1, false);
            C3(true);
            finish();
        } else {
            A3(this.V1, false);
            C3(true);
            TPSnackBar.u(getString(c.k.common_save_failed), ((d) this.J).getRoot());
        }
    }

    private void S2() {
        T2();
        F3(c.f.mp_iot_smart_device_edit_schedule);
        if (this.Y != null) {
            K3();
            int i10 = 0;
            ((d) this.J).f51383d.setVisibility(this.f42606b2 ? 0 : 8);
            TPSingleLineItemView tPSingleLineItemView = ((d) this.J).f51382c;
            if (!this.f42606b2) {
                i10 = 8;
            }
            tPSingleLineItemView.setVisibility(i10);
            ((d) this.J).f51383d.setOnClickListener(new z(this));
            ((d) this.J).f51382c.setOnClickListener(new n0(this));
            ((d) this.J).f51383d.setActionCheckedChangeListener(new o0(this));
            ((d) this.J).f51382c.setActionCheckedChangeListener(new p0(this));
            ((d) this.J).f51394o.f51528e.setOnCheckedChangeListener(new q0(this));
            ((d) this.J).f51394o.f51526c.setOnCheckedChangeListener(new r0(this));
            ((d) this.J).f51394o.f51530g.setOnCheckedChangeListener(new a0(this));
            ((d) this.J).f51394o.f51531h.setOnCheckedChangeListener(new b0(this));
            ((d) this.J).f51394o.f51529f.setOnCheckedChangeListener(new c0(this));
            ((d) this.J).f51394o.f51525b.setOnCheckedChangeListener(new d0(this));
            ((d) this.J).f51394o.f51527d.setOnCheckedChangeListener(new j0(this));
            ((d) this.J).f51392m.setActionCheckedChangeListener(new k0(this));
            ((d) this.J).f51384e.setOnClickListener(new l0(this));
            ((d) this.J).f51387h.setOnClickListener(new m0(this));
        }
        IoTSmartActionExtensionsKt.i(((d) this.J).f51394o, this);
    }

    private void T2() {
        ((d) this.J).f51394o.f51526c.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(this, 1));
        ((d) this.J).f51394o.f51530g.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(this, 2));
        ((d) this.J).f51394o.f51531h.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(this, 3));
        ((d) this.J).f51394o.f51529f.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(this, 4));
        ((d) this.J).f51394o.f51525b.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(this, 5));
        ((d) this.J).f51394o.f51527d.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(this, 6));
        ((d) this.J).f51394o.f51528e.setText(com.tplink.apps.feature.smart.smartaction.utils.b.l(this, 0));
    }

    private boolean U2() {
        return ((d) this.J).f51394o.f51528e.isChecked() || ((d) this.J).f51394o.f51526c.isChecked() || ((d) this.J).f51394o.f51530g.isChecked() || ((d) this.J).f51394o.f51531h.isChecked() || ((d) this.J).f51394o.f51529f.isChecked() || ((d) this.J).f51394o.f51525b.isChecked() || ((d) this.J).f51394o.f51527d.isChecked();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleEditActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.Q()) {
                onPageReadOnly(((d) this.J).getRoot());
            } else {
                Q2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(CompoundButton compoundButton, boolean z10) {
        n3(5, compoundButton);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(CompoundButton compoundButton, boolean z10) {
        n3(6, compoundButton);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.S.Q()) {
            H2();
            return;
        }
        compoundButton.toggle();
        onPageReadOnly(((d) this.J).getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleEditActivity", "lambda$initView$13", new Object[]{view}))) {
            O2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleEditActivity", "lambda$initView$14", new Object[]{view}))) {
            L2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleEditActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.Q()) {
                onPageReadOnly(((d) this.J).getRoot());
            } else {
                P2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11 && z10) {
            ((d) this.J).f51383d.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11 && z10) {
            ((d) this.J).f51382c.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(CompoundButton compoundButton, boolean z10) {
        n3(0, compoundButton);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(CompoundButton compoundButton, boolean z10) {
        n3(1, compoundButton);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(CompoundButton compoundButton, boolean z10) {
        n3(2, compoundButton);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(CompoundButton compoundButton, boolean z10) {
        n3(3, compoundButton);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(CompoundButton compoundButton, boolean z10) {
        n3(4, compoundButton);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleEditActivity", "lambda$setEffectTimeClick$15", new Object[]{view}))) {
            G3(this.f42612x1 / 60);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(MaterialTimePicker materialTimePicker, View view) {
        if (this.O2 == null) {
            this.O2 = new sb.c();
        }
        if (!this.O2.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleEditActivity", "lambda$showEffectTimePickerDialog$16", new Object[]{view}))) {
            int y02 = ((materialTimePicker.y0() * 60) + materialTimePicker.A0()) * 60;
            this.f42612x1 = y02;
            ((d) this.J).f51389j.setContentText(b7.b.v(this, y02 / 60));
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(DialogInterface dialogInterface) {
        this.f42609v1 = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(TempSmartBean tempSmartBean) {
        ShortcutActionBean actionBean = tempSmartBean.getActionBean();
        this.Z = actionBean;
        I3(actionBean);
        H2();
    }

    private void n3(int i10, CompoundButton compoundButton) {
        int i11;
        TextView textView;
        if (!compoundButton.isPressed() || !this.S.Q()) {
            int i12 = this.f42614y1;
            int i13 = 1 << i10;
            this.f42614y1 = (i12 & i13) > 0 ? i13 ^ i12 : i13 | i12;
            String E = this.S.E(this, this.f42614y1);
            ((d) this.J).f51393n.setText(E);
            if (E.isEmpty()) {
                textView = ((d) this.J).f51393n;
                i11 = 8;
            } else {
                textView = ((d) this.J).f51393n;
                i11 = 0;
            }
            textView.setVisibility(i11);
            H2();
            return;
        }
        compoundButton.toggle();
        onPageReadOnly(((d) this.J).getRoot());
    }

    private void o3(DimingDegreeFunction dimingDegreeFunction, ColorFunction colorFunction) {
        r3(dimingDegreeFunction);
        s3(colorFunction.getColor().intValue());
    }

    private void p3(DimingDegreeFunction dimingDegreeFunction, LightingEffectFunction lightingEffectFunction) {
        int intValue = dimingDegreeFunction.getDiming_degree().intValue();
        if (intValue <= 0) {
            intValue = 1;
        } else if (intValue > 100) {
            intValue = 100;
        }
        ((d) this.J).f51384e.setContentText(String.format(f42604w3, new Object[]{s8.a.b(this, lightingEffectFunction.getLightStripEffect()), getString(c.f.mp_iot_common_percent_format, new Object[]{Integer.valueOf(intValue)})}));
        ((d) this.J).f51384e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void q3(DimingDegreeFunction dimingDegreeFunction, ColorTemperatureFunction colorTemperatureFunction) {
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
        ((d) this.J).f51384e.setContentText(String.format(f42604w3, new Object[]{getString(c.f.mp_iot_common_color_temp_format, new Object[]{Integer.valueOf(intValue2)}), getString(c.f.mp_iot_common_percent_format, new Object[]{Integer.valueOf(intValue)})}));
        ((d) this.J).f51384e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void r3(DimingDegreeFunction dimingDegreeFunction) {
        int intValue = dimingDegreeFunction.getDiming_degree().intValue();
        if (intValue <= 0) {
            intValue = 1;
        } else if (intValue > 100) {
            intValue = 100;
        }
        ((d) this.J).f51384e.setContentText(getString(c.f.mp_iot_common_percent_format, new Object[]{Integer.valueOf(intValue)}));
        ((d) this.J).f51384e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void s3(int i10) {
        if (i10 > 16777215) {
            i10 = 16777215;
        } else if (i10 < 0) {
            i10 = 0;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(com.tplink.libtputility.platform.a.b(this, 10.0f), com.tplink.libtputility.platform.a.b(this, 10.0f));
        gradientDrawable.setUseLevel(false);
        gradientDrawable.setStroke(com.tplink.libtputility.platform.a.b(this, 1.0f), e.a.a(this, b.e.tpds_gray_dark_alpha_24).withAlpha(16));
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i10 | -16777216);
        ((d) this.J).f51384e.getContent().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(this, 6.0f));
        ((d) this.J).f51384e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds(gradientDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void t3(LightingEffectFunction lightingEffectFunction) {
        ((d) this.J).f51384e.setContentText(s8.a.b(this, lightingEffectFunction.getLightStripEffect()));
        ((d) this.J).f51384e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void u3(ColorTemperatureFunction colorTemperatureFunction) {
        int intValue = (colorTemperatureFunction.getColor_temp_min() == null || colorTemperatureFunction.getColor_temp_min().intValue() <= 0) ? 2700 : colorTemperatureFunction.getColor_temp_min().intValue();
        if (colorTemperatureFunction.getColor_temperature() != null && colorTemperatureFunction.getColor_temperature().intValue() > 0) {
            intValue = colorTemperatureFunction.getColor_temperature().intValue();
        }
        ((d) this.J).f51384e.setContentText(getString(c.f.mp_iot_common_color_temp_format, new Object[]{Integer.valueOf(intValue)}));
        ((d) this.J).f51384e.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void v3(int i10, boolean z10) {
        CheckBox checkBox;
        switch (i10) {
            case 0:
                checkBox = ((d) this.J).f51394o.f51528e;
                break;
            case 1:
                checkBox = ((d) this.J).f51394o.f51526c;
                break;
            case 2:
                checkBox = ((d) this.J).f51394o.f51530g;
                break;
            case 3:
                checkBox = ((d) this.J).f51394o.f51531h;
                break;
            case 4:
                checkBox = ((d) this.J).f51394o.f51529f;
                break;
            case 5:
                checkBox = ((d) this.J).f51394o.f51525b;
                break;
            case 6:
                checkBox = ((d) this.J).f51394o.f51527d;
                break;
            default:
                return;
        }
        checkBox.setChecked(z10);
    }

    private void w3(int i10) {
        this.f42612x1 = i10 * 60;
        ((d) this.J).f51389j.setOnClickListener(new e0(this));
    }

    private void x3(DimingDegreeFunction dimingDegreeFunction, ColorFunction colorFunction, ColorTemperatureFunction colorTemperatureFunction, LightingEffectFunction lightingEffectFunction) {
        if (dimingDegreeFunction != null) {
            if (colorFunction != null) {
                o3(dimingDegreeFunction, colorFunction);
            } else if (colorTemperatureFunction != null) {
                q3(dimingDegreeFunction, colorTemperatureFunction);
            } else if (lightingEffectFunction != null) {
                p3(dimingDegreeFunction, lightingEffectFunction);
            } else {
                r3(dimingDegreeFunction);
            }
        } else if (colorFunction != null) {
            s3(colorFunction.getColor().intValue());
        } else if (lightingEffectFunction != null) {
            t3(lightingEffectFunction);
        } else {
            u3(colorTemperatureFunction);
        }
    }

    private void y3(ShortcutActionBean shortcutActionBean) {
        LightDetail lightDetail = new LightDetail();
        OnOffFunction onOffFunction = new OnOffFunction();
        onOffFunction.setIs_on(Boolean.valueOf(((d) this.J).f51383d.I()));
        lightDetail.setOnOffFunction(onOffFunction);
        ShortcutActionBean shortcutActionBean2 = this.Z;
        if (!(shortcutActionBean2 == null || shortcutActionBean2.getDetail() == null)) {
            LightDetail lightDetail2 = (LightDetail) this.Z.getDetail();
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

    private void z3(ShortcutActionBean shortcutActionBean) {
        LightStripDetail lightStripDetail = new LightStripDetail();
        OnOffFunction onOffFunction = new OnOffFunction();
        onOffFunction.setIs_on(Boolean.valueOf(((d) this.J).f51383d.I()));
        lightStripDetail.setOnOffFunction(onOffFunction);
        ShortcutActionBean shortcutActionBean2 = this.Z;
        if (!(shortcutActionBean2 == null || shortcutActionBean2.getDetail() == null)) {
            LightStripDetail lightStripDetail2 = (LightStripDetail) this.Z.getDetail();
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

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D2 */
    public d t1(@Nullable Bundle bundle) {
        return d.c(getLayoutInflater());
    }

    public boolean O1() {
        if (this.Y != null) {
            return I2() || E2();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SmartClientScheduleViewModel) new w0(this).a(SmartClientScheduleViewModel.class);
        this.W = (SmartActionViewModel) new w0(this).a(SmartActionViewModel.class);
        N2();
        S2();
        this.S.L().j(this, new f0(this));
        this.S.K().j(this, new f0(this));
        this.W.v().j(this, new g0(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_save, menu);
        this.V1 = menu.findItem(c.g.common_save);
        H2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        J2();
        return true;
    }
}
