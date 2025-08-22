package dagger.hilt.android.internal.modules;

import android.app.Application;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class d implements e<Application> {

    /* renamed from: a  reason: collision with root package name */
    private final c f80253a;

    public d(c cVar) {
        this.f80253a = cVar;
    }

    public static d a(c cVar) {
        return new d(cVar);
    }

    public static Application c(c cVar) {
        return (Application) j.f(cVar.a());
    }

    /* renamed from: b */
    public Application get() {
        return c(this.f80253a);
    }
}
