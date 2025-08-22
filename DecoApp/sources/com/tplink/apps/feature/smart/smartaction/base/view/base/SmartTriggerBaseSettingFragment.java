package com.tplink.apps.feature.smart.smartaction.base.view.base;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.SmartTriggerViewModel;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import t1.c;

public abstract class SmartTriggerBaseSettingFragment<T extends c> extends BaseMvvmModalSheet<T> {
    public static final String O2 = "or";

    /* renamed from: v2  reason: collision with root package name */
    public static final String f42523v2 = "trigger_setting_mode";

    /* renamed from: w2  reason: collision with root package name */
    public static final String f42524w2 = "trigger_mode_create";

    /* renamed from: x2  reason: collision with root package name */
    public static final String f42525x2 = "trigger_mode_edit";

    /* renamed from: y2  reason: collision with root package name */
    public static final String f42526y2 = "and";
    protected String V1;

    /* renamed from: b2  reason: collision with root package name */
    protected TempSmartBean f42527b2;

    /* renamed from: i2  reason: collision with root package name */
    protected SmartTriggerViewModel f42528i2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3() {
        if (this.f42528i2.y()) {
            l3(this.Y.getRoot());
            return;
        }
        this.f42528i2.K(w3());
        this.f42528i2.I();
    }

    private TempSmartBean w3() {
        TempSmartBean v32 = v3();
        if (v32.getTimeBean() != null) {
            return v32;
        }
        AutomationTriggerBean triggerBean = v32.getTriggerBean();
        triggerBean.setTrigger_type(b.j(triggerBean.getIot_client_list()));
        triggerBean.setTrigger_name(this.f42528i2.v(getContext(), triggerBean));
        v32.setTriggerBean(triggerBean);
        return v32;
    }

    private void x3() {
        U1(Boolean.FALSE);
        C2(Integer.valueOf(z3() ? c.f.mp_iot_m6_automation_add_new_task_add_trigger : c.f.mp_iot_smart_trigger_setting_title_edit));
        u2(Integer.valueOf(z3() ? c.f.mp_svg_nav_arrow_start : c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(z3() ? c.k.talkback_back : c.f.mp_iot_talkback_close));
        o2(Integer.valueOf(c.k.common_done));
        m2(new h0(this));
        S1(Integer.valueOf(t3()));
    }

    /* access modifiers changed from: protected */
    public abstract void B3();

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        u3();
        x3();
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f42528i2 = (SmartTriggerViewModel) new w0(getParentFragment()).a(SmartTriggerViewModel.class);
        B3();
        y3(this.Y.getRoot());
    }

    /* access modifiers changed from: protected */
    public abstract int t3();

    /* access modifiers changed from: protected */
    public abstract void u3();

    /* access modifiers changed from: protected */
    public abstract TempSmartBean v3();

    /* access modifiers changed from: protected */
    public abstract void y3(View view);

    /* access modifiers changed from: protected */
    public boolean z3() {
        return f42524w2.equals(this.V1);
    }
}
