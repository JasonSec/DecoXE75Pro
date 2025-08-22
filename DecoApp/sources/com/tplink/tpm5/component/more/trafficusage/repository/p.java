package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ol.o;

public final /* synthetic */ class p implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f65536a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageInfoResult f65537b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f65538c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f65539d;

    public /* synthetic */ p(r rVar, TrafficUsageInfoResult trafficUsageInfoResult, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean) {
        this.f65536a = rVar;
        this.f65537b = trafficUsageInfoResult;
        this.f65538c = atomicInteger;
        this.f65539d = atomicBoolean;
    }

    public final Object apply(Object obj) {
        return this.f65536a.N(this.f65537b, this.f65538c, this.f65539d, (TrafficUsageInfoResult) obj);
    }
}
