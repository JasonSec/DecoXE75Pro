package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;
import xk.b;

@QualifierMetadata
@DaggerGenerated
public final class l implements b<InternetDnsAddressFragment> {

    /* renamed from: a  reason: collision with root package name */
    private final a<z> f31571a;

    public l(a<z> aVar) {
        this.f31571a = aVar;
    }

    public static b<InternetDnsAddressFragment> a(a<z> aVar) {
        return new l(aVar);
    }

    @InjectedFieldSignature("com.tplink.apps.feature.internet.wan.view.InternetDnsAddressFragment.viewModelFactoryBuilder")
    public static void c(InternetDnsAddressFragment internetDnsAddressFragment, z zVar) {
        internetDnsAddressFragment.E4 = zVar;
    }

    /* renamed from: b */
    public void injectMembers(InternetDnsAddressFragment internetDnsAddressFragment) {
        c(internetDnsAddressFragment, this.f31571a.get());
    }
}
