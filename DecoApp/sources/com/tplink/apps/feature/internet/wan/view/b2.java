package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;
import xk.b;

@QualifierMetadata
@DaggerGenerated
public final class b2 implements b<InternetProfileContainerFragment> {

    /* renamed from: a  reason: collision with root package name */
    private final a<z> f31534a;

    public b2(a<z> aVar) {
        this.f31534a = aVar;
    }

    public static b<InternetProfileContainerFragment> a(a<z> aVar) {
        return new b2(aVar);
    }

    @InjectedFieldSignature("com.tplink.apps.feature.internet.wan.view.InternetProfileContainerFragment.viewModelFactoryBuilder")
    public static void c(InternetProfileContainerFragment internetProfileContainerFragment, z zVar) {
        internetProfileContainerFragment.V2 = zVar;
    }

    /* renamed from: b */
    public void injectMembers(InternetProfileContainerFragment internetProfileContainerFragment) {
        c(internetProfileContainerFragment, this.f31534a.get());
    }
}
