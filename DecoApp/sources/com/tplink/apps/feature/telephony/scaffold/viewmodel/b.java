package com.tplink.apps.feature.telephony.scaffold.viewmodel;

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

@OriginatingElement(topLevelClass = TelephonyViewModel.class)
public final class b {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.telephony.scaffold.viewmodel.TelephonyViewModel")
        @IntoMap
        public abstract u0 a(TelephonyViewModel telephonyViewModel);
    }

    @Module
    @InstallIn({yk.b.class})
    /* renamed from: com.tplink.apps.feature.telephony.scaffold.viewmodel.b$b  reason: collision with other inner class name */
    public static final class C0363b {
        private C0363b() {
        }

        @HiltViewModelMap.KeySet
        @IntoSet
        @Provides
        public static String a() {
            return "com.tplink.apps.feature.telephony.scaffold.viewmodel.TelephonyViewModel";
        }
    }

    private b() {
    }
}
