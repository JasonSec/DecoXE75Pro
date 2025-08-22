package com.tplink.apps.network.manager.repo;

import java.util.List;
import ol.a;

public final /* synthetic */ class u implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractNetworkCloudRepository f44517a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.tplink.apps.network.manager.model.a f44518b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f44519c;

    public /* synthetic */ u(AbstractNetworkCloudRepository abstractNetworkCloudRepository, com.tplink.apps.network.manager.model.a aVar, List list) {
        this.f44517a = abstractNetworkCloudRepository;
        this.f44518b = aVar;
        this.f44519c = list;
    }

    public final void run() {
        AbstractNetworkCloudRepository.X(this.f44517a, this.f44518b, this.f44519c);
    }
}
