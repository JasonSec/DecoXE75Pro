package com.tplink.apps.feature.tss.viewmodel;

import androidx.lifecycle.u0;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.lifecycle.HiltViewModelMap;
import dagger.hilt.codegen.OriginatingElement;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import dagger.multibindings.StringKey;
import yk.f;

@OriginatingElement(topLevelClass = TssCloudDeviceViewModel.class)
public final class b {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.tss.viewmodel.TssCloudDeviceViewModel")
        @IntoMap
        public abstract u0 a(TssCloudDeviceViewModel tssCloudDeviceViewModel);
    }

    @Module
    @InstallIn({yk.b.class})
    /* renamed from: com.tplink.apps.feature.tss.viewmodel.b$b  reason: collision with other inner class name */
    public static final class C0368b {
        private C0368b() {
        }

        @HiltViewModelMap.KeySet
        @IntoSet
        @Provides
        public static String a() {
            return "com.tplink.apps.feature.tss.viewmodel.TssCloudDeviceViewModel";
        }
    }

    private b() {
    }
}
