package com.tplink.tpm5.component.network.client.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.g;

public final /* synthetic */ class d4 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h4 f72971a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f72972b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f72973c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f72974d;

    public /* synthetic */ d4(h4 h4Var, ClientBean clientBean, String str, boolean z10) {
        this.f72971a = h4Var;
        this.f72972b = clientBean;
        this.f72973c = str;
        this.f72974d = z10;
    }

    public final void accept(Object obj) {
        this.f72971a.C(this.f72972b, this.f72973c, this.f72974d, (Throwable) obj);
    }
}
