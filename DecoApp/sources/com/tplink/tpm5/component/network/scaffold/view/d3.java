package com.tplink.tpm5.component.network.scaffold.view;

import android.view.View;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.spannable.d;

public final /* synthetic */ class d3 implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkScaffoldFragment f74883a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74884b;

    public /* synthetic */ d3(NetworkScaffoldFragment networkScaffoldFragment, ClientBean clientBean) {
        this.f74883a = networkScaffoldFragment;
        this.f74884b = clientBean;
    }

    public final void onClick(View view) {
        this.f74883a.Z3(this.f74884b, view);
    }
}
