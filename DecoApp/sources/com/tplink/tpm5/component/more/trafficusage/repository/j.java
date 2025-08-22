package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageClientInfoResult;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ol.o;

public final /* synthetic */ class j implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f65512a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TrafficUsageClientInfoResult f65513b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f65514c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f65515d;

    public /* synthetic */ j(r rVar, TrafficUsageClientInfoResult trafficUsageClientInfoResult, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean) {
        this.f65512a = rVar;
        this.f65513b = trafficUsageClientInfoResult;
        this.f65514c = atomicInteger;
        this.f65515d = atomicBoolean;
    }

    public final Object apply(Object obj) {
        return this.f65512a.J(this.f65513b, this.f65514c, this.f65515d, (TrafficUsageClientInfoResult) obj);
    }
}
