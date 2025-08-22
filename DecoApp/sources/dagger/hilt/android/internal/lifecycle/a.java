package dagger.hilt.android.internal.lifecycle;

import al.f;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.lifecycle.HiltViewModelMap;
import dagger.multibindings.Multibinds;
import java.util.Set;
import javax.inject.Inject;

public final class a {

    @EntryPoint
    @InstallIn({yk.a.class})
    /* renamed from: dagger.hilt.android.internal.lifecycle.a$a  reason: collision with other inner class name */
    public interface C0531a {
        d a();
    }

    @Module
    @InstallIn({yk.a.class})
    interface b {
        @Multibinds
        @HiltViewModelMap.KeySet
        Set<String> a();
    }

    @EntryPoint
    @InstallIn({yk.c.class})
    public interface c {
        d a();
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final Set<String> f80210a;

        /* renamed from: b  reason: collision with root package name */
        private final f f80211b;

        @Inject
        d(@HiltViewModelMap.KeySet Set<String> set, f fVar) {
            this.f80210a = set;
            this.f80211b = fVar;
        }

        private w0.b c(w0.b bVar) {
            return new d(this.f80210a, (w0.b) dl.d.b(bVar), this.f80211b);
        }

        /* access modifiers changed from: package-private */
        public w0.b a(ComponentActivity componentActivity, w0.b bVar) {
            return c(bVar);
        }

        /* access modifiers changed from: package-private */
        public w0.b b(Fragment fragment, w0.b bVar) {
            return c(bVar);
        }
    }

    private a() {
    }

    public static w0.b a(ComponentActivity componentActivity, w0.b bVar) {
        return ((C0531a) dagger.hilt.a.a(componentActivity, C0531a.class)).a().a(componentActivity, bVar);
    }

    public static w0.b b(Fragment fragment, w0.b bVar) {
        return ((c) dagger.hilt.a.a(fragment, c.class)).a().b(fragment, bVar);
    }
}
