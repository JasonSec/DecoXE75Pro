package com.tplink.apps.feature.internet.multiwan.viewmodel;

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

@OriginatingElement(topLevelClass = InternetMultiWanConnectionViewModel.class)
public final class c {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.internet.multiwan.viewmodel.InternetMultiWanConnectionViewModel")
        @IntoMap
        public abstract u0 a(InternetMultiWanConnectionViewModel internetMultiWanConnectionViewModel);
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
            return "com.tplink.apps.feature.internet.multiwan.viewmodel.InternetMultiWanConnectionViewModel";
        }
    }

    private c() {
    }
}
