package com.tplink.apps.network.notification;

import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import java.util.Set;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"com.tplink.apps.network.notification.model.CustomIconRes", "com.tplink.apps.network.notification.model.SmallIconRes"})
public final class g implements e<f> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Set<h>> f44653a;

    /* renamed from: b  reason: collision with root package name */
    private final a<Integer> f44654b;

    /* renamed from: c  reason: collision with root package name */
    private final a<Integer> f44655c;

    /* renamed from: d  reason: collision with root package name */
    private final a<String> f44656d;

    public g(a<Set<h>> aVar, a<Integer> aVar2, a<Integer> aVar3, a<String> aVar4) {
        this.f44653a = aVar;
        this.f44654b = aVar2;
        this.f44655c = aVar3;
        this.f44656d = aVar4;
    }

    public static g a(a<Set<h>> aVar, a<Integer> aVar2, a<Integer> aVar3, a<String> aVar4) {
        return new g(aVar, aVar2, aVar3, aVar4);
    }

    public static f c(Set<h> set, int i10, int i11, String str) {
        return new f(set, i10, i11, str);
    }

    /* renamed from: b */
    public f get() {
        return c(this.f44653a.get(), this.f44654b.get().intValue(), this.f44655c.get().intValue(), this.f44656d.get());
    }
}
