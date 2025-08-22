package dagger.hilt.android.internal.modules;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.j;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class e implements dagger.internal.e<Context> {

    /* renamed from: a  reason: collision with root package name */
    private final c f80254a;

    public e(c cVar) {
        this.f80254a = cVar;
    }

    public static e a(c cVar) {
        return new e(cVar);
    }

    public static Context c(c cVar) {
        return (Context) j.f(cVar.b());
    }

    /* renamed from: b */
    public Context get() {
        return c(this.f80254a);
    }
}
