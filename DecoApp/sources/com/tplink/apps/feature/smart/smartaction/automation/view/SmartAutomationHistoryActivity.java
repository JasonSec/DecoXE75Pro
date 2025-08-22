package com.tplink.apps.feature.smart.smartaction.automation.view;

import androidx.lifecycle.w0;
import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryListBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.automation.viewmodel.SmartAutomationViewModel;
import com.tplink.apps.feature.smart.smartaction.base.bean.BaseHistoryBean;
import com.tplink.apps.feature.smart.smartaction.c;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;

@AndroidEntryPoint
public class SmartAutomationHistoryActivity extends a {

    /* renamed from: i1  reason: collision with root package name */
    private SmartAutomationViewModel f42368i1;

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(AutomationHistoryListBean automationHistoryListBean) {
        if (automationHistoryListBean != null) {
            I2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            G2();
        }
    }

    private BaseHistoryBean N2(AutomationHistoryBean automationHistoryBean) {
        BaseHistoryBean baseHistoryBean = new BaseHistoryBean();
        if (automationHistoryBean != null) {
            baseHistoryBean.setHistory_id(automationHistoryBean.getHistoryId());
            baseHistoryBean.setName(this.f42368i1.c0(automationHistoryBean));
            baseHistoryBean.setTime(automationHistoryBean.getTaskTime());
            baseHistoryBean.setIs_success(automationHistoryBean.isSuccess());
            baseHistoryBean.setError_list(C2(automationHistoryBean.getErrorList()));
        }
        return baseHistoryBean;
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return "ScreenAutomationHistory";
    }

    /* access modifiers changed from: protected */
    public void E2() {
        SmartAutomationViewModel smartAutomationViewModel = (SmartAutomationViewModel) new w0(this).a(SmartAutomationViewModel.class);
        this.f42368i1 = smartAutomationViewModel;
        smartAutomationViewModel.w().j(this, new g(this));
        this.f42368i1.E().j(this, new h(this));
    }

    /* access modifiers changed from: protected */
    public void q2() {
        this.f42368i1.d0(true, (List<AutomationHistoryBean>) null);
    }

    /* access modifiers changed from: protected */
    public int r2() {
        return c.f.mp_iot_smart_automation_clear_history_message;
    }

    /* access modifiers changed from: protected */
    public void s2() {
        this.f42368i1.u();
    }

    /* access modifiers changed from: protected */
    public List<BaseHistoryBean> t2() {
        ArrayList arrayList = new ArrayList();
        List<AutomationHistoryBean> v10 = this.f42368i1.v();
        if (v10 != null && !v10.isEmpty()) {
            for (AutomationHistoryBean next : v10) {
                if (next != null) {
                    arrayList.add(N2(next));
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public int u2() {
        return c.f.mp_iot_m6_automation_history_empty;
    }

    /* access modifiers changed from: protected */
    public int v2() {
        return c.k.common_history;
    }
}
