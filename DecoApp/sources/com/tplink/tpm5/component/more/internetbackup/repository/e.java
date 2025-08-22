package com.tplink.tpm5.component.more.internetbackup.repository;

import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f63206a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HotspotBean f63207b;

    public /* synthetic */ e(k kVar, HotspotBean hotspotBean) {
        this.f63206a = kVar;
        this.f63207b = hotspotBean;
    }

    public final void accept(Object obj) {
        this.f63206a.y(this.f63207b, (b) obj);
    }
}
