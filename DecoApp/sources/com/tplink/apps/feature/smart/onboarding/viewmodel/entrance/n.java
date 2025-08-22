package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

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

@OriginatingElement(topLevelClass = IoTProductBrandSelectViewModel.class)
public final class n {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTProductBrandSelectViewModel")
        @IntoMap
        public abstract u0 a(IoTProductBrandSelectViewModel ioTProductBrandSelectViewModel);
    }

    @Module
    @InstallIn({yk.b.class})
    public static final class b {
        private b() {
        }

        @HiltViewModelMap.KeySet
        @IntoSet
        @Provides
        public static String a() {
            return "com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTProductBrandSelectViewModel";
        }
    }

    private n() {
    }
}
