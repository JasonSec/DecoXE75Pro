package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.tpm5.util.glide.HttpsUrlGlideModule;
import java.util.Collections;
import java.util.Set;

final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a  reason: collision with root package name */
    private final HttpsUrlGlideModule f18372a = new HttpsUrlGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.tplink.tpm5.util.glide.HttpsUrlGlideModule");
        }
    }

    public void a(@NonNull Context context, @NonNull d dVar) {
        this.f18372a.a(context, dVar);
    }

    public void b(@NonNull Context context, @NonNull c cVar, @NonNull Registry registry) {
        this.f18372a.b(context, cVar, registry);
    }

    public boolean c() {
        return this.f18372a.c();
    }

    @NonNull
    public Set<Class<?>> d() {
        return Collections.emptySet();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    /* renamed from: f */
    public a e() {
        return new a();
    }
}
