package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import android.content.Context;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gm.a;

public final /* synthetic */ class p implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f75727a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75728b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75729c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f75730d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f75731e;

    public /* synthetic */ p(String str, Context context, ClientBean clientBean, String str2, String str3) {
        this.f75727a = str;
        this.f75728b = context;
        this.f75729c = clientBean;
        this.f75730d = str2;
        this.f75731e = str3;
    }

    public final Object invoke() {
        return g.s(this.f75727a, this.f75728b.getString(R.string.mp_report_mac_address, new Object[]{this.f75729c.getMac().replace("-", "")}), this.f75730d, this.f75731e);
    }
}
