package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRuntime;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.List;

@KeepForSdk
public class j {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f26379b = new Object();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private static j f26380c;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private ComponentRuntime f26381a;

    private j() {
    }

    @NonNull
    @KeepForSdk
    public static j c() {
        j jVar;
        synchronized (f26379b) {
            Preconditions.checkState(f26380c != null, "MlKitContext has not been initialized");
            jVar = (j) Preconditions.checkNotNull(f26380c);
        }
        return jVar;
    }

    @NonNull
    @KeepForSdk
    public static j d(@NonNull Context context, @NonNull List<ComponentRegistrar> list) {
        j jVar;
        synchronized (f26379b) {
            Preconditions.checkState(f26380c == null, "MlKitContext is already initialized");
            j jVar2 = new j();
            f26380c = jVar2;
            ComponentRuntime componentRuntime = new ComponentRuntime(TaskExecutors.MAIN_THREAD, list, Component.of(g(context), Context.class, (Class<? super T>[]) new Class[0]), Component.of(jVar2, j.class, (Class<? super T>[]) new Class[0]));
            jVar2.f26381a = componentRuntime;
            componentRuntime.initializeEagerComponents(true);
            jVar = f26380c;
        }
        return jVar;
    }

    @NonNull
    @KeepForSdk
    public static j e(@NonNull Context context) {
        j jVar;
        synchronized (f26379b) {
            jVar = f26380c;
            if (jVar == null) {
                jVar = f(context);
            }
        }
        return jVar;
    }

    @NonNull
    public static j f(@NonNull Context context) {
        j jVar;
        synchronized (f26379b) {
            Preconditions.checkState(f26380c == null, "MlKitContext is already initialized");
            j jVar2 = new j();
            f26380c = jVar2;
            Context g10 = g(context);
            ComponentRuntime build = ComponentRuntime.builder(TaskExecutors.MAIN_THREAD).addLazyComponentRegistrars(ComponentDiscovery.forContext(g10, MlKitComponentDiscoveryService.class).discoverLazy()).addComponent(Component.of(g10, Context.class, (Class<? super T>[]) new Class[0])).addComponent(Component.of(jVar2, j.class, (Class<? super T>[]) new Class[0])).build();
            jVar2.f26381a = build;
            build.initializeEagerComponents(true);
            jVar = f26380c;
        }
        return jVar;
    }

    private static Context g(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    @NonNull
    @KeepForSdk
    public <T> T a(@NonNull Class<T> cls) {
        Preconditions.checkState(f26380c == this, "MlKitContext has been deleted");
        Preconditions.checkNotNull(this.f26381a);
        return this.f26381a.get(cls);
    }

    @NonNull
    @KeepForSdk
    public Context b() {
        return (Context) a(Context.class);
    }
}
