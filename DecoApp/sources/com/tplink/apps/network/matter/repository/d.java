package com.tplink.apps.network.matter.repository;

import chip.devicecontroller.OperationalKeyConfig;
import ol.a;

public final /* synthetic */ class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperationalKeyConfig f44598a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f44599b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f44600c;

    public /* synthetic */ d(OperationalKeyConfig operationalKeyConfig, long j10, int i10) {
        this.f44598a = operationalKeyConfig;
        this.f44599b = j10;
        this.f44600c = i10;
    }

    public final void run() {
        MatterActionRepository.l(this.f44598a, this.f44599b, this.f44600c);
    }
}
