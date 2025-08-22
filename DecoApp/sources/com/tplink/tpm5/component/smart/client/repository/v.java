package com.tplink.tpm5.component.smart.client.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class v implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshMatterRepository f79110a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f79111b;

    public /* synthetic */ v(MeshMatterRepository meshMatterRepository, long j10) {
        this.f79110a = meshMatterRepository;
        this.f79111b = j10;
    }

    public final Object call() {
        return MeshMatterRepository.x(this.f79110a, this.f79111b);
    }
}
