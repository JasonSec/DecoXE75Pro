package com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel;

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

@OriginatingElement(topLevelClass = ParentControlAviraScaffoldViewModel.class)
public final class i {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel.ParentControlAviraScaffoldViewModel")
        @IntoMap
        public abstract u0 a(ParentControlAviraScaffoldViewModel parentControlAviraScaffoldViewModel);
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
            return "com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel.ParentControlAviraScaffoldViewModel";
        }
    }

    private i() {
    }
}
