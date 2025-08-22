package com.tplink.apps.feature.smart.smartaction.trigger.viewmodel;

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

@OriginatingElement(topLevelClass = SmartTriggerViewModel.class)
public final class b {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.SmartTriggerViewModel")
        @IntoMap
        public abstract u0 a(SmartTriggerViewModel smartTriggerViewModel);
    }

    @Module
    @InstallIn({yk.b.class})
    /* renamed from: com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.b$b  reason: collision with other inner class name */
    public static final class C0360b {
        private C0360b() {
        }

        @HiltViewModelMap.KeySet
        @IntoSet
        @Provides
        public static String a() {
            return "com.tplink.apps.feature.smart.smartaction.trigger.viewmodel.SmartTriggerViewModel";
        }
    }

    private b() {
    }
}
