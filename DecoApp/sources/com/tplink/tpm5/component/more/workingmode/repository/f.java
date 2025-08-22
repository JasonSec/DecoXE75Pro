package com.tplink.tpm5.component.more.workingmode.repository;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import java.util.concurrent.Callable;

public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f71959a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EnumOperationMode f71960b;

    public /* synthetic */ f(j jVar, EnumOperationMode enumOperationMode) {
        this.f71959a = jVar;
        this.f71960b = enumOperationMode;
    }

    public final Object call() {
        return this.f71959a.H(this.f71960b);
    }
}
