package com.tplink.apps.network.cloud.nbu.repo.homecare;

import java.util.concurrent.Callable;

public final /* synthetic */ class m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NbuHomeCareIntegratedRepository f43988a;

    public /* synthetic */ m(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository) {
        this.f43988a = nbuHomeCareIntegratedRepository;
    }

    public final Object call() {
        return NbuHomeCareIntegratedRepository.H3(this.f43988a);
    }
}
