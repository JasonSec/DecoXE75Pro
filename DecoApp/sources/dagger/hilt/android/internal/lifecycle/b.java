package dagger.hilt.android.internal.lifecycle;

import al.f;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import java.util.Set;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.internal.lifecycle.HiltViewModelMap.KeySet"})
public final class b implements e<a.d> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<Set<String>> f80212a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<f> f80213b;

    public b(sl.a<Set<String>> aVar, sl.a<f> aVar2) {
        this.f80212a = aVar;
        this.f80213b = aVar2;
    }

    public static b a(sl.a<Set<String>> aVar, sl.a<f> aVar2) {
        return new b(aVar, aVar2);
    }

    public static a.d c(Set<String> set, f fVar) {
        return new a.d(set, fVar);
    }

    /* renamed from: b */
    public a.d get() {
        return c(this.f80212a.get(), this.f80213b.get());
    }
}
