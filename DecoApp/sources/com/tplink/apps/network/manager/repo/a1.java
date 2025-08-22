package com.tplink.apps.network.manager.repo;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class a1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractNetworkLocalRepository f44452a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f44453b;

    public /* synthetic */ a1(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context) {
        this.f44452a = abstractNetworkLocalRepository;
        this.f44453b = context;
    }

    public final Object call() {
        return AbstractNetworkLocalRepository.a0(this.f44452a, this.f44453b);
    }
}
