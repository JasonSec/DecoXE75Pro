package com.tplink.libtpnetwork.cloud.nbu.repository;

import java.util.Date;
import java.util.concurrent.Callable;

public final /* synthetic */ class m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f56131a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56132b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Date f56133c;

    public /* synthetic */ m(String str, String str2, Date date) {
        this.f56131a = str;
        this.f56132b = str2;
        this.f56133c = date;
    }

    public final Object call() {
        return NbuHomeCareCloudRepository.a4(this.f56131a, this.f56132b, this.f56133c);
    }
}
