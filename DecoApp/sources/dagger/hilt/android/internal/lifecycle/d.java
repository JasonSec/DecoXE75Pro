package dagger.hilt.android.internal.lifecycle;

import al.f;
import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.m0;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.savedstate.e;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.lifecycle.HiltViewModelMap;
import dagger.multibindings.Multibinds;
import java.util.Map;
import java.util.Set;

public final class d implements w0.b {

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f80215b;

    /* renamed from: c  reason: collision with root package name */
    private final w0.b f80216c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.lifecycle.a f80217d;

    class a extends androidx.lifecycle.a {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ f f80218f;

        a(f fVar) {
            this.f80218f = fVar;
        }

        /* access modifiers changed from: protected */
        @NonNull
        public <T extends u0> T f(@NonNull String str, @NonNull Class<T> cls, @NonNull m0 m0Var) {
            h hVar = new h();
            sl.a aVar = ((c) dagger.hilt.a.a(this.f80218f.a(m0Var).b(hVar).c(), c.class)).a().get(cls.getName());
            if (aVar != null) {
                T t10 = (u0) aVar.get();
                t10.addCloseable(new c(hVar));
                return t10;
            }
            throw new IllegalStateException("Expected the @HiltViewModel-annotated class '" + cls.getName() + "' to be available in the multi-binding of @HiltViewModelMap but none was found.");
        }
    }

    @EntryPoint
    @InstallIn({yk.a.class})
    interface b {
        f v1();

        @HiltViewModelMap.KeySet
        Set<String> z();
    }

    @EntryPoint
    @InstallIn({yk.f.class})
    public interface c {
        @HiltViewModelMap
        Map<String, sl.a<u0>> a();
    }

    @Module
    @InstallIn({yk.f.class})
    /* renamed from: dagger.hilt.android.internal.lifecycle.d$d  reason: collision with other inner class name */
    interface C0532d {
        @Multibinds
        @HiltViewModelMap
        Map<String, u0> a();
    }

    public d(@NonNull Set<String> set, @NonNull w0.b bVar, @NonNull f fVar) {
        this.f80215b = set;
        this.f80216c = bVar;
        this.f80217d = new a(fVar);
    }

    public static w0.b d(@NonNull Activity activity, @NonNull w0.b bVar) {
        b bVar2 = (b) dagger.hilt.a.a(activity, b.class);
        return new d(bVar2.z(), bVar, bVar2.v1());
    }

    public static w0.b e(@NonNull Activity activity, @NonNull e eVar, @Nullable Bundle bundle, @NonNull w0.b bVar) {
        return d(activity, bVar);
    }

    @NonNull
    public <T extends u0> T a(@NonNull Class<T> cls) {
        return this.f80215b.contains(cls.getName()) ? this.f80217d.a(cls) : this.f80216c.a(cls);
    }

    @NonNull
    public <T extends u0> T b(@NonNull Class<T> cls, @NonNull y0.a aVar) {
        return this.f80215b.contains(cls.getName()) ? this.f80217d.b(cls, aVar) : this.f80216c.b(cls, aVar);
    }
}
