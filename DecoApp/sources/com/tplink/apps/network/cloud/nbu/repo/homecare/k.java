package com.tplink.apps.network.cloud.nbu.repo.homecare;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NbuHomeCareIntegratedRepository f43985a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f43986b;

    public /* synthetic */ k(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository, Context context) {
        this.f43985a = nbuHomeCareIntegratedRepository;
        this.f43986b = context;
    }

    public final Object call() {
        return NbuHomeCareIntegratedRepository.F3(this.f43985a, this.f43986b);
    }
}
