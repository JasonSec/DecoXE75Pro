package androidx.lifecycle;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.startup.a;
import androidx.startup.b;
import java.util.Collections;
import java.util.List;

public final class ProcessLifecycleInitializer implements b<x> {
    @NonNull
    /* renamed from: a */
    public x create(@NonNull Context context) {
        if (a.e(context).g(ProcessLifecycleInitializer.class)) {
            t.a(context);
            i0.i(context);
            return i0.h();
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily. \nPlease ensure that you have: \n<meta-data\n    android:name='androidx.lifecycle.ProcessLifecycleInitializer' \n    android:value='androidx.startup' /> \nunder InitializationProvider in your AndroidManifest.xml");
    }

    @NonNull
    public List<Class<? extends b<?>>> dependencies() {
        return Collections.emptyList();
    }
}
