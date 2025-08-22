package com.tplink.tpm5.component.smart.space.repository;

import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f79367a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpaceBean f79368b;

    public /* synthetic */ e(h hVar, SpaceBean spaceBean) {
        this.f79367a = hVar;
        this.f79368b = spaceBean;
    }

    public final Object call() {
        return this.f79367a.y(this.f79368b);
    }
}
