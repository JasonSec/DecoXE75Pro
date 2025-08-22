package com.tplink.apps.network.manager.repo;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class r0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractNetworkLocalRepository f44511a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f44512b;

    public /* synthetic */ r0(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context) {
        this.f44511a = abstractNetworkLocalRepository;
        this.f44512b = context;
    }

    public final Object call() {
        return AbstractNetworkLocalRepository.E(this.f44511a, this.f44512b);
    }
}
