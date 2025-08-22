package com.tplink.tpm5.component.more.internetbackup.repository;

import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import ol.g;

public final /* synthetic */ class i implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f63214a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HotspotBean f63215b;

    public /* synthetic */ i(k kVar, HotspotBean hotspotBean) {
        this.f63214a = kVar;
        this.f63215b = hotspotBean;
    }

    public final void accept(Object obj) {
        this.f63214a.w(this.f63215b, (HotspotBean) obj);
    }
}
