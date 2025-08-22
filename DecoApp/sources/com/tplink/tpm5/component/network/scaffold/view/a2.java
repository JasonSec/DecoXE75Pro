package com.tplink.tpm5.component.network.scaffold.view;

import androidx.appcompat.app.c;
import com.tplink.design.extentions.a;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class a2 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkScaffoldFragment f74827a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f74828b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f74829c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74830d;

    public /* synthetic */ a2(NetworkScaffoldFragment networkScaffoldFragment, int i10, String str, ClientBean clientBean) {
        this.f74827a = networkScaffoldFragment;
        this.f74828b = i10;
        this.f74829c = str;
        this.f74830d = clientBean;
    }

    public final void a(c cVar) {
        this.f74827a.d4(this.f74828b, this.f74829c, this.f74830d, cVar);
    }
}
