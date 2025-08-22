package com.tplink.apps.feature.advanced.more.operationmode.viewmodel;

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

@OriginatingElement(topLevelClass = OperationModeViewModel.class)
public final class f {

    @Module
    @InstallIn({yk.f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.advanced.more.operationmode.viewmodel.OperationModeViewModel")
        @IntoMap
        public abstract u0 a(OperationModeViewModel operationModeViewModel);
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
            return "com.tplink.apps.feature.advanced.more.operationmode.viewmodel.OperationModeViewModel";
        }
    }

    private f() {
    }
}
