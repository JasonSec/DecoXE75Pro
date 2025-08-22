package com.tplink.apps.network.manager.repo;

import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractNetworkActivityRepository f44450a;

    public /* synthetic */ a(AbstractNetworkActivityRepository abstractNetworkActivityRepository) {
        this.f44450a = abstractNetworkActivityRepository;
    }

    public final Object call() {
        return AbstractNetworkActivityRepository.I(this.f44450a);
    }
}
