package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.Binds;
import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.dagger.Provides;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.e;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.x;
import com.google.android.datatransport.runtime.scheduling.persistence.d;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.a;

@Module
public abstract class h {
    @Provides
    static x b(Context context, d dVar, SchedulerConfig schedulerConfig, @Monotonic a aVar) {
        return new e(context, dVar, schedulerConfig);
    }

    /* access modifiers changed from: package-private */
    @Binds
    public abstract e a(c cVar);
}
