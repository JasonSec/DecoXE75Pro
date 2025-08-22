package com.google.firebase.heartbeatinfo;

import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultHeartBeatController f25927a;

    public /* synthetic */ a(DefaultHeartBeatController defaultHeartBeatController) {
        this.f25927a = defaultHeartBeatController;
    }

    public final Object call() {
        return this.f25927a.lambda$getHeartBeatsHeader$1();
    }
}
