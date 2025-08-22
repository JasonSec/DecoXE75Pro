package com.tplink.apps.feature.smart.onboarding.viewmodel;

import com.tplink.apps.feature.smart.onboarding.viewmodel.n1;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.internal.lifecycle.HiltViewModelMap.KeySet"})
public final class o1 implements e<String> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final o1 f42176a = new o1();

        private a() {
        }
    }

    public static o1 a() {
        return a.f42176a;
    }

    public static String c() {
        return (String) j.f(n1.b.a());
    }

    /* renamed from: b */
    public String get() {
        return c();
    }
}
