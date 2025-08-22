package com.tplink.tpm5.component.more.internetbackup.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f63184a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HotspotBean f63185b;

    public /* synthetic */ g(h hVar, HotspotBean hotspotBean) {
        this.f63184a = hVar;
        this.f63185b = hotspotBean;
    }

    public final void onClick(View view) {
        this.f63184a.h(this.f63185b, view);
    }
}
