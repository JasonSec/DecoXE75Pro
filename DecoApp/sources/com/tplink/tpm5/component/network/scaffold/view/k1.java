package com.tplink.tpm5.component.network.scaffold.view;

import android.view.View;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.spannable.d;

public final /* synthetic */ class k1 implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkScaffoldFragment f74919a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74920b;

    public /* synthetic */ k1(NetworkScaffoldFragment networkScaffoldFragment, ClientBean clientBean) {
        this.f74919a = networkScaffoldFragment;
        this.f74920b = clientBean;
    }

    public final void onClick(View view) {
        this.f74919a.Y3(this.f74920b, view);
    }
}
