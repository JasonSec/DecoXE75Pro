package com.tplink.apps.feature.account.accessibility.viewmodel;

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

@OriginatingElement(topLevelClass = AccessibilitySettingsViewModel.class)
public final class b {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.account.accessibility.viewmodel.AccessibilitySettingsViewModel")
        @IntoMap
        public abstract u0 a(AccessibilitySettingsViewModel accessibilitySettingsViewModel);
    }

    @Module
    @InstallIn({yk.b.class})
    /* renamed from: com.tplink.apps.feature.account.accessibility.viewmodel.b$b  reason: collision with other inner class name */
    public static final class C0291b {
        private C0291b() {
        }

        @HiltViewModelMap.KeySet
        @IntoSet
        @Provides
        public static String a() {
            return "com.tplink.apps.feature.account.accessibility.viewmodel.AccessibilitySettingsViewModel";
        }
    }

    private b() {
    }
}
