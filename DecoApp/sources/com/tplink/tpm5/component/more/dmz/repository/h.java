package com.tplink.tpm5.component.more.dmz.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class h implements e<TopoDmzSettingRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f62539a;

    public h(a<c> aVar) {
        this.f62539a = aVar;
    }

    public static h a(a<c> aVar) {
        return new h(aVar);
    }

    public static TopoDmzSettingRepository c(c cVar) {
        return new TopoDmzSettingRepository(cVar);
    }

    /* renamed from: b */
    public TopoDmzSettingRepository get() {
        return c(this.f62539a.get());
    }
}
