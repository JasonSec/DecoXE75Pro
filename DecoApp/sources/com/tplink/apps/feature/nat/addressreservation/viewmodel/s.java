package com.tplink.apps.feature.nat.addressreservation.viewmodel;

import com.tplink.apps.feature.nat.addressreservation.viewmodel.r;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.internal.lifecycle.HiltViewModelMap.KeySet"})
public final class s implements e<String> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final s f32461a = new s();

        private a() {
        }
    }

    public static s a() {
        return a.f32461a;
    }

    public static String c() {
        return (String) j.f(r.b.a());
    }

    /* renamed from: b */
    public String get() {
        return c();
    }
}
