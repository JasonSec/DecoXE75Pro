package com.tplink.tpm5.component.dashboard.view;

import android.view.View;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.tpm5.component.dashboard.view.NetworkListActivity;

public final /* synthetic */ class i3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkListActivity.a f60828a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f60829b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ GenericNetwork f60830c;

    public /* synthetic */ i3(NetworkListActivity.a aVar, boolean z10, GenericNetwork genericNetwork) {
        this.f60828a = aVar;
        this.f60829b = z10;
        this.f60830c = genericNetwork;
    }

    public final void onClick(View view) {
        this.f60828a.e(this.f60829b, this.f60830c, view);
    }
}
