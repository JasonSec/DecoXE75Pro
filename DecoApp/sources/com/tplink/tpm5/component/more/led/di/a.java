package com.tplink.tpm5.component.more.led.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<j4.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f63664a;

    public a(sl.a<c> aVar) {
        this.f63664a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static j4.a c(c cVar) {
        return (j4.a) j.f(LEDControlModule.f63662a.a(cVar));
    }

    /* renamed from: b */
    public j4.a get() {
        return c(this.f63664a.get());
    }
}
