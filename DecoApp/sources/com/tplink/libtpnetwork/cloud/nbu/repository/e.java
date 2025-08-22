package com.tplink.libtpnetwork.cloud.nbu.repository;

import java.util.Date;
import java.util.concurrent.Callable;

public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f56109a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56110b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Date f56111c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Date f56112d;

    public /* synthetic */ e(String str, String str2, Date date, Date date2) {
        this.f56109a = str;
        this.f56110b = str2;
        this.f56111c = date;
        this.f56112d = date2;
    }

    public final Object call() {
        return NbuHomeCareCloudRepository.m4(this.f56109a, this.f56110b, this.f56111c, this.f56112d);
    }
}
