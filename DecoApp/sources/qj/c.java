package qj;

import com.tplink.apps.network.notification.f;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class c implements e<b> {

    /* renamed from: a  reason: collision with root package name */
    private final a<f> f87314a;

    public c(a<f> aVar) {
        this.f87314a = aVar;
    }

    public static c a(a<f> aVar) {
        return new c(aVar);
    }

    public static b c(f fVar) {
        return new b(fVar);
    }

    /* renamed from: b */
    public b get() {
        return c(this.f87314a.get());
    }
}
