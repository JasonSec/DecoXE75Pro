package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSecurityDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.security.TriggerSecurityFunction;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartTriggerBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import dagger.hilt.android.AndroidEntryPoint;
import p9.e0;

@AndroidEntryPoint
public class SmartTriggerSecuritySettingFragment extends h<e0> {
    /* access modifiers changed from: private */
    public /* synthetic */ void I3(Boolean bool) {
        dismiss();
    }

    public static SmartTriggerSecuritySettingFragment J3(String str, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartTriggerBaseSettingFragment.f42523v2, str);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartTriggerSecuritySettingFragment smartTriggerSecuritySettingFragment = new SmartTriggerSecuritySettingFragment();
        smartTriggerSecuritySettingFragment.setArguments(bundle);
        return smartTriggerSecuritySettingFragment;
    }

    private void K3(TriggerSecurityDetailBean triggerSecurityDetailBean) {
        TriggerSecurityFunction triggerSecurityFunction = new TriggerSecurityFunction();
        triggerSecurityFunction.setSecurity_type("all");
        triggerSecurityDetailBean.setTriggerSecurityFunction(triggerSecurityFunction);
    }

    /* access modifiers changed from: protected */
    public void B3() {
        this.f42528i2.o().j(this, new h1(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: H3 */
    public e0 G2(@NonNull View view, @Nullable Bundle bundle) {
        return e0.a(view);
    }

    /* access modifiers changed from: protected */
    public int t3() {
        return c.d.mp_iot_sheet_smart_trigger_security_setting;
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
        TriggerSecurityDetailBean triggerSecurityDetailBean = new TriggerSecurityDetailBean();
        K3(triggerSecurityDetailBean);
        this.f42527b2.getTriggerBean().setDetail(triggerSecurityDetailBean);
        this.f42527b2.getTriggerBean().setTrigger_name(getString(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_security_title));
        return this.f42527b2;
    }

    /* access modifiers changed from: protected */
    public void y3(View view) {
    }
}
