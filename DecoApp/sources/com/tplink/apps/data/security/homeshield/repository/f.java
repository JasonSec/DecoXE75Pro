package com.tplink.apps.data.security.homeshield.repository;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f29133a;

    public /* synthetic */ f(Ref.IntRef intRef) {
        this.f29133a = intRef;
    }

    public final Object call() {
        return AntivirusIntegratedCloudRepository.t2(this.f29133a);
    }
}
