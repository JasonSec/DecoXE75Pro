package com.tplink.tpm5.component.smart.tss.di;

import com.tplink.apps.data.tss.repository.h;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class c implements e<h> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final c f79383a = new c();

        private a() {
        }
    }

    public static c a() {
        return a.f79383a;
    }

    public static h c() {
        return (h) j.f(TssModule.f79380a.c());
    }

    /* renamed from: b */
    public h get() {
        return c();
    }
}
