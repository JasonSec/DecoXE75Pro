package com.tplink.apps.feature.smart.onboarding.viewmodel;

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

@OriginatingElement(topLevelClass = IoTOnboardingFlowBaseViewModel.class)
public final class b3 {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel")
        @IntoMap
        public abstract u0 a(IoTOnboardingFlowBaseViewModel ioTOnboardingFlowBaseViewModel);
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
            return "com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel";
        }
    }

    private b3() {
    }
}
