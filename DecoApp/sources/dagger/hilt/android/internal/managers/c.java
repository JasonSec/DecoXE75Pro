package dagger.hilt.android.internal.managers;

import dagger.hilt.android.internal.managers.b;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ActivityRetainedScoped")
@DaggerGenerated
@QualifierMetadata
public final class c implements e<dagger.hilt.android.a> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final c f80242a = new c();

        private a() {
        }
    }

    public static c a() {
        return a.f80242a;
    }

    public static dagger.hilt.android.a c() {
        return (dagger.hilt.android.a) j.f(b.e.a());
    }

    /* renamed from: b */
    public dagger.hilt.android.a get() {
        return c();
    }
}
