package com.tplink.apps.network.manager.repo;

import com.tplink.apps.network.manager.model.a;
import java.util.concurrent.Callable;

public final /* synthetic */ class w implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f44523a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AbstractNetworkCloudRepository f44524b;

    public /* synthetic */ w(a aVar, AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        this.f44523a = aVar;
        this.f44524b = abstractNetworkCloudRepository;
    }

    public final Object call() {
        return AbstractNetworkCloudRepository.l0(this.f44523a, this.f44524b);
    }
}
