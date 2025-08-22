package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;
import xk.b;

@QualifierMetadata
@DaggerGenerated
public final class v1 implements b<InternetProfileAdvancedFragment> {

    /* renamed from: a  reason: collision with root package name */
    private final a<z> f31602a;

    public v1(a<z> aVar) {
        this.f31602a = aVar;
    }

    public static b<InternetProfileAdvancedFragment> a(a<z> aVar) {
        return new v1(aVar);
    }

    @InjectedFieldSignature("com.tplink.apps.feature.internet.wan.view.InternetProfileAdvancedFragment.viewModelFactoryBuilder")
    public static void c(InternetProfileAdvancedFragment internetProfileAdvancedFragment, z zVar) {
        internetProfileAdvancedFragment.V2 = zVar;
    }

    /* renamed from: b */
    public void injectMembers(InternetProfileAdvancedFragment internetProfileAdvancedFragment) {
        c(internetProfileAdvancedFragment, this.f31602a.get());
    }
}
