package com.tplink.tpm5.component.more.firewall_ipv6.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;

public final /* synthetic */ class f0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirewallRulesActivity f62851a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirewallBean f62852b;

    public /* synthetic */ f0(FirewallRulesActivity firewallRulesActivity, FirewallBean firewallBean) {
        this.f62851a = firewallRulesActivity;
        this.f62852b = firewallBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f62851a.E2(this.f62852b, dialogInterface, i10);
    }
}
