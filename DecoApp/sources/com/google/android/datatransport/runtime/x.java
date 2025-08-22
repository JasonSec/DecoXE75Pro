package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.f;
import com.google.android.datatransport.runtime.dagger.BindsInstance;
import com.google.android.datatransport.runtime.dagger.Component;
import com.google.android.datatransport.runtime.scheduling.h;
import com.google.android.datatransport.runtime.scheduling.persistence.d;
import com.google.android.datatransport.runtime.time.c;
import java.io.Closeable;
import java.io.IOException;
import javax.inject.Singleton;

@Singleton
@Component(modules = {f.class, com.google.android.datatransport.runtime.scheduling.persistence.f.class, k.class, h.class, com.google.android.datatransport.runtime.scheduling.f.class, c.class})
abstract class x implements Closeable {

    @Component.Builder
    interface a {
        @BindsInstance
        a a(Context context);

        x c();
    }

    x() {
    }

    /* access modifiers changed from: package-private */
    public abstract d a();

    /* access modifiers changed from: package-private */
    public abstract w c();

    public void close() throws IOException {
        a().close();
    }
}
