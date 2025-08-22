package com.tplink.tpm5.component.more.firewall_ipv6.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;

public final /* synthetic */ class b0 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirewallRulesActivity f62842a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirewallBean f62843b;

    public /* synthetic */ b0(FirewallRulesActivity firewallRulesActivity, FirewallBean firewallBean) {
        this.f62842a = firewallRulesActivity;
        this.f62843b = firewallBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f62842a.F2(this.f62843b, adapterView, view, i10, j10);
    }
}
