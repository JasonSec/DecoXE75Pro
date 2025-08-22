package com.tplink.tpm5.component.more.wan.di.factory;

import androidx.fragment.app.Fragment;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import sl.a;

@ScopeMetadata
@QualifierMetadata({"javax.inject.Named"})
@DaggerGenerated
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f70389a;

    public e(a<c> aVar) {
        this.f70389a = aVar;
    }

    public static e a(a<c> aVar) {
        return new e(aVar);
    }

    public static d c(Fragment fragment, c cVar) {
        return new d(fragment, cVar);
    }

    public d b(Fragment fragment) {
        return c(fragment, this.f70389a.get());
    }
}
