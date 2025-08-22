package com.tplink.tpm5.component.more.wan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.FragmentScoped")
@DaggerGenerated
@QualifierMetadata({"javax.inject.Named"})
public final class g implements e<c> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final g f70390a = new g();

        private a() {
        }
    }

    public static g a() {
        return a.f70390a;
    }

    public static c c() {
        return (c) j.f(e.f70381a.b());
    }

    /* renamed from: b */
    public c get() {
        return c();
    }
}
