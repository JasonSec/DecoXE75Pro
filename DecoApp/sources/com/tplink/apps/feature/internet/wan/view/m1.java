package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;
import xk.b;

@QualifierMetadata
@DaggerGenerated
public final class m1 implements b<InternetIPv6SettingFragment> {

    /* renamed from: a  reason: collision with root package name */
    private final a<z> f31577a;

    public m1(a<z> aVar) {
        this.f31577a = aVar;
    }

    public static b<InternetIPv6SettingFragment> a(a<z> aVar) {
        return new m1(aVar);
    }

    @InjectedFieldSignature("com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment.viewModelFactoryBuilder")
    public static void c(InternetIPv6SettingFragment internetIPv6SettingFragment, z zVar) {
        internetIPv6SettingFragment.C = zVar;
    }

    /* renamed from: b */
    public void injectMembers(InternetIPv6SettingFragment internetIPv6SettingFragment) {
        c(internetIPv6SettingFragment, this.f31577a.get());
    }
}
