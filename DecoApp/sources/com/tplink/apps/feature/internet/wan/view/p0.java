package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;
import xk.b;

@QualifierMetadata
@DaggerGenerated
public final class p0 implements b<InternetIPv4SettingFragment> {

    /* renamed from: a  reason: collision with root package name */
    private final a<z> f31585a;

    public p0(a<z> aVar) {
        this.f31585a = aVar;
    }

    public static b<InternetIPv4SettingFragment> a(a<z> aVar) {
        return new p0(aVar);
    }

    @InjectedFieldSignature("com.tplink.apps.feature.internet.wan.view.InternetIPv4SettingFragment.viewModelFactoryBuilder")
    public static void c(InternetIPv4SettingFragment internetIPv4SettingFragment, z zVar) {
        internetIPv4SettingFragment.W = zVar;
    }

    /* renamed from: b */
    public void injectMembers(InternetIPv4SettingFragment internetIPv4SettingFragment) {
        c(internetIPv4SettingFragment, this.f31585a.get());
    }
}
