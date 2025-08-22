package com.tplink.tpm5.component.network.message.adapter;

import android.widget.CompoundButton;
import com.tplink.design.extentions.b;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;

public final /* synthetic */ class d0 implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0 f74067a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AutomationTaskBean f74068b;

    public /* synthetic */ d0(e0 e0Var, AutomationTaskBean automationTaskBean) {
        this.f74067a = e0Var;
        this.f74068b = automationTaskBean;
    }

    public final void j(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.f74067a.f(this.f74068b, compoundButton, z10, z11);
    }
}
