package com.tplink.tpm5.component.more.voip.callforwarding.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean;

public final /* synthetic */ class d implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallForwardingActivity f68652a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RuleBean f68653b;

    public /* synthetic */ d(CallForwardingActivity callForwardingActivity, RuleBean ruleBean) {
        this.f68652a = callForwardingActivity;
        this.f68653b = ruleBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f68652a.C2(this.f68653b, adapterView, view, i10, j10);
    }
}
