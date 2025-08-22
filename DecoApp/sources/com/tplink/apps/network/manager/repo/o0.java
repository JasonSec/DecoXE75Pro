package com.tplink.apps.network.manager.repo;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class o0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractNetworkLocalRepository f44498a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f44499b;

    public /* synthetic */ o0(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context) {
        this.f44498a = abstractNetworkLocalRepository;
        this.f44499b = context;
    }

    public final Object call() {
        return AbstractNetworkLocalRepository.R(this.f44498a, this.f44499b);
    }
}
