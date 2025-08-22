package com.tplink.apps.feature.report.viewmodel;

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

@OriginatingElement(topLevelClass = HomecareAviraReportSettingViewModel.class)
public final class b {

    @Module
    @InstallIn({f.class})
    public static abstract class a {
        private a() {
        }

        @HiltViewModelMap
        @Binds
        @StringKey("com.tplink.apps.feature.report.viewmodel.HomecareAviraReportSettingViewModel")
        @IntoMap
        public abstract u0 a(HomecareAviraReportSettingViewModel homecareAviraReportSettingViewModel);
    }

    @Module
    @InstallIn({yk.b.class})
    /* renamed from: com.tplink.apps.feature.report.viewmodel.b$b  reason: collision with other inner class name */
    public static final class C0340b {
        private C0340b() {
        }

        @HiltViewModelMap.KeySet
        @IntoSet
        @Provides
        public static String a() {
            return "com.tplink.apps.feature.report.viewmodel.HomecareAviraReportSettingViewModel";
        }
    }

    private b() {
    }
}
