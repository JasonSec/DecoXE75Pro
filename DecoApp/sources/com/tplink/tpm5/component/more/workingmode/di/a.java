package com.tplink.tpm5.component.more.workingmode.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<m4.a> {

    /* renamed from: a  reason: collision with root package name */
    private final OperationModeModule f71950a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<c> f71951b;

    public a(OperationModeModule operationModeModule, sl.a<c> aVar) {
        this.f71950a = operationModeModule;
        this.f71951b = aVar;
    }

    public static a a(OperationModeModule operationModeModule, sl.a<c> aVar) {
        return new a(operationModeModule, aVar);
    }

    public static m4.a c(OperationModeModule operationModeModule, c cVar) {
        return (m4.a) j.f(operationModeModule.a(cVar));
    }

    /* renamed from: b */
    public m4.a get() {
        return c(this.f71950a, this.f71951b.get());
    }
}
