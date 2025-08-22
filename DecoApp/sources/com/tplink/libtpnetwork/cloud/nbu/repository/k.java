package com.tplink.libtpnetwork.cloud.nbu.repository;

import java.util.Date;
import java.util.concurrent.Callable;

public final /* synthetic */ class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Date f56126a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Date f56127b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56128c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f56129d;

    public /* synthetic */ k(Date date, Date date2, String str, String str2) {
        this.f56126a = date;
        this.f56127b = date2;
        this.f56128c = str;
        this.f56129d = str2;
    }

    public final Object call() {
        return NbuHomeCareCloudRepository.d4(this.f56126a, this.f56127b, this.f56128c, this.f56129d);
    }
}
