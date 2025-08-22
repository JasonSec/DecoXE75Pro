package com.tplink.libtpnetwork.cloud.nbu.repository;

import java.util.Date;
import java.util.concurrent.Callable;

public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Date f56114a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Date f56115b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56116c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f56117d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f56118e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Integer f56119f;

    public /* synthetic */ g(Date date, Date date2, String str, String str2, Integer num, Integer num2) {
        this.f56114a = date;
        this.f56115b = date2;
        this.f56116c = str;
        this.f56117d = str2;
        this.f56118e = num;
        this.f56119f = num2;
    }

    public final Object call() {
        return NbuHomeCareCloudRepository.j4(this.f56114a, this.f56115b, this.f56116c, this.f56117d, this.f56118e, this.f56119f);
    }
}
