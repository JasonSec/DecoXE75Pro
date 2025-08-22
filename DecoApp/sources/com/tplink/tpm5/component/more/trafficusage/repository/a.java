package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageClientInfoResult;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f65470a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoResult f65471b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f65472c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f65473d;

    public /* synthetic */ a(r rVar, TrafficUsageClientInfoResult trafficUsageClientInfoResult, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean) {
        this.f65470a = rVar;
        this.f65471b = trafficUsageClientInfoResult;
        this.f65472c = atomicInteger;
        this.f65473d = atomicBoolean;
    }

    public final Object apply(Object obj) {
        return this.f65470a.H(this.f65471b, this.f65472c, this.f65473d, (TrafficUsageClientInfoResult) obj);
    }
}
