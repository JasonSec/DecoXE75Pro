package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b7.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartTriggerBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt;
import com.tplink.apps.feature.smart.smartaction.trigger.bean.SmartTriggerTimeBean;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import p9.g0;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class SmartTriggerTimeSettingFragment extends k<g0> implements CompoundButton.OnCheckedChangeListener {
    private static final int P9 = (Build.VERSION.SDK_INT >= 26 ? 4 : 1);
    private static final int S7 = 4;

    /* renamed from: cc  reason: collision with root package name */
    private static final int f42849cc = 1;

    /* renamed from: sa  reason: collision with root package name */
    private static final int f42850sa = 7;
    private int G5 = -1;
    private String G6;
    private int M4 = -1;
    private int M5 = 127;
    private c P7;
    private int S4 = -1;

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002f, code lost:
        if (r5.M4 != -1) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001a, code lost:
        if (r5.G5 != -1) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void O3() {
        /*
            r5 = this;
            java.lang.String r0 = r5.G6
            if (r0 == 0) goto L_0x0038
            int r1 = r5.M5
            if (r1 != 0) goto L_0x0009
            goto L_0x0038
        L_0x0009:
            java.lang.String r1 = "period"
            boolean r0 = r1.equals(r0)
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 == 0) goto L_0x0023
            int r0 = r5.S4
            if (r0 == r3) goto L_0x001d
            int r0 = r5.G5
            if (r0 == r3) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r1 = r2
        L_0x001e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            goto L_0x0034
        L_0x0023:
            java.lang.String r0 = "certain_time"
            java.lang.String r4 = r5.G6
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x0032
            int r0 = r5.M4
            if (r0 == r3) goto L_0x001d
            goto L_0x001e
        L_0x0032:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
        L_0x0034:
            r5.h2(r0)
            return
        L_0x0038:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.h2(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerTimeSettingFragment.O3():void");
    }

    private String P3(Context context, int i10) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        Locale locale = context.getResources().getConfiguration().locale;
        instance.set(7, e4(i10));
        String displayName = instance.getDisplayName(7, P9, locale);
        return displayName == null ? "" : displayName;
    }

    private void Q3(MaterialTimePicker materialTimePicker) {
        int y02 = (materialTimePicker.y0() * 60 * 60) + (materialTimePicker.A0() * 60);
        this.G5 = y02;
        if (y02 == this.S4) {
            int i10 = y02 + 60;
            this.G5 = i10;
            int i11 = i10 / 3600;
            ((g0) this.Y).f51433h.setContentText(S3(i11, (i10 / 60) - (i11 * 60)));
            return;
        }
        ((g0) this.Y).f51433h.setContentText(T3(materialTimePicker.y0(), materialTimePicker.A0(), this.G5 < this.S4));
    }

    private void R3(MaterialTimePicker materialTimePicker) {
        int y02 = (materialTimePicker.y0() * 60 * 60) + (materialTimePicker.A0() * 60);
        this.S4 = y02;
        if (y02 == this.G5) {
            if (y02 == 0) {
                this.S4 = 86340;
            } else {
                this.S4 = y02 - 60;
            }
            int i10 = this.S4;
            int i11 = i10 / 3600;
            ((g0) this.Y).f51432g.setContentText(S3(i11, (i10 / 60) - (i11 * 60)));
            return;
        }
        ((g0) this.Y).f51432g.setContentText(S3(materialTimePicker.y0(), materialTimePicker.A0()));
        int i12 = this.G5;
        if (i12 != -1) {
            int i13 = i12 / 3600;
            ((g0) this.Y).f51433h.setContentText(T3(i13, (i12 / 60) - (i13 * 60), i12 < this.S4));
        }
    }

    private String S3(int i10, int i11) {
        return T3(i10, i11, false);
    }

    private String T3(int i10, int i11, boolean z10) {
        String str;
        String str2;
        String string = getString(c.k.common_unit_am);
        if (i10 >= 12) {
            i10 -= 12;
            string = getString(c.k.common_unit_pm);
        }
        if (i10 < 10) {
            str = "0" + i10;
        } else {
            str = Integer.toString(i10);
        }
        if (i11 < 10) {
            str2 = "0" + i11;
        } else {
            str2 = Integer.toString(i11);
        }
        String str3 = str + ":" + str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + string;
        String str4 = "(" + getString(c.f.mp_iot_led_next_day) + ")";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        if (z10) {
            sb2.append(str4);
        }
        return sb2.toString();
    }

    private void U3() {
        SmartTriggerTimeBean timeBean = this.f42527b2.getTimeBean();
        g4();
        boolean z10 = false;
        ((g0) this.Y).f51430e.setVisibility(this.f42528i2.y() ? 0 : 8);
        String taskMode = timeBean.getTaskMode();
        taskMode.hashCode();
        if (taskMode.equals("period")) {
            int fromTime = timeBean.getFromTime();
            this.S4 = fromTime;
            int i10 = fromTime / 3600;
            ((g0) this.Y).f51432g.setContentText(S3(i10, (fromTime / 60) - (i10 * 60)));
            int toTime = timeBean.getToTime();
            this.G5 = toTime;
            int i11 = toTime / 3600;
            int i12 = (toTime / 60) - (i11 * 60);
            TPTwoLineItemView tPTwoLineItemView = ((g0) this.Y).f51433h;
            if (this.S4 > toTime) {
                z10 = true;
            }
            tPTwoLineItemView.setContentText(T3(i11, i12, z10));
        } else if (taskMode.equals("certain_time")) {
            int fromTime2 = timeBean.getFromTime();
            this.M4 = fromTime2;
            int i13 = fromTime2 / 3600;
            ((g0) this.Y).f51428c.setContentText(S3(i13, (fromTime2 / 60) - (i13 * 60)));
        }
        int repeatTime = timeBean.getRepeatTime();
        this.M5 = repeatTime;
        j4(repeatTime);
        O3();
    }

    private void V3() {
        ((g0) this.Y).f51439n.f51526c.setText(P3(requireContext(), 1));
        ((g0) this.Y).f51439n.f51530g.setText(P3(requireContext(), 2));
        ((g0) this.Y).f51439n.f51531h.setText(P3(requireContext(), 3));
        ((g0) this.Y).f51439n.f51529f.setText(P3(requireContext(), 4));
        ((g0) this.Y).f51439n.f51525b.setText(P3(requireContext(), 5));
        ((g0) this.Y).f51439n.f51527d.setText(P3(requireContext(), 6));
        ((g0) this.Y).f51439n.f51528e.setText(P3(requireContext(), 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        if (!this.P7.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerTimeSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f42528i2.y()) {
                l3(((g0) this.Y).getRoot());
                return;
            }
            this.G6 = "certain_time";
            ((g0) this.Y).f51435j.setActionChecked(true);
            if (((g0) this.Y).f51436k.getItemViewHelper().p()) {
                ((g0) this.Y).f51436k.setActionChecked(false);
            }
            h4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        if (!this.P7.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerTimeSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f42528i2.y()) {
                l3(((g0) this.Y).getRoot());
                return;
            }
            this.G6 = "period";
            ((g0) this.Y).f51436k.setActionChecked(true);
            if (((g0) this.Y).f51435j.getItemViewHelper().p()) {
                ((g0) this.Y).f51435j.setActionChecked(false);
            }
            h4(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        if (!this.P7.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerTimeSettingFragment", "lambda$initView$2", new Object[]{view}))) {
            i4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        if (!this.P7.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerTimeSettingFragment", "lambda$initView$3", new Object[]{view}))) {
            i4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        if (!this.P7.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerTimeSettingFragment", "lambda$initView$4", new Object[]{view}))) {
            i4(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(Boolean bool) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(boolean z10, MaterialTimePicker materialTimePicker, View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        if (!this.P7.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerTimeSettingFragment", "lambda$showTimePiker$5", new Object[]{view}))) {
            if ("certain_time".equals(this.G6)) {
                if (z10) {
                    this.M4 = (materialTimePicker.y0() * 60 * 60) + (materialTimePicker.A0() * 60);
                    ((g0) this.Y).f51428c.setContentText(S3(materialTimePicker.y0(), materialTimePicker.A0()));
                }
            } else if ("period".equals(this.G6)) {
                if (z10) {
                    R3(materialTimePicker);
                } else {
                    Q3(materialTimePicker);
                }
            }
            O3();
        }
    }

    public static SmartTriggerTimeSettingFragment d4(String str, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartTriggerBaseSettingFragment.f42523v2, str);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartTriggerTimeSettingFragment smartTriggerTimeSettingFragment = new SmartTriggerTimeSettingFragment();
        smartTriggerTimeSettingFragment.setArguments(bundle);
        return smartTriggerTimeSettingFragment;
    }

    private int e4(int i10) {
        int i11 = i10 + 1;
        return i11 > 7 ? i11 - 7 : i11;
    }

    private void f4(int i10, boolean z10) {
        CheckBox checkBox;
        switch (i10) {
            case 0:
                checkBox = ((g0) this.Y).f51439n.f51528e;
                break;
            case 1:
                checkBox = ((g0) this.Y).f51439n.f51526c;
                break;
            case 2:
                checkBox = ((g0) this.Y).f51439n.f51530g;
                break;
            case 3:
                checkBox = ((g0) this.Y).f51439n.f51531h;
                break;
            case 4:
                checkBox = ((g0) this.Y).f51439n.f51529f;
                break;
            case 5:
                checkBox = ((g0) this.Y).f51439n.f51525b;
                break;
            case 6:
                checkBox = ((g0) this.Y).f51439n.f51527d;
                break;
            default:
                return;
        }
        checkBox.setChecked(z10);
    }

    private void g4() {
        String taskMode = this.f42527b2.getTimeBean().getTaskMode();
        this.G6 = taskMode;
        boolean equals = "certain_time".equals(taskMode);
        h4(equals);
        ((g0) this.Y).f51435j.setActionChecked(equals);
        ((g0) this.Y).f51436k.setActionChecked(!equals);
    }

    private void h4(boolean z10) {
        int i10 = 8;
        ((g0) this.Y).f51427b.setVisibility(z10 ? 0 : 8);
        TPConstraintCardView tPConstraintCardView = ((g0) this.Y).f51431f;
        if (!z10) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        ((g0) this.Y).f51434i.setVisibility(0);
        ((g0) this.Y).f51439n.getRoot().setVisibility(0);
        ((g0) this.Y).f51429d.setVisibility(0);
        O3();
    }

    private void i4(boolean z10) {
        int i10;
        if (this.f42528i2.y()) {
            l3(((g0) this.Y).getRoot());
            return;
        }
        int R = b.R(new Timestamp(System.currentTimeMillis()));
        int X = b.X(new Timestamp(System.currentTimeMillis()));
        if (!"certain_time".equals(this.G6) ? !(!"period".equals(this.G6) || ((!z10 || (i10 = this.S4) <= -1) && (z10 || (i10 = this.G5) <= -1))) : !(!z10 || (i10 = this.M4) <= -1)) {
            R = i10 / 3600;
            X = (i10 / 60) % 60;
        }
        MaterialTimePicker j10 = new MaterialTimePicker.d().s(0).k(R).m(X).j();
        j10.show(getChildFragmentManager(), "MaterialTimePicker");
        j10.w0(new e2(this, z10, j10));
    }

    private void j4(int i10) {
        for (int i11 = 0; i11 <= 6; i11++) {
            boolean z10 = true;
            if (((1 << i11) & i10) <= 0) {
                z10 = false;
            }
            f4(i11, z10);
        }
        ((g0) this.Y).f51429d.setText(com.tplink.apps.feature.smart.smartaction.utils.b.q(requireContext(), i10));
    }

    /* access modifiers changed from: protected */
    public void B3() {
        this.f42528i2.o().j(this, new d2(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: N3 */
    public g0 G2(@NonNull View view, @Nullable Bundle bundle) {
        return g0.a(view);
    }

    public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        int i10;
        if (!compoundButton.isPressed()) {
            return;
        }
        if (this.f42528i2.y()) {
            compoundButton.toggle();
            l3(((g0) this.Y).getRoot());
            return;
        }
        int intValue = ((Integer) compoundButton.getTag()).intValue();
        if (z10) {
            i10 = (1 << intValue) | this.M5;
        } else {
            i10 = (127 - (1 << intValue)) & this.M5;
        }
        this.M5 = i10;
        ((g0) this.Y).f51429d.setText(com.tplink.apps.feature.smart.smartaction.utils.b.q(requireContext(), this.M5));
        O3();
    }

    /* access modifiers changed from: protected */
    public int t3() {
        return c.d.mp_iot_sheet_smart_trigger_time_setting;
    }

    /* access modifiers changed from: protected */
    public void u3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                this.f42527b2 = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
            }
            if (getArguments().containsKey(SmartTriggerBaseSettingFragment.f42523v2)) {
                this.V1 = getArguments().getString(SmartTriggerBaseSettingFragment.f42523v2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public TempSmartBean v3() {
        SmartTriggerTimeBean timeBean = this.f42527b2.setTimeBean(new SmartTriggerTimeBean(this.G6, this.S4, this.G5, this.M5));
        String str = this.G6;
        str.hashCode();
        if (str.equals("period")) {
            String string = getString(c.f.mp_iot_m6_automation_add_new_task_time_from, com.tplink.apps.feature.smart.smartaction.utils.b.p(this.S4), com.tplink.apps.feature.smart.smartaction.utils.b.p(this.G5));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            String string2 = getString(c.f.mp_iot_m6_automation_add_new_task_time_next_day);
            if (this.S4 > this.G5) {
                sb2.append(string2);
            }
            timeBean.setTriggerName(sb2.toString());
        } else if (str.equals("certain_time")) {
            timeBean.setTriggerName(getString(c.f.mp_iot_m6_automation_add_new_task_time_at, com.tplink.apps.feature.smart.smartaction.utils.b.p(this.M4)));
            timeBean.setFromTime(this.M4);
        }
        timeBean.setRepeatWeek(com.tplink.apps.feature.smart.smartaction.utils.b.q(getContext(), this.M5));
        this.f42527b2.setTimeBean(timeBean);
        return this.f42527b2;
    }

    /* access modifiers changed from: protected */
    public void y3(View view) {
        this.Y = g0.a(view);
        h2(Boolean.FALSE);
        V3();
        ((g0) this.Y).f51435j.getActionRadio().setClickable(false);
        ((g0) this.Y).f51435j.setOnClickListener(new y1(this));
        ((g0) this.Y).f51436k.getActionRadio().setClickable(false);
        ((g0) this.Y).f51436k.setOnClickListener(new z1(this));
        ((g0) this.Y).f51428c.setOnClickListener(new a2(this));
        ((g0) this.Y).f51432g.setOnClickListener(new b2(this));
        ((g0) this.Y).f51433h.setOnClickListener(new c2(this));
        ((g0) this.Y).f51439n.f51526c.setTag(1);
        ((g0) this.Y).f51439n.f51530g.setTag(2);
        ((g0) this.Y).f51439n.f51531h.setTag(3);
        ((g0) this.Y).f51439n.f51529f.setTag(4);
        ((g0) this.Y).f51439n.f51525b.setTag(5);
        ((g0) this.Y).f51439n.f51527d.setTag(6);
        ((g0) this.Y).f51439n.f51528e.setTag(0);
        ((g0) this.Y).f51439n.f51526c.setOnCheckedChangeListener(this);
        ((g0) this.Y).f51439n.f51530g.setOnCheckedChangeListener(this);
        ((g0) this.Y).f51439n.f51531h.setOnCheckedChangeListener(this);
        ((g0) this.Y).f51439n.f51529f.setOnCheckedChangeListener(this);
        ((g0) this.Y).f51439n.f51525b.setOnCheckedChangeListener(this);
        ((g0) this.Y).f51439n.f51527d.setOnCheckedChangeListener(this);
        ((g0) this.Y).f51439n.f51528e.setOnCheckedChangeListener(this);
        if (!z3()) {
            U3();
        } else {
            j4(this.M5);
        }
        IoTSmartActionExtensionsKt.i(((g0) this.Y).f51439n, requireContext());
    }
}
