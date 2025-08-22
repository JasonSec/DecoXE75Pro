package com.tplink.tpm5.component.network.client.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.a;

public final /* synthetic */ class c4 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h4 f72962a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f72963b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f72964c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f72965d;

    public /* synthetic */ c4(h4 h4Var, ClientBean clientBean, String str, boolean z10) {
        this.f72962a = h4Var;
        this.f72963b = clientBean;
        this.f72964c = str;
        this.f72965d = z10;
    }

    public final void run() {
        this.f72962a.B(this.f72963b, this.f72964c, this.f72965d);
    }
}
