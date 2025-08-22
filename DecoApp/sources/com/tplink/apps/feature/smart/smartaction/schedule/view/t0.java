package com.tplink.apps.feature.smart.smartaction.schedule.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;

public final /* synthetic */ class t0 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartScheduleListActivity f42662a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AutomationTaskBean f42663b;

    public /* synthetic */ t0(SmartScheduleListActivity smartScheduleListActivity, AutomationTaskBean automationTaskBean) {
        this.f42662a = smartScheduleListActivity;
        this.f42663b = automationTaskBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f42662a.z2(this.f42663b, adapterView, view, i10, j10);
    }
}
