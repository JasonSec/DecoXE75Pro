package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;
import xk.b;

@QualifierMetadata
@DaggerGenerated
public final class i2 implements b<InternetProfileNameFragment> {

    /* renamed from: a  reason: collision with root package name */
    private final a<z> f31563a;

    public i2(a<z> aVar) {
        this.f31563a = aVar;
    }

    public static b<InternetProfileNameFragment> a(a<z> aVar) {
        return new i2(aVar);
    }

    @InjectedFieldSignature("com.tplink.apps.feature.internet.wan.view.InternetProfileNameFragment.viewModelFactoryBuilder")
    public static void c(InternetProfileNameFragment internetProfileNameFragment, z zVar) {
        internetProfileNameFragment.f31518r = zVar;
    }

    /* renamed from: b */
    public void injectMembers(InternetProfileNameFragment internetProfileNameFragment) {
        c(internetProfileNameFragment, this.f31563a.get());
    }
}
