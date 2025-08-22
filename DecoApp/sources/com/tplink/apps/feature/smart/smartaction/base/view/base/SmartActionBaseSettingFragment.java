package com.tplink.apps.feature.smart.smartaction.base.view.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutSettingFragment;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.design.picker.TPTimePeriodPickerView;
import com.tplink.design.util.accessibility.g;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import p9.v;
import sb.c;
import sb.d;

@AndroidEntryPoint
public abstract class SmartActionBaseSettingFragment extends b<v> {
    public static final String E4 = "action_mode";
    public static final String G5 = "action_mode_edit";
    public static final String M4 = "action_setting_mode";
    public static final String S4 = "action_mode_create";
    protected SmartActionViewModel E3;
    private c M3;
    protected String O2;
    protected String V2;

    /* renamed from: w3  reason: collision with root package name */
    protected TempSmartBean f42511w3;

    /* renamed from: x2  reason: collision with root package name */
    private int f42512x2 = 0;

    /* renamed from: y2  reason: collision with root package name */
    private int f42513y2 = 0;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42514a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42514a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42514a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42514a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42514a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42514a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment.a.<clinit>():void");
        }
    }

    private void B4(boolean z10, int i10, int i11) {
        TPTimePeriodPickerView tPTimePeriodPickerView;
        if (z10) {
            ((v) this.Y).f51558l.setHourWheelSelectPosition(i10);
            tPTimePeriodPickerView = ((v) this.Y).f51558l;
        } else {
            ((v) this.Y).f51551e.setHourWheelSelectPosition(i10);
            tPTimePeriodPickerView = ((v) this.Y).f51551e;
        }
        tPTimePeriodPickerView.setMinuteWheelSelectPosition(i11);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String C4(boolean r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L_0x0005
            int r0 = r7.f42512x2
            goto L_0x0007
        L_0x0005:
            int r0 = r7.f42513y2
        L_0x0007:
            if (r8 == 0) goto L_0x000c
            int r1 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_client_duration_always
            goto L_0x000e
        L_0x000c:
            int r1 = com.tplink.apps.design.c.k.common_off
        L_0x000e:
            r2 = 0
            if (r0 <= 0) goto L_0x0018
            int r3 = r0 / 3600
            int r4 = r0 % 3600
            int r4 = r4 / 60
            goto L_0x001a
        L_0x0018:
            r3 = r2
            r4 = r3
        L_0x001a:
            if (r0 <= 0) goto L_0x0029
            if (r8 == 0) goto L_0x0029
            T r0 = r7.Y
            p9.v r0 = (p9.v) r0
            android.widget.TextView r0 = r0.f51556j
            java.lang.String r5 = r7.T3(r3, r4)
            goto L_0x0035
        L_0x0029:
            if (r0 <= 0) goto L_0x0038
            T r0 = r7.Y
            p9.v r0 = (p9.v) r0
            android.widget.TextView r0 = r0.f51549c
            java.lang.String r5 = r7.R3(r3, r4)
        L_0x0035:
            r0.setText(r5)
        L_0x0038:
            r0 = 2
            r5 = 1
            if (r3 <= 0) goto L_0x006c
            if (r4 <= 0) goto L_0x006c
            int r1 = r3 + 1
            int r6 = r4 + 1
            r7.B4(r8, r1, r6)
            r8 = 4
            java.lang.Object[] r8 = new java.lang.Object[r8]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r8[r2] = r1
            int r1 = com.tplink.apps.design.c.k.parent_control_time_limit_dail_time_hour
            java.lang.String r1 = r7.getString(r1)
            r8[r5] = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r8[r0] = r1
            int r0 = com.tplink.apps.design.c.k.common_unit_minute_title
            java.lang.String r0 = r7.getString(r0)
            r1 = 3
            r8[r1] = r0
            java.lang.String r0 = "%s %s %s %s"
            java.lang.String r8 = java.lang.String.format(r0, r8)
            return r8
        L_0x006c:
            java.lang.String r6 = "%s %s"
            if (r3 <= 0) goto L_0x008a
            int r1 = r3 + 1
            r7.B4(r8, r1, r5)
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r8[r2] = r0
            int r0 = com.tplink.apps.design.c.k.parent_control_time_limit_dail_time_hour
            java.lang.String r0 = r7.getString(r0)
            r8[r5] = r0
            java.lang.String r8 = java.lang.String.format(r6, r8)
            return r8
        L_0x008a:
            if (r4 <= 0) goto L_0x00a6
            int r1 = r4 + 1
            r7.B4(r8, r5, r1)
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r8[r2] = r0
            int r0 = com.tplink.apps.design.c.k.common_unit_minute_title
            java.lang.String r0 = r7.getString(r0)
            r8[r5] = r0
            java.lang.String r8 = java.lang.String.format(r6, r8)
            return r8
        L_0x00a6:
            java.lang.String r8 = r7.getString(r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment.C4(boolean):java.lang.String");
    }

    private void E4() {
        if (this.E3.H()) {
            l3(((v) this.Y).getRoot());
            return;
        }
        ((v) this.Y).f51550d.getItemViewHelper().R(true);
        ((v) this.Y).f51551e.setVisibility(0);
        TPTimePeriodPickerView tPTimePeriodPickerView = ((v) this.Y).f51551e;
        for (int i10 = 0; i10 < tPTimePeriodPickerView.getChildCount(); i10++) {
            View childAt = tPTimePeriodPickerView.getChildAt(i10);
            if (childAt instanceof WheelView) {
                childAt.setFocusable(true);
                childAt.setAccessibilityLiveRegion(0);
            }
        }
        tPTimePeriodPickerView.setHourWheelOnSelectListener(new p(this, tPTimePeriodPickerView));
        tPTimePeriodPickerView.setMinuteWheelOnSelectListener(new q(this, tPTimePeriodPickerView));
    }

    private String N3(String str, String str2) {
        int i10;
        if (str2 == null || str2.isEmpty()) {
            this.f42513y2 = 0;
            x4();
            return getString(c.k.common_off);
        }
        try {
            i10 = Integer.parseInt(str);
        } catch (Exception unused) {
            i10 = 0;
        }
        int parseInt = Integer.parseInt(str2);
        ((v) this.Y).f51549c.setText(R3(i10, parseInt));
        if (i10 == 0 && parseInt == 0) {
            this.f42513y2 = 0;
            x4();
            return getString(c.k.common_off);
        } else if (i10 == 0) {
            this.f42513y2 = Integer.parseInt(str2) * 60;
            return String.format("%1$s %2$s", new Object[]{str2, getString(c.k.common_unit_minute_title)});
        } else if (parseInt == 0) {
            this.f42513y2 = Integer.parseInt(str) * 3600;
            return String.format("%1$s %2$s", new Object[]{str, getString(c.k.parent_control_time_limit_dail_time_hour)});
        } else {
            this.f42513y2 = (Integer.parseInt(str) * 3600) + (Integer.parseInt(str2) * 60);
            return String.format("%1$s %2$s %3$s %4$s", new Object[]{str, getString(c.k.parent_control_time_limit_dail_time_hour), str2, getString(c.k.common_unit_minute_title)});
        }
    }

    private String O3(String str, String str2) {
        int i10;
        if (str2 == null || str2.isEmpty()) {
            this.f42512x2 = 0;
            A4();
            return getString(c.f.mp_iot_client_duration_always);
        }
        try {
            i10 = Integer.parseInt(str);
        } catch (Exception unused) {
            i10 = 0;
        }
        int parseInt = Integer.parseInt(str2);
        ((v) this.Y).f51556j.setText(T3(i10, parseInt));
        if (i10 == 0 && parseInt == 0) {
            this.f42512x2 = 0;
            A4();
            return getString(c.f.mp_iot_client_duration_always);
        } else if (i10 == 0) {
            this.f42512x2 = Integer.parseInt(str2) * 60;
            return String.format("%1$s %2$s", new Object[]{str2, getString(c.k.common_unit_minute_title)});
        } else if (parseInt == 0) {
            this.f42512x2 = Integer.parseInt(str) * 3600;
            return String.format("%1$s %2$s", new Object[]{str, getString(c.k.parent_control_time_limit_dail_time_hour)});
        } else {
            this.f42512x2 = (Integer.parseInt(str) * 3600) + (Integer.parseInt(str2) * 60);
            return String.format("%1$s %2$s %3$s %4$s", new Object[]{str, getString(c.k.parent_control_time_limit_dail_time_hour), str2, getString(c.k.common_unit_minute_title)});
        }
    }

    private String R3(int i10, int i11) {
        if (d4()) {
            return getString(c.f.mp_iot_smart_action_setting_shortcut_delay_limit, W3(i10, i11));
        }
        return getString(c.f.mp_iot_smart_action_setting_automation_delay_limit, W3(i10, i11));
    }

    private String U3(boolean z10) {
        String string;
        boolean z11 = z10 == e4();
        int i10 = a.f42514a[this.f42511w3.getActionBean().getCategory().ordinal()];
        if (i10 == 1) {
            return getString(z11 ? c.f.mp_iot_quicksetup_smart_bulb_snitall_guide_desc_3_attributed_params_on : c.f.mp_iot_quicksetup_smart_bulb_snitall_guide_desc_3_attributed_params_off);
        } else if (i10 == 2 || i10 == 3) {
            return getString(z11 ? c.f.mp_iot_quicksetup_smart_bulb_snitall_guide_desc_3_attributed_params_on : c.f.mp_iot_quicksetup_smart_bulb_snitall_guide_desc_3_attributed_params_off);
        } else {
            if (i10 == 4) {
                string = getString(z11 ? c.k.common_lock : c.k.common_unlock);
            } else if (i10 != 5) {
                return "";
            } else {
                int i11 = v4() ? c.f.mp_iot_smart_action_network_device_state_high_priority : c.f.mp_iot_low_priority;
                if (!z11) {
                    i11 = c.f.mp_iot_smart_action_network_device_state_not_priority;
                }
                string = getString(i11);
            }
            return string.toLowerCase();
        }
    }

    private String V3(String str) {
        return str.replace(getString(c.k.parent_control_time_limit_dail_time_hour), getString(c.k.speedtest_unit_hour)).replace(getString(c.k.common_unit_minute_title), getString(c.k.common_minute));
    }

    private String W3(int i10, int i11) {
        String str;
        String str2 = "";
        if (i10 == 0 && i11 == 0) {
            return str2;
        }
        if (i10 == 1) {
            str = getString(c.f.mp_iot_common_hour);
        } else if (i10 > 1) {
            str = getString(c.k.family_care_hour_plural, String.valueOf(i10));
        } else {
            str = str2;
        }
        if (i11 == 1) {
            str2 = getString(c.k.common_placeholder_within_blank, String.valueOf(1), getString(c.k.common_minute));
        } else if (i11 > 1) {
            str2 = getString(c.k.family_care_min_plural, String.valueOf(i11));
        }
        if (str.isEmpty()) {
            return str2;
        }
        if (str2.isEmpty()) {
            return str;
        }
        return (str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.f.mp_iot_smart_duration_delay_time) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) + str2;
    }

    private void a4() {
        U1(Boolean.FALSE);
        C2(Integer.valueOf(c4() ? c.f.mp_iot_m6_shortcut_action_add_title : c.f.mp_iot_smart_action_setting_title_edit));
        u2(Integer.valueOf(c4() ? c.f.mp_svg_nav_arrow_start : c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c4() ? c.k.talkback_back : c.f.mp_iot_talkback_close));
        o2(Integer.valueOf(c.k.common_done));
        m2(new o(this));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_action_setting));
    }

    private void b4() {
        ((v) this.Y).f51552f.setOnInflateListener(new m(this));
        ViewStub viewStub = (ViewStub) ((v) this.Y).getRoot().findViewById(c.C0358c.detail_view_stub);
        viewStub.setLayoutResource(P3());
        viewStub.inflate();
        Z3();
    }

    private boolean c4() {
        return S4.equals(this.V2);
    }

    private boolean d4() {
        return SmartShortcutSettingFragment.G5.equals(this.O2) || SmartShortcutSettingFragment.M5.equals(this.O2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/smart/smartaction/base/view/base/SmartActionBaseSettingFragment", "lambda$initDetailView$2", new Object[]{view}))) {
            if (this.E3.H()) {
                l3(((v) this.Y).getRoot());
            } else {
                SmartActionDeviceListFragment.d4(this.f42511w3, SmartBaseDeviceListFragment.E3, this.O2).show(getParentFragmentManager(), SmartActionDeviceListFragment.class.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/smart/smartaction/base/view/base/SmartActionBaseSettingFragment", "lambda$initDetailView$3", new Object[]{view}))) {
            F4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/smart/smartaction/base/view/base/SmartActionBaseSettingFragment", "lambda$initDetailView$4", new Object[]{view}))) {
            E4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4() {
        if (u4()) {
            this.E3.X(w4());
            this.E3.T();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(ViewStub viewStub, View view) {
        M3(view);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k4() {
        return V3(((v) this.Y).f51557k.getItemContentDescription());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l4() {
        return V3(((v) this.Y).f51550d.getItemContentDescription());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void m4(com.tplink.design.picker.TPTimePeriodPickerView r1, com.zyyoona7.wheel.WheelView r2, com.zyyoona7.wheel.adapter.a r3, int r4) {
        /*
            r0 = this;
            int r2 = r2.getSelectedPosition()
            if (r2 != 0) goto L_0x000b
            r2 = 0
        L_0x0007:
            r1.setMinuteWheelSelectPosition(r2)
            goto L_0x0023
        L_0x000b:
            int r2 = r1.getMinuteWheelSelectPosition()
            r3 = 1
            if (r2 != 0) goto L_0x0015
            r1.setMinuteWheelSelectPosition(r3)
        L_0x0015:
            int r2 = r1.getHourWheelSelectPosition()
            if (r2 != r3) goto L_0x0023
            int r2 = r1.getMinuteWheelSelectPosition()
            if (r2 != r3) goto L_0x0023
            r2 = 2
            goto L_0x0007
        L_0x0023:
            java.lang.String r2 = r1.getHourSelectedItem()
            java.lang.String r3 = r1.getMinuteSelectedItem()
            java.lang.String r2 = r0.N3(r2, r3)
            T r3 = r0.Y
            p9.v r3 = (p9.v) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f51550d
            r3.setContentText((java.lang.String) r2)
            T r3 = r0.Y
            p9.v r3 = (p9.v) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f51550d
            com.tplink.design.util.accessibility.d r3 = com.tplink.design.util.accessibility.g.g(r3)
            com.tplink.apps.feature.smart.smartaction.base.view.base.n r4 = new com.tplink.apps.feature.smart.smartaction.base.view.base.n
            r4.<init>(r0)
            r3.r(r4)
            int r3 = com.tplink.apps.design.c.k.common_time_hour
            java.lang.String r3 = r0.getString(r3)
            r1.setHourRightText(r3)
            int r3 = com.tplink.apps.design.c.k.common_time_minute
            java.lang.String r3 = r0.getString(r3)
            r1.setMinuteRightText(r3)
            android.content.Context r1 = r0.requireContext()
            boolean r1 = com.tplink.design.util.accessibility.g.q(r1)
            if (r1 == 0) goto L_0x0075
            T r1 = r0.Y
            p9.v r1 = (p9.v) r1
            androidx.core.widget.NestedScrollView r1 = r1.getRoot()
            java.lang.String r2 = r0.V3(r2)
            r1.announceForAccessibility(r2)
        L_0x0075:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment.m4(com.tplink.design.picker.TPTimePeriodPickerView, com.zyyoona7.wheel.WheelView, com.zyyoona7.wheel.adapter.a, int):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String n4() {
        return V3(((v) this.Y).f51550d.getItemContentDescription());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void o4(com.tplink.design.picker.TPTimePeriodPickerView r1, com.zyyoona7.wheel.WheelView r2, com.zyyoona7.wheel.adapter.a r3, int r4) {
        /*
            r0 = this;
            int r2 = r2.getSelectedPosition()
            if (r2 != 0) goto L_0x000b
            r2 = 0
        L_0x0007:
            r1.setHourWheelSelectPosition(r2)
            goto L_0x0013
        L_0x000b:
            int r2 = r1.getHourWheelSelectPosition()
            if (r2 != 0) goto L_0x0013
            r2 = 1
            goto L_0x0007
        L_0x0013:
            java.lang.String r2 = r1.getHourSelectedItem()
            java.lang.String r3 = r1.getMinuteSelectedItem()
            java.lang.String r2 = r0.N3(r2, r3)
            T r3 = r0.Y
            p9.v r3 = (p9.v) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f51550d
            r3.setContentText((java.lang.String) r2)
            T r3 = r0.Y
            p9.v r3 = (p9.v) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f51550d
            com.tplink.design.util.accessibility.d r3 = com.tplink.design.util.accessibility.g.g(r3)
            com.tplink.apps.feature.smart.smartaction.base.view.base.r r4 = new com.tplink.apps.feature.smart.smartaction.base.view.base.r
            r4.<init>(r0)
            r3.r(r4)
            int r3 = com.tplink.apps.design.c.k.common_time_hour
            java.lang.String r3 = r0.getString(r3)
            r1.setHourRightText(r3)
            int r3 = com.tplink.apps.design.c.k.common_time_minute
            java.lang.String r3 = r0.getString(r3)
            r1.setMinuteRightText(r3)
            android.content.Context r1 = r0.requireContext()
            boolean r1 = com.tplink.design.util.accessibility.g.q(r1)
            if (r1 == 0) goto L_0x0065
            T r1 = r0.Y
            p9.v r1 = (p9.v) r1
            androidx.core.widget.NestedScrollView r1 = r1.getRoot()
            java.lang.String r2 = r0.V3(r2)
            r1.announceForAccessibility(r2)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment.o4(com.tplink.design.picker.TPTimePeriodPickerView, com.zyyoona7.wheel.WheelView, com.zyyoona7.wheel.adapter.a, int):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String p4() {
        return V3(((v) this.Y).f51550d.getItemContentDescription());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q4() {
        return V3(((v) this.Y).f51557k.getItemContentDescription());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void r4(com.tplink.design.picker.TPTimePeriodPickerView r1, com.zyyoona7.wheel.WheelView r2, com.zyyoona7.wheel.adapter.a r3, int r4) {
        /*
            r0 = this;
            int r2 = r2.getSelectedPosition()
            if (r2 != 0) goto L_0x000b
            r2 = 0
        L_0x0007:
            r1.setMinuteWheelSelectPosition(r2)
            goto L_0x0023
        L_0x000b:
            int r2 = r1.getMinuteWheelSelectPosition()
            r3 = 1
            if (r2 != 0) goto L_0x0015
            r1.setMinuteWheelSelectPosition(r3)
        L_0x0015:
            int r2 = r1.getHourWheelSelectPosition()
            if (r2 != r3) goto L_0x0023
            int r2 = r1.getMinuteWheelSelectPosition()
            if (r2 != r3) goto L_0x0023
            r2 = 2
            goto L_0x0007
        L_0x0023:
            java.lang.String r2 = r1.getHourSelectedItem()
            java.lang.String r3 = r1.getMinuteSelectedItem()
            java.lang.String r2 = r0.O3(r2, r3)
            T r3 = r0.Y
            p9.v r3 = (p9.v) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f51557k
            r3.setContentText((java.lang.String) r2)
            T r3 = r0.Y
            p9.v r3 = (p9.v) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f51557k
            com.tplink.design.util.accessibility.d r3 = com.tplink.design.util.accessibility.g.g(r3)
            com.tplink.apps.feature.smart.smartaction.base.view.base.h r4 = new com.tplink.apps.feature.smart.smartaction.base.view.base.h
            r4.<init>(r0)
            r3.r(r4)
            int r3 = com.tplink.apps.design.c.k.common_time_hour
            java.lang.String r3 = r0.getString(r3)
            r1.setHourRightText(r3)
            int r3 = com.tplink.apps.design.c.k.common_time_minute
            java.lang.String r3 = r0.getString(r3)
            r1.setMinuteRightText(r3)
            android.content.Context r1 = r0.requireContext()
            boolean r1 = com.tplink.design.util.accessibility.g.q(r1)
            if (r1 == 0) goto L_0x0075
            T r1 = r0.Y
            p9.v r1 = (p9.v) r1
            androidx.core.widget.NestedScrollView r1 = r1.getRoot()
            java.lang.String r2 = r0.V3(r2)
            r1.announceForAccessibility(r2)
        L_0x0075:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment.r4(com.tplink.design.picker.TPTimePeriodPickerView, com.zyyoona7.wheel.WheelView, com.zyyoona7.wheel.adapter.a, int):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String s4() {
        return V3(((v) this.Y).f51557k.getItemContentDescription());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void t4(com.tplink.design.picker.TPTimePeriodPickerView r1, com.zyyoona7.wheel.WheelView r2, com.zyyoona7.wheel.adapter.a r3, int r4) {
        /*
            r0 = this;
            int r2 = r2.getSelectedPosition()
            if (r2 != 0) goto L_0x000b
            r2 = 0
        L_0x0007:
            r1.setHourWheelSelectPosition(r2)
            goto L_0x0013
        L_0x000b:
            int r2 = r1.getHourWheelSelectPosition()
            if (r2 != 0) goto L_0x0013
            r2 = 1
            goto L_0x0007
        L_0x0013:
            java.lang.String r2 = r1.getHourSelectedItem()
            java.lang.String r3 = r1.getMinuteSelectedItem()
            java.lang.String r2 = r0.O3(r2, r3)
            T r3 = r0.Y
            p9.v r3 = (p9.v) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f51557k
            r3.setContentText((java.lang.String) r2)
            T r3 = r0.Y
            p9.v r3 = (p9.v) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f51557k
            com.tplink.design.util.accessibility.d r3 = com.tplink.design.util.accessibility.g.g(r3)
            com.tplink.apps.feature.smart.smartaction.base.view.base.j r4 = new com.tplink.apps.feature.smart.smartaction.base.view.base.j
            r4.<init>(r0)
            r3.r(r4)
            int r3 = com.tplink.apps.design.c.k.common_time_hour
            java.lang.String r3 = r0.getString(r3)
            r1.setHourRightText(r3)
            int r3 = com.tplink.apps.design.c.k.common_time_minute
            java.lang.String r3 = r0.getString(r3)
            r1.setMinuteRightText(r3)
            android.content.Context r1 = r0.requireContext()
            boolean r1 = com.tplink.design.util.accessibility.g.q(r1)
            if (r1 == 0) goto L_0x0065
            T r1 = r0.Y
            p9.v r1 = (p9.v) r1
            androidx.core.widget.NestedScrollView r1 = r1.getRoot()
            java.lang.String r2 = r0.V3(r2)
            r1.announceForAccessibility(r2)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment.t4(com.tplink.design.picker.TPTimePeriodPickerView, com.zyyoona7.wheel.WheelView, com.zyyoona7.wheel.adapter.a, int):void");
    }

    private TempSmartBean w4() {
        ShortcutActionBean actionBean = S3().getActionBean();
        actionBean.setAction_name(this.E3.k(getContext(), actionBean));
        actionBean.setSubcategory(b.f(this.f42511w3.getActionBean().getIot_client_list()));
        boolean z10 = true;
        actionBean.setDuration_switch(this.f42512x2 > 0);
        actionBean.setDuration_time(this.f42512x2);
        if (this.f42513y2 <= 0) {
            z10 = false;
        }
        actionBean.setDelay_switch(z10);
        actionBean.setDelay_time(this.f42513y2);
        return new TempSmartBean(S3().getKey(), actionBean);
    }

    private void x4() {
        int i10;
        TextView textView;
        if (d4()) {
            textView = ((v) this.Y).f51549c;
            i10 = c.f.mp_iot_smart_action_setting_shortcut_delay_off;
        } else {
            textView = ((v) this.Y).f51549c;
            i10 = c.f.mp_iot_smart_action_setting_automation_delay_off;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: protected */
    public final void A4() {
        String str;
        if (d4()) {
            str = String.format(getString(c.f.mp_iot_smart_action_setting_shortcut_duration_always_on), new Object[]{U3(true), U3(true)});
        } else {
            str = String.format(getString(c.f.mp_iot_smart_action_setting_automation_duration_always_on), new Object[]{U3(true), U3(true)});
        }
        ((v) this.Y).f51556j.setText(str);
    }

    /* access modifiers changed from: protected */
    public abstract void D4();

    /* access modifiers changed from: protected */
    public void F4() {
        if (this.E3.H()) {
            l3(((v) this.Y).getRoot());
            return;
        }
        ((v) this.Y).f51557k.getItemViewHelper().R(true);
        ((v) this.Y).f51558l.setVisibility(0);
        ((v) this.Y).f51560n.setVisibility(8);
        TPTimePeriodPickerView tPTimePeriodPickerView = ((v) this.Y).f51558l;
        for (int i10 = 0; i10 < tPTimePeriodPickerView.getChildCount(); i10++) {
            View childAt = tPTimePeriodPickerView.getChildAt(i10);
            if (childAt instanceof WheelView) {
                childAt.setFocusable(true);
                childAt.setAccessibilityLiveRegion(0);
            }
        }
        tPTimePeriodPickerView.setHourWheelOnSelectListener(new k(this, tPTimePeriodPickerView));
        tPTimePeriodPickerView.setMinuteWheelOnSelectListener(new l(this, tPTimePeriodPickerView));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        Q3();
        a4();
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: L3 */
    public v G2(@NonNull View view, @Nullable Bundle bundle) {
        return v.a(view);
    }

    /* access modifiers changed from: protected */
    public abstract void M3(View view);

    /* access modifiers changed from: protected */
    public abstract int P3();

    /* access modifiers changed from: protected */
    public abstract void Q3();

    /* access modifiers changed from: protected */
    public abstract TempSmartBean S3();

    /* access modifiers changed from: protected */
    public final String T3(int i10, int i11) {
        if (d4()) {
            return String.format(getString(c.f.mp_iot_smart_action_setting_shortcut_duration_limit), new Object[]{U3(true), U3(false), W3(i10, i11)});
        }
        return String.format(getString(c.f.mp_iot_smart_action_setting_automation_duration_limit), new Object[]{U3(true), U3(false), W3(i10, i11)});
    }

    /* access modifiers changed from: protected */
    public void X3() {
        ((v) this.Y).f51553g.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void Y3(boolean z10) {
        int i10 = 8;
        ((v) this.Y).f51555i.setVisibility(z10 ? 8 : 0);
        TextView textView = ((v) this.Y).f51556j;
        if (!z10) {
            i10 = 0;
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public void Z3() {
        y4();
        z4();
        ((v) this.Y).f51559m.setVisibility(this.E3.H() ? 0 : 8);
        ((v) this.Y).f51554h.setOnClickListener(new s(this));
        ((v) this.Y).f51557k.setOnClickListener(new t(this));
        ((v) this.Y).f51550d.setOnClickListener(new u(this));
    }

    /* access modifiers changed from: protected */
    public abstract boolean e4();

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @CallSuper
    @MainThread
    public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @CallSuper
    public /* bridge */ /* synthetic */ void onAttach(Context context) {
        super.onAttach(context);
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.E3 = (SmartActionViewModel) new w0(getParentFragment()).a(SmartActionViewModel.class);
        D4();
        b4();
    }

    /* access modifiers changed from: protected */
    public boolean u4() {
        if (!this.E3.H()) {
            return true;
        }
        l3(((v) this.Y).getRoot());
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean v4() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void y4() {
        if (this.f42511w3.getActionBean().getIot_client_list().size() == 1) {
            String name = this.f42511w3.getActionBean().getIot_client_list().get(0).getName();
            if (name == null || name.isEmpty()) {
                name = this.f42511w3.getActionBean().getAction_name();
            }
            ((v) this.Y).f51554h.setContentText(name);
        } else if (this.f42511w3.getActionBean().getIot_client_list().size() > 1) {
            ((v) this.Y).f51554h.setContentText(String.valueOf(this.f42511w3.getActionBean().getIot_client_list().size()));
        }
    }

    /* access modifiers changed from: protected */
    public void z4() {
        this.f42512x2 = this.f42511w3.getActionBean().getDuration_time();
        this.f42513y2 = this.f42511w3.getActionBean().getDelay_time();
        if (this.f42512x2 > 0) {
            ((v) this.Y).f51557k.setContentText(C4(true));
            g.g(((v) this.Y).f51557k).r(new v(this));
        } else {
            A4();
        }
        if (this.f42513y2 > 0) {
            ((v) this.Y).f51550d.setContentText(C4(false));
            g.g(((v) this.Y).f51550d).r(new i(this));
            return;
        }
        x4();
    }
}
