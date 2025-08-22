package com.tplink.apps.data.iot.onboarding.repository;

import kotlin.jvm.internal.Ref;
import ol.e;

public final /* synthetic */ class p implements e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f28501a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f28502b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AbstractIoTMatterConnectRepository f28503c;

    public /* synthetic */ p(Ref.ObjectRef objectRef, Ref.IntRef intRef, AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        this.f28501a = objectRef;
        this.f28502b = intRef;
        this.f28503c = abstractIoTMatterConnectRepository;
    }

    public final boolean a() {
        return AbstractIoTMatterConnectRepository.B0(this.f28501a, this.f28502b, this.f28503c);
    }
}
