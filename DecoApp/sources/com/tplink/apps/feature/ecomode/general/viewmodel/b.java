package com.tplink.apps.feature.ecomode.general.viewmodel;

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

@OriginatingElement(topLevelClass = EcoModeGeneralCardViewModel.class)
public final class b {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralCardViewModel")
        @IntoMap
        public abstract u0 a(EcoModeGeneralCardViewModel ecoModeGeneralCardViewModel);
    }

    @Module
    @InstallIn({yk.b.class})
    /* renamed from: com.tplink.apps.feature.ecomode.general.viewmodel.b$b  reason: collision with other inner class name */
    public static final class C0295b {
        private C0295b() {
        }

        @HiltViewModelMap.KeySet
        @IntoSet
        @Provides
        public static String a() {
            return "com.tplink.apps.feature.ecomode.general.viewmodel.EcoModeGeneralCardViewModel";
        }
    }

    private b() {
    }
}
