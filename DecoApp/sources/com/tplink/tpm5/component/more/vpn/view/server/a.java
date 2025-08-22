package com.tplink.tpm5.component.more.vpn.view.server;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean;

public final /* synthetic */ class a implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerActivity f69839a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f69840b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f69841c;

    public /* synthetic */ a(VPNServerActivity vPNServerActivity, ClientBean clientBean, String str) {
        this.f69839a = vPNServerActivity;
        this.f69840b = clientBean;
        this.f69841c = str;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return VPNServerActivity.S2(this.f69839a, this.f69840b, this.f69841c, menuItem);
    }
}
