package com.tplink.tpm5.component.smart.tss.di;

import com.tplink.apps.data.tss.repository.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<c> {

    /* renamed from: com.tplink.tpm5.component.smart.tss.di.a$a  reason: collision with other inner class name */
    private static final class C0521a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final a f79381a = new a();

        private C0521a() {
        }
    }

    public static a a() {
        return C0521a.f79381a;
    }

    public static c c() {
        return (c) j.f(TssModule.f79380a.a());
    }

    /* renamed from: b */
    public c get() {
        return c();
    }
}
