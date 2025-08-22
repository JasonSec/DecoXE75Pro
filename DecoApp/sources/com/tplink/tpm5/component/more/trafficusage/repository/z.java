package com.tplink.tpm5.component.more.trafficusage.repository;

import kotlin.jvm.internal.Ref;
import ol.a;

public final /* synthetic */ class z implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoTrafficUsageRepository f65578a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f65579b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f65580c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Long f65581d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f65582e;

    public /* synthetic */ z(TopoTrafficUsageRepository topoTrafficUsageRepository, String str, long j10, Long l10, Ref.ObjectRef objectRef) {
        this.f65578a = topoTrafficUsageRepository;
        this.f65579b = str;
        this.f65580c = j10;
        this.f65581d = l10;
        this.f65582e = objectRef;
    }

    public final void run() {
        TopoTrafficUsageRepository.B1(this.f65578a, this.f65579b, this.f65580c, this.f65581d, this.f65582e);
    }
}
