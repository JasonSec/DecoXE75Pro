package com.tplink.tpm5.component.more.internetbackup.repository;

import com.tplink.tpm5.component.more.internetbackup.repository.bo.params.HotspotRemoveParam;
import io.reactivex.disposables.b;

public final /* synthetic */ class g implements ol.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f63210a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HotspotRemoveParam f63211b;

    public /* synthetic */ g(k kVar, HotspotRemoveParam hotspotRemoveParam) {
        this.f63210a = kVar;
        this.f63211b = hotspotRemoveParam;
    }

    public final void accept(Object obj) {
        this.f63210a.A(this.f63211b, (b) obj);
    }
}
