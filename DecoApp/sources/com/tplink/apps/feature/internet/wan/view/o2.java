package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;
import xk.b;

@QualifierMetadata
@DaggerGenerated
public final class o2 implements b<InternetProfileSettingFragment> {

    /* renamed from: a  reason: collision with root package name */
    private final a<z> f31583a;

    public o2(a<z> aVar) {
        this.f31583a = aVar;
    }

    public static b<InternetProfileSettingFragment> a(a<z> aVar) {
        return new o2(aVar);
    }

    @InjectedFieldSignature("com.tplink.apps.feature.internet.wan.view.InternetProfileSettingFragment.viewModelFactoryBuilder")
    public static void c(InternetProfileSettingFragment internetProfileSettingFragment, z zVar) {
        internetProfileSettingFragment.f31525p = zVar;
    }

    /* renamed from: b */
    public void injectMembers(InternetProfileSettingFragment internetProfileSettingFragment) {
        c(internetProfileSettingFragment, this.f31583a.get());
    }
}
