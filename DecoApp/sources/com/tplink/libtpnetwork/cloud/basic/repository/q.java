package com.tplink.libtpnetwork.cloud.basic.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class q implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TCMessagePushRepository f56046a;

    public /* synthetic */ q(TCMessagePushRepository tCMessagePushRepository) {
        this.f56046a = tCMessagePushRepository;
    }

    public final Object call() {
        return TCMessagePushRepository.v3(this.f56046a);
    }
}
