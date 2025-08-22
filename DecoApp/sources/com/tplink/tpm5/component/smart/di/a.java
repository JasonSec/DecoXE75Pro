package com.tplink.tpm5.component.smart.di;

import ae.j;
import com.tplink.tpm5.component.smart.di.SmartModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<j> {

    /* renamed from: com.tplink.tpm5.component.smart.di.a$a  reason: collision with other inner class name */
    private static final class C0519a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final a f79116a = new a();

        private C0519a() {
        }
    }

    public static a a() {
        return C0519a.f79116a;
    }

    public static j c() {
        return (j) dagger.internal.j.f(SmartModule.a.f79115a.a());
    }

    /* renamed from: b */
    public j get() {
        return c();
    }
}
