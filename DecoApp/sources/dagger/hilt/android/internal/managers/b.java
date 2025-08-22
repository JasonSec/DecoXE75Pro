package dagger.hilt.android.internal.managers;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.lifecycle.h;
import dagger.hilt.android.scopes.ActivityRetainedScoped;

final class b implements dl.b<yk.b> {

    /* renamed from: a  reason: collision with root package name */
    private final a1 f80235a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f80236b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private volatile yk.b f80237c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f80238d = new Object();

    class a implements w0.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f80239b;

        a(Context context) {
            this.f80239b = context;
        }

        @NonNull
        public <T extends u0> T a(@NonNull Class<T> cls) {
            return new c(((C0534b) dagger.hilt.android.c.d(this.f80239b, C0534b.class)).g().c());
        }
    }

    @EntryPoint
    @InstallIn({cl.a.class})
    /* renamed from: dagger.hilt.android.internal.managers.b$b  reason: collision with other inner class name */
    public interface C0534b {
        al.b g();
    }

    static final class c extends u0 {

        /* renamed from: a  reason: collision with root package name */
        private final yk.b f80241a;

        c(yk.b bVar) {
            this.f80241a = bVar;
        }

        /* access modifiers changed from: package-private */
        public yk.b b() {
            return this.f80241a;
        }

        /* access modifiers changed from: protected */
        public void onCleared() {
            super.onCleared();
            ((h) ((d) dagger.hilt.a.a(this.f80241a, d.class)).b()).c();
        }
    }

    @EntryPoint
    @InstallIn({yk.b.class})
    public interface d {
        dagger.hilt.android.a b();
    }

    @Module
    @InstallIn({yk.b.class})
    static abstract class e {
        e() {
        }

        @ActivityRetainedScoped
        @Provides
        static dagger.hilt.android.a a() {
            return new h();
        }
    }

    b(ComponentActivity componentActivity) {
        this.f80235a = componentActivity;
        this.f80236b = componentActivity;
    }

    private yk.b a() {
        return ((c) c(this.f80235a, this.f80236b).a(c.class)).b();
    }

    private w0 c(a1 a1Var, Context context) {
        return new w0(a1Var, (w0.b) new a(context));
    }

    /* renamed from: b */
    public yk.b Q() {
        if (this.f80237c == null) {
            synchronized (this.f80238d) {
                if (this.f80237c == null) {
                    this.f80237c = a();
                }
            }
        }
        return this.f80237c;
    }
}
