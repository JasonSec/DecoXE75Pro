package androidx.fragment.app;

import androidx.annotation.Nullable;
import androidx.lifecycle.z0;
import java.util.Collection;
import java.util.Map;

@Deprecated
public class w {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Collection<Fragment> f11812a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, w> f11813b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, z0> f11814c;

    w(@Nullable Collection<Fragment> collection, @Nullable Map<String, w> map, @Nullable Map<String, z0> map2) {
        this.f11812a = collection;
        this.f11813b = map;
        this.f11814c = map2;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Map<String, w> a() {
        return this.f11813b;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Collection<Fragment> b() {
        return this.f11812a;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Map<String, z0> c() {
        return this.f11814c;
    }

    /* access modifiers changed from: package-private */
    public boolean d(Fragment fragment) {
        Collection<Fragment> collection = this.f11812a;
        if (collection == null) {
            return false;
        }
        return collection.contains(fragment);
    }
}
