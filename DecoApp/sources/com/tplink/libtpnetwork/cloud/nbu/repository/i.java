package com.tplink.libtpnetwork.cloud.nbu.repository;

import java.util.Date;
import java.util.concurrent.Callable;

public final /* synthetic */ class i implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f56121a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56122b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Date f56123c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Date f56124d;

    public /* synthetic */ i(String str, String str2, Date date, Date date2) {
        this.f56121a = str;
        this.f56122b = str2;
        this.f56123c = date;
        this.f56124d = date2;
    }

    public final Object call() {
        return NbuHomeCareCloudRepository.g4(this.f56121a, this.f56122b, this.f56123c, this.f56124d);
    }
}
