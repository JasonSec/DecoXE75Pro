package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;
import xk.b;

@QualifierMetadata
@DaggerGenerated
public final class f2 implements b<InternetProfileMacClientFragment> {

    /* renamed from: a  reason: collision with root package name */
    private final a<z> f31549a;

    public f2(a<z> aVar) {
        this.f31549a = aVar;
    }

    public static b<InternetProfileMacClientFragment> a(a<z> aVar) {
        return new f2(aVar);
    }

    @InjectedFieldSignature("com.tplink.apps.feature.internet.wan.view.InternetProfileMacClientFragment.viewModelFactoryBuilder")
    public static void c(InternetProfileMacClientFragment internetProfileMacClientFragment, z zVar) {
        internetProfileMacClientFragment.E3 = zVar;
    }

    /* renamed from: b */
    public void injectMembers(InternetProfileMacClientFragment internetProfileMacClientFragment) {
        c(internetProfileMacClientFragment, this.f31549a.get());
    }
}
