package dagger.hilt.android.internal.modules;

import android.app.Application;
import android.content.Context;
import cl.a;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;

@InstallIn({a.class})
@Module
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Context f80252a;

    public c(Context context) {
        this.f80252a = context;
    }

    /* access modifiers changed from: package-private */
    @Provides
    public Application a() {
        return zk.a.a(this.f80252a);
    }

    /* access modifiers changed from: package-private */
    @ApplicationContext
    @Provides
    public Context b() {
        return this.f80252a;
    }
}
