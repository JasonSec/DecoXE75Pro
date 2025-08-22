package com.tplink.tpm5.component.more.hybridmesh.adapter;

import android.view.View;
import com.tplink.apps.network.manager.model.GenericDevice;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f63099a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GenericDevice f63100b;

    public /* synthetic */ b(d dVar, GenericDevice genericDevice) {
        this.f63099a = dVar;
        this.f63100b = genericDevice;
    }

    public final void onClick(View view) {
        this.f63099a.h(this.f63100b, view);
    }
}
