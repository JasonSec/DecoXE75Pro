package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.dagger.Provides;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.WallTime;
import com.google.android.datatransport.runtime.time.a;

@Module
public abstract class f {
    @Provides
    static SchedulerConfig a(@WallTime a aVar) {
        return SchedulerConfig.f(aVar);
    }
}
