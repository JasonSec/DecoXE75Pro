package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;
import xk.b;

@QualifierMetadata
@DaggerGenerated
public final class u implements b<InternetIPTVVlanSettingFragment> {

    /* renamed from: a  reason: collision with root package name */
    private final a<z> f31598a;

    public u(a<z> aVar) {
        this.f31598a = aVar;
    }

    public static b<InternetIPTVVlanSettingFragment> a(a<z> aVar) {
        return new u(aVar);
    }

    @InjectedFieldSignature("com.tplink.apps.feature.internet.wan.view.InternetIPTVVlanSettingFragment.viewModelFactoryBuilder")
    public static void c(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment, z zVar) {
        internetIPTVVlanSettingFragment.f31412q = zVar;
    }

    /* renamed from: b */
    public void injectMembers(InternetIPTVVlanSettingFragment internetIPTVVlanSettingFragment) {
        c(internetIPTVVlanSettingFragment, this.f31598a.get());
    }
}
