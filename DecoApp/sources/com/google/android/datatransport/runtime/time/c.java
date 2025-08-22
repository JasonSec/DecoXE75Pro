package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.dagger.Provides;

@Module
public abstract class c {
    @Provides
    @WallTime
    static a a() {
        return new g();
    }

    @Provides
    @Monotonic
    static a b() {
        return new f();
    }
}
