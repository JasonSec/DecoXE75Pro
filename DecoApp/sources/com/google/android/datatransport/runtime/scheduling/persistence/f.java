package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.Binds;
import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;
import t2.a;

@Module
public abstract class f {
    @Provides
    @Named("SQLITE_DB_NAME")
    static String b() {
        return "com.google.android.datatransport.events";
    }

    @Singleton
    @Provides
    @Named("PACKAGE_NAME")
    static String d(Context context) {
        return context.getPackageName();
    }

    @Provides
    @Named("SCHEMA_VERSION")
    static int e() {
        return u0.f21418s;
    }

    @Provides
    static e f() {
        return e.f21355f;
    }

    /* access modifiers changed from: package-private */
    @Binds
    public abstract c a(n0 n0Var);

    /* access modifiers changed from: package-private */
    @Binds
    public abstract d c(n0 n0Var);

    /* access modifiers changed from: package-private */
    @Binds
    public abstract a g(n0 n0Var);
}
